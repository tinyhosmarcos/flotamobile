package com.example.shipmnet.views.activities;

import static com.example.shipmnet.config.ConstValue.BASE_URL_APPS;
import static com.example.shipmnet.utils.Util.getLast30Date;
import static com.example.shipmnet.utils.Util.transformNull2Number;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import com.example.shipmnet.BuildConfig;
import com.example.shipmnet.R;
import com.example.shipmnet.config.ConstValue;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.FreightModel;
import com.example.shipmnet.models.ImageModel;
import com.example.shipmnet.models.LocationTapsModel;
import com.example.shipmnet.models.PhotoEvidence;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.models.VariationModel;
import com.example.shipmnet.network.Common;
import com.example.shipmnet.network.ConnectionDetector;
import com.example.shipmnet.utils.Position;
import com.example.shipmnet.utils.Protocol;
import com.example.shipmnet.utils.Util;
import com.example.shipmnet.views.dialog.CommonDialog;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class MainActivity extends AppCompatActivity {
    ProgressDialog dialog;
    Common common;
    Context context;
    ConnectionDetector connectionDetector;
    Protocol protocol;
    Position position;

    private static final short REQUEST_CODE = 6545;
    public static final String NAME_FILE = "UP_OPERACIONES.apk";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView navView = findViewById(R.id.nav_view);
        context = this;
        connectionDetector = new ConnectionDetector(context);
        protocol = new Protocol();
        position = new Position(context);
        Position.actualizarPosicion(context, false);
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(R.id.navigation_slope, R.id.navigation_shipment, R.id.navigation_reception_order).build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(navView, navController);
    }

    @Override
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    private final BroadcastReceiver networkStateReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager manager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo ni = manager.getActiveNetworkInfo();
            onNetworkChange(ni);
        }
    };

    @Override
    public void onResume() {
        super.onResume();
        registerReceiver(networkStateReceiver, new IntentFilter(android.net.ConnectivityManager.CONNECTIVITY_ACTION));
    }

    @Override
    public void onPause() {
        unregisterReceiver(networkStateReceiver);
        super.onPause();
    }

    private void sendDataGuideSlope() {

    }

    private void onNetworkChange(NetworkInfo networkInfo) {
        if (networkInfo != null) {
            if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                ArrayList<ShipmentModel> shipmentModels = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentByState("2");
                if (shipmentModels.size() > 0) {
                    new sendDataTask().execute(true);
                    sendDataGuideSlope();
                }
                Toast.makeText(context, "Conectado", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(context, "DISCONNECTED", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_global, menu);
        menu.findItem(R.id.action_profile).setVisible(false);
        menu.findItem(R.id.action_version).setTitle(BuildConfig.VERSION_NAME);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_update) {
            if (connectionDetector.isConnectingToInternet()) {
                new updateTask().execute(true);
            } else {
                Toast.makeText(context, "El equipo no tiene conexión a internet", Toast.LENGTH_LONG).show();
            }
        } else if (id == R.id.action_logout) {
            CommonDialog.showLogoutDialog(this, context);
        } else if (id == R.id.action_new_version) {
            Toast.makeText(context, "Se descargara una nueva versión", Toast.LENGTH_LONG).show();
            download();
        }
        return super.onOptionsItemSelected(item);
    }

    public void download() {
        if (isDownloadManagerAvailable()) {
            checkSelfPermission();
        } else {
            Toast.makeText(this, "El metodo de descarga no esta disponible", Toast.LENGTH_LONG).show();
        }
    }

    @SuppressLint("ObsoleteSdkInt")
    private static boolean isDownloadManagerAvailable() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.GINGERBREAD;
    }

    private void checkSelfPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                    REQUEST_CODE);
        } else {
            executeDownload();
        }
    }

    @SuppressLint("ObsoleteSdkInt")
    private void executeDownload() {
        registerReceiver(new DonwloadCompleteReceiver(), new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE));
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(BASE_URL_APPS));
        request.setDescription("Descargando archivo " + NAME_FILE);
        request.setTitle("Descargando");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
        }
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, NAME_FILE);
        DownloadManager manager = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
        manager.enqueue(request);

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                executeDownload();
            } else {
                Toast.makeText(this, "Se necesitan permisos", Toast.LENGTH_LONG).show();
            }
        }
    }


    class sendDataGuides extends AsyncTask<Boolean, Void, String> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
        }

        @SuppressLint("WrongThread")
        @Override
        protected String doInBackground(Boolean... params) {
            Calendar c = Calendar.getInstance();
            Date nowMinus15 = c.getTime();
            String pattern = "yyyy-MM-dd";
            @SuppressLint("SimpleDateFormat") SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
            String currentDate = simpleDateFormat.format(nowMinus15) + "T00:00:00";
            String responseString = "";
            ArrayList<ShipmentModel> shipmentModels = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentsByParam(SqliteClass.KEY_SEND_SERVER, "no");
            for (int j = 0; j < shipmentModels.size(); j++) {
                JSONObject jsonObject = new JSONObject();
                try {
                    jsonObject.put("number", shipmentModels.get(j).getShipmentNumber());
                    jsonObject.put("state", "ready");
                    if (shipmentModels.get(j).getMethodology().equals("weight")) {
                        jsonObject.put("api_weight", shipmentModels.get(j).getApi_weight());
                        jsonObject.put("net_weight", shipmentModels.get(j).getNet_weight());
                        jsonObject.put("diff_net_weight", shipmentModels.get(j).getDiff_net_weight());
                        jsonObject.put("tare_weight", shipmentModels.get(j).getTare_weight());
                        jsonObject.put("gross_weight", shipmentModels.get(j).getGross_weight());
                    }

                    // TODO : VALIDATE NUMBER
                    Common.patchShipment(context, jsonObject, ConstValue.SHIPMENT_ORDER + shipmentModels.get(j).getId() + "/");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SEND_SERVER, "si", shipmentModels.get(j).getId() + "");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                JSONObject jsonObjectCompartment = new JSONObject();
                JSONObject detailCompartment = new JSONObject();
                try {
                    if (shipmentModels.get(j).getMethodology().equals("weight")) {
                        detailCompartment.put("quantity_60", shipmentModels.get(j).getCharged_volume_60());
                        detailCompartment.put("quantity", null);
                    } else {
                        detailCompartment.put("quantity_60", 0);
                        detailCompartment.put("quantity", shipmentModels.get(j).getQuantityGalons());
                    }
                    jsonObjectCompartment.put("shipment_document_product", detailCompartment);
                    ArrayList<CompartmentModel> compartments = SqliteClass.getInstance(context).
                            databasehelp.compartmentSql.getAllCompartmentsByPkShipment(shipmentModels.get(j).getId() + "");
                    if (compartments.size() > 0) {
                        Common.patchShipment(context, jsonObjectCompartment,
                                ConstValue.SHIPMENT_PRODUCT_COMPARTMENT + compartments.get(0).getPk() + "/");
                        ArrayList<ImageModel> images = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByOrderNumber(shipmentModels.get(j).getId() + "");
                        createEvidence(images, ConstValue.SHIPMENT_PHOTO);
                    }
                    new getDraftOrders().execute(currentDate);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return responseString;
        }
    }

    class getDraftOrders extends AsyncTask<String, Void, String> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String s) {
            dialog.dismiss();
            Intent intent = new Intent(context, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            finish();
            startActivity(intent);
            super.onPostExecute(s);
        }

        @Override
        protected String doInBackground(String... keys) {
            try {
                try {
                    Thread.currentThread();
                    Thread.sleep(4000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                String token = sharedPrefLogin.getString("token", "default");

                JSONArray jsonarrayOrders = new JSONArray(protocol.getJson(ConstValue.GET_ORDER + "?created__gte=" + keys[0], token));
                if (jsonarrayOrders.length() > 0) {
                    for (int i = 0; i < jsonarrayOrders.length(); i++) {
                        JSONObject obj;
                        obj = jsonarrayOrders.getJSONObject(i);
                        JSONObject jsonProduct = new JSONObject(obj.getString("shipment_document_product"));
                        JSONObject jsonProductDetail = new JSONObject(jsonProduct.getString("product"));
                        JSONObject jsonTransportUnit = new JSONObject(obj.getString("transport_unit"));
                        JSONObject jsonOperation = null;
                        try {
                            jsonOperation = new JSONObject(obj.getString("operation"));
                        } catch (JSONException ignored) {
                        }
                        JSONArray jsonArrayCistern = (JSONArray) jsonTransportUnit.get("cisterns"); //its Array
                        JSONObject jsonCisterns = new JSONObject(jsonArrayCistern.get(0).toString());
                        JSONArray jsonArraytracto = (JSONArray) jsonTransportUnit.get("tractos");  //its Array
                        JSONObject jsontracto = new JSONObject(jsonArraytracto.get(0).toString());
                        ReceptionOrderModel model = new ReceptionOrderModel(
                                1,
                                0,  // ya no se necesita
                                obj.getString("pk"), //pk order
                                obj.getString("get_number_guide"),//numero de boleta ya no se crea en mobil, usaremos el numero de guia
                                obj.getString("shipment_company"), // empresa transporte
                                obj.getString("get_number_guide"), //numero de guia
                                obj.getString("get_driver"), //nombre de conductor
                                obj.getString("get_scop"), //numero scop
                                jsontracto.getString("name"),   //placa de tracto
                                jsonCisterns.getString("name"),// placa de cisterna
                                jsonProductDetail.getString("name"),    // nombre de producto
                                jsonProductDetail.getString("id"),  // id de producto
                                obj.getString("state"), //estado
                                "true");
                        if (jsonOperation != null) {
                            model.setReoperaciName(jsonOperation.getString("name"));
                        }

                        SqliteClass.getInstance(context).databasehelp.receptionOrderSql.addReceptionOrder(model);
                    }

                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return null;
        }

    }

    @SuppressLint("StaticFieldLeak")
    class sendDataTask extends AsyncTask<Boolean, Void, String> {

        @Override
        protected void onPreExecute() {
            dialog = ProgressDialog.show(MainActivity.this, "", getString(R.string.action_loading), true);
            super.onPreExecute();

        }

        @Override
        protected void onPostExecute(String result) {
            if (result.equals("")) {
                SharedPreferences sharedPref = getSharedPreferences("values", Context.MODE_PRIVATE);
                ArrayList<ImageModel> images = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByOrderNumber(sharedPref.getString("numeroGuia", ""));
                createEvidence(images, ConstValue.ORDER_PHOTO);
                for (int x = 0; x < images.size(); x++) {
                    SqliteClass.getInstance(context).databasehelp.imageSql.deleteImage(sharedPref.getString("numeroGuia", ""));
                }
                new sendCompartimentTask().execute(true);
            }
        }

        @Override
        protected String doInBackground(Boolean... params) {
            String responseString = "";
            SharedPreferences sharedPref = getSharedPreferences("values", Context.MODE_PRIVATE);
            SharedPreferences sharedPrefGuia = getSharedPreferences(sharedPref.getString("numeroGuia", ""), Context.MODE_PRIVATE);
            ReceptionOrderModel receptionOrder;

            ArrayList<ShipmentModel> shipmentModels = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentByState("2");
            for (int j = 0; j < shipmentModels.size(); j++) {
                String number = shipmentModels.get(j).getShipmentNumber();
                receptionOrder = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getReceptionOrder(number);
                ArrayList<ImageModel> images = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByOrderNumber(number);
                HashMap<String, String> base64images = new HashMap<>();
                for (int x = 0; x < images.size(); x++) {
                    /*if(images.get(x).getType().equals("PU")) {
                        String phot=Util.getFileToByte(images.get(x).getName());
                        base64images.put("photoU", phot);
                    }
                    if(images.get(x).getType().equals("PC")) {
                        String photc=Util.getFileToByte(images.get(x).getName());
                        base64images.put("photoC", photc);
                    }*/
                    if (images.get(x).getType().equals("S")) {
                        String firm = Util.getFileToByte(images.get(x).getName());
                        base64images.put("signatureSMCV", firm);
                    }
                }
                try {
                    common = new Common();
                    DecimalFormat df = new DecimalFormat("#.0000000000");
                    Double latitud = Double.parseDouble(receptionOrder.getLatitude());
                    Double longitud = Double.parseDouble(receptionOrder.getLongitude());
                    SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                    ArrayList<CompartmentModel> compartments = SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByOrderNumber(number);
                    double volumenesTotalCompartimentos = 0.0;
                    for (int i = 0; i < compartments.size(); i++) {
                        if (Util.checkValidCompartmentComptometer(compartments.get(i))) {
                            volumenesTotalCompartimentos = volumenesTotalCompartimentos + Double.parseDouble(compartments.get(i).getTotalVolume());
                        }
                    }
                    JSONObject jsonobj = new JSONObject();
                    jsonobj.put("transport_unit", Integer.parseInt(shipmentModels.get(j).getTranport_unitId()));
                    jsonobj.put("driver", Integer.parseInt(shipmentModels.get(j).getDriverId()));
                    jsonobj.put("operator", Integer.parseInt(sharedPrefLogin.getString("operator", "1")));
                    jsonobj.put("shipment_document_product", Integer.parseInt(shipmentModels.get(j).getShipment_document_shipment_document_productsID()));
                    jsonobj.put("location_tap", Integer.parseInt(receptionOrder.getId_location_tap()));
                    jsonobj.put("creation_comment", receptionOrder.getComment());
                    //jsonobj.put("comptometer_image",base64images.get("photoC"));
                    //jsonobj.put("comptometer_image_datetime",receptionOrder.getComptometer_image_datetime());
                    //jsonobj.put("transport_unit_image", base64images.get("photoU"));
                    //jsonobj.put("transport_unit_image_datetime",receptionOrder.getTransport_unit_image_datetime());
                    jsonobj.put("receipt_ballot_date", receptionOrder.getReceptionDate());
                    jsonobj.put("receipt_ballot_responsible_signature", base64images.get("signatureSMCV"));
                    jsonobj.put("responsible_signature_datetime", receptionOrder.getResponsible_signature_datetime());
                    jsonobj.put("observation_approbation", "Sin Observaciones");
                    jsonobj.put("latitude", Double.parseDouble(df.format(latitud)));
                    jsonobj.put("longitude", Double.parseDouble(df.format(longitud)));
                    if (receptionOrder.getMethodology().equals("comptometer")) {
                        jsonobj.put("cistern_waiting_shift", receptionOrder.getCistern_waiting_shift());
                        jsonobj.put("physical", receptionOrder.getPhysical());
                    }
                    jsonobj.put("water_test", receptionOrder.getWater_test());
                    jsonobj.put("multiload", receptionOrder.getMultiload());
                    jsonobj.put("physical", receptionOrder.getPhysical()); // debe tener formto 0.0
                    jsonobj.put("transaction_number", receptionOrder.getTransaction_number());
                    jsonobj.put("state", "draft");//se valida en web
                    jsonobj.put("final_flag", receptionOrder.getFinal_flag().equals("true"));
                    //jsonobj.put("final_flag", sharedPrefGuia.getString("final_flag", "true").equals("true"));
                    jsonobj.put("tare_weight", receptionOrder.getTare_weight());
                    jsonobj.put("gross_weight", receptionOrder.getGross_weight());
                    jsonobj.put("net_weight", receptionOrder.getNet_weight());
                    jsonobj.put("methodology", receptionOrder.getMethodology());
                    Common.putBallot(context, jsonobj, ConstValue.POST_ORDER + receptionOrder.getOrdernNumberApi() + "/");
                    if (receptionOrder.getMethodology().equals("comptometer")) {
                        double galonesGuias = Double.parseDouble(shipmentModels.get(j).getTotalGalons());
                        double galonesGuiasActuales = Double.parseDouble(shipmentModels.get(j).getQuantityGalons());
                        double restanteActual = galonesGuiasActuales - volumenesTotalCompartimentos;
                        double porcentaje_admisible = (galonesGuias * 1) / 100;
                        JSONObject jsonObjectShipm = new JSONObject();
                        jsonObjectShipm.put("pk", shipmentModels.get(j).getId());
                        if (restanteActual <= porcentaje_admisible) {
                            JSONObject jsonObject = Util.convertModel1(shipmentModels.get(j), ConstValue.SHIPMENT_COMPLETED);
                            Common.putShipment(context, jsonObject, ConstValue.SHIPMENT_ORDER_PUT + shipmentModels.get(j).getId() + "/");
                        }
                    } else if (sharedPref.getString("methodology", "comptometer").equals("weight")) {
                        JSONObject jsonObject = Util.convertModel1(shipmentModels.get(j), ConstValue.SHIPMENT_COMPLETED);
                        Common.putShipment(context, jsonObject, ConstValue.SHIPMENT_ORDER_PUT + shipmentModels.get(j).getId() + "/");
                    }

                    SqliteClass.getInstance(context).databasehelp.shipmentSql.deleteShipment(shipmentModels.get(j).getId_Sql());
                } catch (Exception e) {
                    responseString = e.toString();
                    e.printStackTrace();
                }
            }
            return responseString;
        }
    }

    class sendCompartimentTask extends AsyncTask<Boolean, Void, String> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String s) {
            SharedPreferences sharedPref = getSharedPreferences("values", Context.MODE_PRIVATE);
            SharedPreferences sharedPrefGuia = getSharedPreferences(sharedPref.getString("numeroGuia", ""), Context.MODE_PRIVATE);
            @SuppressLint("CommitPrefEdits") SharedPreferences.Editor editor = sharedPrefGuia.edit();
            int ordernumberId = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getId(sharedPref.getString("numeroGuia", ""), sharedPref.getString("numeroGuia", ""));
            SqliteClass.getInstance(context).databasehelp.receptionOrderSql.deleteReceipt(ordernumberId);
            editor.clear();
            ArrayList<ShipmentModel> shipmentModels = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentsByParam(SqliteClass.KEY_SEND_SERVER, "no");
            if (shipmentModels.size() > 0) {
                new sendDataGuides().execute(true);
            } else {
                dialog.dismiss();
                Intent intent = new Intent(context, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                finish();
                startActivity(intent);
            }
            super.onPostExecute(s);
        }

        @Override
        protected String doInBackground(Boolean... booleans) {
            SharedPreferences sharedPref = getSharedPreferences("values", Context.MODE_PRIVATE);
            JSONObject jsonCompartiment;
            ReceptionOrderModel receptionOrder = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia", ""));
            ArrayList<CompartmentModel> compartments = SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByOrderNumber(sharedPref.getString("numeroGuia", "000001"));
            double volumenesTotalCompartimentos = 0.0;
            for (int i = 0; i < compartments.size(); i++) {
                if (Util.checkValidCompartmentComptometer(compartments.get(i))) {
                    volumenesTotalCompartimentos = volumenesTotalCompartimentos + Double.parseDouble(compartments.get(i).getTotalVolume());
                }
            }
            for (int i = 0; i < compartments.size(); i++) {
                CompartmentModel model = compartments.get(i);
                if (receptionOrder.getMethodology().equals("comptometer")) {
                    jsonCompartiment = new JSONObject();
                    try {
                        jsonCompartiment.put("start_time", model.getInitialHourVerification());
                        jsonCompartiment.put("valve_box", model.getValvBox());
                        jsonCompartiment.put("discharge_valve1", model.getValvCharge());
                        jsonCompartiment.put("discharge_valve2", model.getValvCharge_2());
                        jsonCompartiment.put("manhole1", model.getManhole());
                        jsonCompartiment.put("manhole2", model.getManhole_2());
                        jsonCompartiment.put("cap_state", model.getManholeCoverState());
                        jsonCompartiment.put("mahole_stains", model.getNoSpotManhole());
                        jsonCompartiment.put("plataform_stains", model.getNoSpotPlatform());
                        jsonCompartiment.put("discharge_valve_state", model.getValvChargeState());
                        jsonCompartiment.put("state_vapor_recup_valve", model.getRecupValueVapeState());
                        jsonCompartiment.put("reception_point", receptionOrder.getLocation_tap());
                        jsonCompartiment.put("contometer_identificator", model.getContometerIdent());
                        jsonCompartiment.put("inicial_lecture", model.getInitialLecture());
                        jsonCompartiment.put("final_lecture", model.getFinalLecture());
                        jsonCompartiment.put("partial_volumen", model.getPartialVolume());
                        jsonCompartiment.put("remainder_inicial_lecture", model.getInitialLectureRemaining());
                        jsonCompartiment.put("remainder_final_lecture", model.getFinalLectureRemaining());
                        jsonCompartiment.put("remainder_partial_volumen", model.getPartialVolumenRemaining());
                        jsonCompartiment.put("total_volumen", model.getTotalVolume());
                        jsonCompartiment.put("reception_final_time", model.getFinalReceptionHour());
                        jsonCompartiment.put("cistern_compartiment", model.getPkCisternCompartme());                                   //obtenr id
                        jsonCompartiment.put("receipt_ballot", receptionOrder.getOrdernNumberApi());                                       //se envia el id que esta en el api
                        jsonCompartiment.put("shipment_document_product_compartiment", model.getPk());                                       //se envia el id que esta en el api
                        Common.sendWorkPostRequest(context, jsonCompartiment, ConstValue.POST_COMPARTMENT);
                        SqliteClass.getInstance(context).databasehelp.compartmentSql.deleteCopartiment(String.valueOf(model.getPk()));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else {
                    jsonCompartiment = new JSONObject();
                    try {
                        jsonCompartiment.put("start_time", model.getInitialHourVerification());
                        jsonCompartiment.put("reception_point", receptionOrder.getLocation_tap());
                        jsonCompartiment.put("total_volumen_60", model.getTotalVolume60());
                        jsonCompartiment.put("reception_final_time", model.getFinalReceptionHour());
                        jsonCompartiment.put("cistern_compartiment", model.getPkCisternCompartme());
                        jsonCompartiment.put("receipt_ballot", receptionOrder.getOrdernNumberApi());
                        jsonCompartiment.put("shipment_document_product_compartiment", model.getPk());
                        Common.sendWorkPostRequest(context, jsonCompartiment, ConstValue.POST_COMPARTMENT);
                        SqliteClass.getInstance(context).databasehelp.compartmentSql.deleteCopartiment(String.valueOf(model.getPk()));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            return null;
        }
    }

    private Bitmap getBitmapFromUri(String url_path) {
        Bitmap imageBitmap = null;
        try {
            imageBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), Uri.parse(url_path));
            int origWidth = Objects.requireNonNull(imageBitmap).getWidth();
            int origHeight = imageBitmap.getHeight();
            int targetWidth = 400;
            int targetHeight = 600;
            if (origWidth <= origHeight) {
                if (origWidth > targetWidth) {
                    int destHeight = origHeight / (origWidth / targetWidth);
                    Bitmap b2 = Bitmap.createScaledBitmap(imageBitmap, targetWidth, destHeight, false);
                    ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                    b2.compress(Bitmap.CompressFormat.JPEG, 80, outStream);
                    return b2;
                } else {
                    return imageBitmap;
                }
            } else {
                if (origHeight > targetHeight) {
                    int destWidth = origWidth / (origHeight / targetHeight);
                    Bitmap b2 = Bitmap.createScaledBitmap(imageBitmap, destWidth, targetHeight, false);
                    ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                    b2.compress(Bitmap.CompressFormat.JPEG, 80, outStream);
                    return b2;
                } else {
                    return imageBitmap;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void createEvidence(List<ImageModel> arrayList, String url) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (!arrayList.get(i).getType().equals("S") && getBitmapFromUri(arrayList.get(i).getName()) != null) {
                String documentKey = "";
                if (url.equals(ConstValue.SHIPMENT_PHOTO)) {
                    documentKey = "shipment_document";
                    if (arrayList.get(i).getType().equals("Slope")) {
                        continue;
                    }
                } else {
                    documentKey = "receipt_ballot";
                }
                PhotoEvidence photoEvidence = new PhotoEvidence(
                        getBitmapFromUri(arrayList.get(i).getName()),
                        arrayList.get(i).getLabel(),
                        "",
                        arrayList.get(i).getComment(),
                        arrayList.get(i).getOrderNumber(),
                        arrayList.get(i).getGps_longitude(),
                        arrayList.get(i).getGps_latitude(),
                        arrayList.get(i).getDatetime()
                );
                Common.postImage(context, photoEvidence, url, documentKey);
            }
        }
    }

    class updateTask extends AsyncTask<Boolean, Void, String> {
        protected void onPreExecute() {
            SqliteClass.getInstance(context).databasehelp.shipmentSql.deleteShipmentTable();
            SqliteClass.getInstance(context).databasehelp.receptionOrderSql.deleteReceptionOrderTable();
            SqliteClass.getInstance(context).databasehelp.compartmentSql.deleteCompartmentTable();
            SqliteClass.getInstance(context).databasehelp.locationSql.deleteLocationTable();
            SqliteClass.getInstance(context).databasehelp.imageSql.deleteImageTable();
            dialog = ProgressDialog.show(context, "", getString(R.string.action_loading), true);
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String result) {
            if (result != null) {
                Toast.makeText(context, "Shipment " + result, Toast.LENGTH_LONG).show();
            }
            dialog.dismiss();
            Intent intent = new Intent(context, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            finish();
            startActivity(intent);
        }

        @Override
        protected String doInBackground(Boolean... booleans) {
            try {
                SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                String token = sharedPrefLogin.getString("token", "default");
                String url;

                url = ConstValue.SHIPMENT_ORDER_DRAFT;
                JSONArray jsonArrayDraftInProgram = new JSONArray(protocol.getJson(url, token));
                for (int i = 0; i < jsonArrayDraftInProgram.length(); i++) {
                    JSONObject obj = jsonArrayDraftInProgram.getJSONObject(i);
                    ShipmentModel modelNew = new ShipmentModel();
                    modelNew.setSend_server("");
                    modelNew.setCompany(obj.getString("company"));
                    modelNew.setCustomer_company(obj.getString("customer_company"));
                    modelNew.setShipment_company(obj.getString("shipment_company"));
                    //TODO: NEED ADD ID VALUE
                    modelNew.setShipment_companyId(obj.getString("shipment_company_id"));
                    try {
                        JSONObject jsonRoute = new JSONObject(obj.getString("route"));
                        modelNew.setRoute(jsonRoute.getString("name"));
                        modelNew.setRouteId(jsonRoute.getString("pk"));
                    } catch (JSONException ignored) {
                    }
                    try {
                        JSONObject jsonDriver = new JSONObject(obj.getString("driver"));
                        JSONObject jsonDriverDetail = new JSONObject(jsonDriver.getString("party"));
                        modelNew.setDriverId(jsonDriverDetail.getString("id"));
                        modelNew.setDriver(jsonDriverDetail.getString("name"));
                    } catch (JSONException ignored) {
                    }
                    modelNew.setCharge_date(obj.getString("charge_date"));
                    try {
                        JSONObject transport_unit = new JSONObject(obj.getString("transport_unit"));
                        modelNew.setTranport_unitId(transport_unit.getString("pk"));
                        modelNew.setPlateTracto(transport_unit.getString("name"));
                        JSONArray jsonArrayCistern = (JSONArray) transport_unit.get("cisterns");
                        if (jsonArrayCistern.length() > 0) {
                            JSONObject jsonCisterns = new JSONObject(jsonArrayCistern.get(0).toString());
                            modelNew.setPlateCistern(jsonCisterns.getString("name"));
                        }
                    } catch (JSONException ignored) {
                    }
                    modelNew.setId(obj.getInt("pk"));
                    modelNew.setShipmentNumber(obj.getString("number"));
                    modelNew.setShipment_document_date(obj.getString("charge_date"));
                    modelNew.setScop(obj.getString("scop"));
                    modelNew.setState(obj.getString("state"));
                    modelNew.setCapacidadActualizada("0");
                    try {
                        JSONObject operation = new JSONObject(obj.getString("operation"));
                        modelNew.setOperacionPk(operation.getInt("pk"));
                        modelNew.setOperacionName(operation.getString("name"));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    modelNew.setQuantityGalons(transformNull2Number(obj.getString("get_volume_to_discharge")));
                    modelNew.setCharged_volume_60(transformNull2Number(obj.getString("get_vol_charged_total_60")));
                    modelNew.setTotalGalons(obj.getString("get_vol_charged_total"));
                    modelNew.setCapacidadActualizada(obj.getString("get_volume_to_discharge"));

                    modelNew.setMethodology(obj.getString("methodology"));
                    modelNew.setApi_weight(transformNull2Number(obj.getString("api_weight")));
                    modelNew.setTare_weight(transformNull2Number(obj.getString("tare_weight")));
                    modelNew.setGross_weight(transformNull2Number(obj.getString("gross_weight")));
                    modelNew.setNet_weight(transformNull2Number(obj.getString("net_weight")));
                    modelNew.setDiff_net_weight(transformNull2Number(obj.getString("diff_net_weight")));

                    JSONArray jsonArrayDocumentProduct = (JSONArray) obj.get("shipment_document_shipment_document_products");
                    JSONObject jsonProductGeneral = null;
                    try {
                        jsonProductGeneral = new JSONObject(jsonArrayDocumentProduct.get(0).toString());
                        JSONObject jsonProductDetail = new JSONObject(jsonProductGeneral.getString("product"));
                        modelNew.setProducts(jsonProductDetail.getString("name"));
                        modelNew.setShipment_document_shipment_document_productsID(jsonProductGeneral.getString("pk"));
                    } catch (JSONException ignored) {
                    }

                    SqliteClass.getInstance(context).databasehelp.shipmentSql.addShipment(modelNew);

                    /* Adding compartment associated to the unit, which is associated to the guide **/
                    if (jsonProductGeneral != null) {
                        JSONArray jsonArrayCompariments = (JSONArray) jsonProductGeneral.get("shipment_document_product_shipment_document_product_compartiment");
                        for (int j = 0; j < jsonArrayCompariments.length(); j++) {
                            JSONObject jsonObjectCompartiment = new JSONObject(jsonArrayCompariments.get(j).toString());
                            JSONObject jsonObjectDetailCompartiment = new JSONObject(jsonObjectCompartiment.getString("cistern_compartiment"));
                            CompartmentModel model1 = new CompartmentModel(
                                    Integer.parseInt(jsonObjectCompartiment.getString("pk")),
                                    jsonObjectDetailCompartiment.getString("name"),
                                    jsonObjectDetailCompartiment.getString("gallonage"), // show gallonage of product (product temp name)
                                    obj.getString("number"),
                                    obj.getString("pk"),
                                    jsonObjectDetailCompartiment.getString("pk"),
                                    obj.getString("get_volume_to_discharge")
                            );
                            SqliteClass.getInstance(context).databasehelp.compartmentSql.addCompartment(model1);
                        }
                    }
                }

                url = ConstValue.SHIPMENT_ORDER_ACTIVE + "?created__gte=" + getLast30Date();
                JSONArray jsonarray = new JSONArray(protocol.getJson(url, token));
                for (int i = 0; i < jsonarray.length(); i++) {
                    JSONObject obj = jsonarray.getJSONObject(i);
                    ShipmentModel modelNew = new ShipmentModel();
                    modelNew.setSend_server("");
                    modelNew.setCompany(obj.getString("company"));
                    modelNew.setCustomer_company(obj.getString("customer_company"));
                    modelNew.setShipment_company(obj.getString("shipment_company"));
                    //TODO: NEED ADD ID VALUE
                    modelNew.setShipment_companyId(obj.getString("shipment_company_id"));
                    try {
                        JSONObject jsonRoute = new JSONObject(obj.getString("route"));
                        modelNew.setRoute(jsonRoute.getString("name"));
                        modelNew.setRouteId(jsonRoute.getString("pk"));
                    } catch (JSONException ignored) {
                    }
                    try {
                        JSONObject jsonDriver = new JSONObject(obj.getString("driver"));
                        JSONObject jsonDriverDetail = new JSONObject(jsonDriver.getString("party"));
                        modelNew.setDriverId(jsonDriverDetail.getString("id"));
                        modelNew.setDriver(jsonDriverDetail.getString("name"));
                    } catch (JSONException ignored) {
                    }
                    modelNew.setCharge_date(obj.getString("charge_date"));
                    try {
                        JSONObject transport_unit = new JSONObject(obj.getString("transport_unit"));
                        modelNew.setTranport_unitId(transport_unit.getString("pk"));
                        modelNew.setPlateTracto(transport_unit.getString("name"));
                        JSONArray jsonArrayCistern = (JSONArray) transport_unit.get("cisterns");
                        if (jsonArrayCistern.length() > 0) {
                            JSONObject jsonCisterns = new JSONObject(jsonArrayCistern.get(0).toString());
                            modelNew.setPlateCistern(jsonCisterns.getString("name"));
                        }
                    } catch (JSONException ignored) {
                    }
                    modelNew.setId(obj.getInt("pk"));
                    modelNew.setShipmentNumber(obj.getString("number"));
                    modelNew.setShipment_document_date(obj.getString("charge_date"));
                    modelNew.setScop(obj.getString("scop"));
                    modelNew.setState(obj.getString("state"));
                    modelNew.setCapacidadActualizada("0");
                    try {
                        JSONObject operation = new JSONObject(obj.getString("operation"));
                        modelNew.setOperacionPk(operation.getInt("pk"));
                        modelNew.setOperacionName(operation.getString("name"));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    modelNew.setQuantityGalons(transformNull2Number(obj.getString("get_volume_to_discharge")));
                    modelNew.setCharged_volume_60(transformNull2Number(obj.getString("get_vol_charged_total_60")));
                    modelNew.setTotalGalons(obj.getString("get_vol_charged_total"));
                    modelNew.setCapacidadActualizada(obj.getString("get_volume_to_discharge"));

                    modelNew.setMethodology(obj.getString("methodology"));
                    modelNew.setApi_weight(transformNull2Number(obj.getString("api_weight")));
                    modelNew.setTare_weight(transformNull2Number(obj.getString("tare_weight")));
                    modelNew.setGross_weight(transformNull2Number(obj.getString("gross_weight")));
                    modelNew.setNet_weight(transformNull2Number(obj.getString("net_weight")));
                    modelNew.setDiff_net_weight(transformNull2Number(obj.getString("diff_net_weight")));

                    JSONArray jsonArrayDocumentProduct = (JSONArray) obj.get("shipment_document_shipment_document_products");
                    JSONObject jsonProductGeneral = null;
                    try {
                        jsonProductGeneral = new JSONObject(jsonArrayDocumentProduct.get(0).toString());
                        JSONObject jsonProductDetail = new JSONObject(jsonProductGeneral.getString("product"));
                        modelNew.setProducts(jsonProductDetail.getString("name"));
                        modelNew.setShipment_document_shipment_document_productsID(jsonProductGeneral.getString("pk"));
                    } catch (JSONException ignored) {
                    }

                    SqliteClass.getInstance(context).databasehelp.shipmentSql.addShipment(modelNew);

                    /* Adding compartment associated to the unit, which is associated to the guide **/
                    if (jsonProductGeneral != null) {
                        JSONArray jsonArrayCompariments = (JSONArray) jsonProductGeneral.get("shipment_document_product_shipment_document_product_compartiment");
                        for (int j = 0; j < jsonArrayCompariments.length(); j++) {
                            JSONObject jsonObjectCompartiment = new JSONObject(jsonArrayCompariments.get(j).toString());
                            JSONObject jsonObjectDetailCompartiment = new JSONObject(jsonObjectCompartiment.getString("cistern_compartiment"));
                            CompartmentModel model1 = new CompartmentModel(
                                    Integer.parseInt(jsonObjectCompartiment.getString("pk")),
                                    jsonObjectDetailCompartiment.getString("name"),
                                    jsonObjectDetailCompartiment.getString("gallonage"), // show gallonage of product (product temp name)
                                    obj.getString("number"),
                                    obj.getString("pk"),
                                    jsonObjectDetailCompartiment.getString("pk"),
                                    obj.getString("get_volume_to_discharge")
                            );
                            SqliteClass.getInstance(context).databasehelp.compartmentSql.addCompartment(model1);
                        }
                    }
                }

                url = ConstValue.GET_LOCATION;
                LocationTapsModel locationTapsModel = new LocationTapsModel();
                JSONArray jsonarrayLocation = new JSONArray(protocol.getJson(url, token));
                for (int i = 0; i < jsonarrayLocation.length(); i++) {
                    JSONObject jsonObjectLocation = new JSONObject(jsonarrayLocation.get(i).toString());
                    locationTapsModel.setId(jsonObjectLocation.getInt("pk"));
                    locationTapsModel.setName(jsonObjectLocation.getString("name"));
                    locationTapsModel.setLatitud(jsonObjectLocation.getString("latitude"));
                    locationTapsModel.setLongitud(jsonObjectLocation.getString("longitude"));

                    JSONArray jsonArrayOperationLocation = jsonObjectLocation.getJSONArray("name_operations");
                    String aux = "";
                    for (int j = 0; j < jsonArrayOperationLocation.length(); j++) {
                        aux = aux + jsonArrayOperationLocation.getString(j) + "***";
                    }
                    locationTapsModel.setOperationName(aux);
                    SqliteClass.getInstance(context).databasehelp.locationSql.addLocation(locationTapsModel);

                }

                url = ConstValue.GET_FREIGHT;
                FreightModel freightModel = new FreightModel();
                JSONArray jsonArrayFreight = new JSONArray(protocol.getJson(url, token));
                for (int i = 0; i < jsonArrayFreight.length(); i++) {
                    JSONObject jsonObjectFreight = new JSONObject(jsonArrayFreight.get(i).toString());
                    freightModel.setFreight_id(jsonObjectFreight.getInt("pk"));
                    freightModel.setFreight_operation(jsonObjectFreight.getJSONObject("operation").getInt("pk") + "");
                    freightModel.setFreight_product(jsonObjectFreight.getJSONObject("product").getInt("id") + "");
                    freightModel.setFreight_price(Double.parseDouble(jsonObjectFreight.getString("freight_price")));
                    freightModel.setFreight_route(jsonObjectFreight.getJSONObject("route").getInt("pk") + "");
                    freightModel.setFreight_carrier(jsonObjectFreight.getInt("carrier") + "");
                    freightModel.setFreight_date_start(jsonObjectFreight.getString("date_start"));
                    freightModel.setFreight_date_end(jsonObjectFreight.getString("date_end"));
                    SqliteClass.getInstance(context).databasehelp.freightSql.addFreight(freightModel);
                }

                url = ConstValue.GET_VARIATION;
                VariationModel variationModel = new VariationModel();
                JSONArray jsonArrayVariation = new JSONArray(protocol.getJson(url, token));
                for (int i = 0; i < jsonArrayVariation.length(); i++) {
                    JSONObject jsonObjectVariation = new JSONObject(jsonArrayVariation.get(i).toString());
                    variationModel.setVariation_id(jsonObjectVariation.getInt("pk"));
                    variationModel.setVariation_operation(jsonObjectVariation.getJSONObject("operation").getInt("pk") + "");
                    variationModel.setVariation_product(jsonObjectVariation.getJSONObject("product").getInt("id") + "");
                    variationModel.setPermissible_variation(Double.parseDouble(jsonObjectVariation.getString("permissible_variation")));
                    variationModel.setVariation_date_start(jsonObjectVariation.getString("date_start"));
                    variationModel.setVariation_date_end(jsonObjectVariation.getString("date_end"));
                    SqliteClass.getInstance(context).databasehelp.variationSql.addVariation(variationModel);
                }

                url = ConstValue.GET_ORDER + "?created__gte=" + getLast30Date();
                JSONArray jsonArrayOrders = new JSONArray(protocol.getJson(url, token));
                if (jsonArrayOrders.length() > 0) {
                    for (int i = 0; i < jsonArrayOrders.length(); i++) {
                        JSONObject obj = jsonArrayOrders.getJSONObject(i);
                        JSONObject jsonProduct = new JSONObject(obj.getString("shipment_document_product"));
                        JSONObject jsonProductDetail = new JSONObject(jsonProduct.getString("product"));
                        JSONObject jsonTranportUnit = new JSONObject(obj.getString("transport_unit"));
                        JSONArray jsonArrayCistern = (JSONArray) jsonTranportUnit.get("cisterns");
                        JSONObject jsonCisterns = new JSONObject(jsonArrayCistern.get(0).toString());
                        JSONArray jsonArraytracto = (JSONArray) jsonTranportUnit.get("tractos");
                        JSONObject jsontracto = new JSONObject(jsonArraytracto.get(0).toString());
                        ReceptionOrderModel model = new ReceptionOrderModel(
                                1,
                                0,  // ya no se necesita
                                obj.getString("pk"), //pk order
                                obj.getString("get_number_guide"),//numero de boleta ya no se crea en mobil, usaremos el numero de guia
                                obj.getString("shipment_company"), // empresa transporte
                                obj.getString("get_number_guide"), //numero de guia
                                obj.getString("get_driver"), //nombre de conductor
                                obj.getString("get_scop"), //numero scop
                                jsontracto.getString("name"),   //placa de tracto
                                jsonCisterns.getString("name"),// placa de cistenra
                                jsonProductDetail.getString("name"),    // nombre de producto
                                jsonProductDetail.getString("id"),  // id de producto
                                obj.getString("state"), //estado
                                "true");
                        SqliteClass.getInstance(context).databasehelp.receptionOrderSql.addReceptionOrder(model);
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
    }

    class DonwloadCompleteReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (DownloadManager.ACTION_DOWNLOAD_COMPLETE.equals(action)) {
                Toast.makeText(context, "Descarga completa, instale el apk e inicie sesión nuevamente", Toast.LENGTH_LONG).show();
                SharedPreferences sharedPref = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                SqliteClass.getInstance(context).databasehelp.shipmentSql.deleteShipmentTable();
                SqliteClass.getInstance(context).databasehelp.receptionOrderSql.deleteReceptionOrderTable();
                SqliteClass.getInstance(context).databasehelp.imageSql.deleteImageTable();
                SqliteClass.getInstance(context).databasehelp.locationSql.deleteLocationTable();
                SqliteClass.getInstance(context).databasehelp.compartmentSql.deleteCompartmentTable();
                SqliteClass.getInstance(context).databasehelp.freightSql.deleteFreightTable();
                SqliteClass.getInstance(context).databasehelp.variationSql.deleteVariationTable();
                sharedPref.edit().clear().apply();
                finish();
                Intent i = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(i);
            }
        }
    }

}
