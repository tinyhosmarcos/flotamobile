package com.example.shipmnet.views.activities;

import static com.example.shipmnet.database.SqliteClass.KEY_IMAORDNUM;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatCheckedTextView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.example.shipmnet.BuildConfig;
import com.example.shipmnet.R;
import com.example.shipmnet.config.ConstValue;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ImageModel;
import com.example.shipmnet.models.PhotoEvidence;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.network.Common;
import com.example.shipmnet.network.ConnectionDetector;
import com.example.shipmnet.utils.Position;
import com.example.shipmnet.utils.Protocol;
import com.example.shipmnet.utils.Util;
import com.example.shipmnet.views.dialog.CommonDialog;
import com.gis.drawingview.DrawingView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class ReceptionOrderValidationActivity extends AppCompatActivity {

    Context context;
    DrawingView  dv_smcv;
    Button btClearSmcv, btValide;

    String imageFileName = "";
    String mCurrentPhotoPath = "";
    Common common;
    ProgressBar progressBar;
    ConnectionDetector cd;
    AppCompatCheckedTextView nameFirma;
    Protocol protocol;
    boolean hasPhotoUnity = false;
    ReceptionOrderModel receptionOrder;
    ArrayList<ImageModel> images;

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reception_order_validation);
        protocol= new Protocol();
        context = this;
        cd = new ConnectionDetector(this);
        progressBar = findViewById(R.id.loading);
        nameFirma = findViewById(R.id.nameFirma);

        Objects.requireNonNull(getSupportActionBar()).setTitle("Validar Boleta de Recepción");
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        SharedPreferences sharedPref = getSharedPreferences("values",Context.MODE_PRIVATE);
        receptionOrder = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia",""));
        ShipmentModel shipmentModel = SqliteClass.getInstance(context).databasehelp.shipmentSql.getShipment(sharedPref.getString("numeroGuia",""));
        nameFirma.setText("Firma por "+shipmentModel.getCustomer_company()+".");
        dv_smcv = findViewById(R.id.drawing_view_smcv);
        btClearSmcv = findViewById(R.id.btn_clear_smcv);
        btClearSmcv.setOnClickListener(v -> dv_smcv.undo());

        btValide = findViewById(R.id.btn_send);
        btValide.setOnClickListener(v -> {
            //SqliteClass.getInstance(context).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDRESSIGDAT, "no",receptionOrder.getOrderNumber());
            String dialog="";
            String comentario=receptionOrder.getComment();
            if(comentario.equals("")||comentario.equals(" ")){
                dialog="Está a punto de guardar y validar esta Boleta de Recepción.\n¿Desea continuar con la acción?\nNOTA \nLa boleta no tiene ninguna observación";
            }else {
                dialog="Está a punto de guardar y validar esta Boleta de Recepción.\n¿Desea continuar con la acción?";
            }
            new MaterialAlertDialogBuilder(context)
                    .setTitle(getString(R.string.alert_dialog_title))
                    .setMessage(dialog)
                    .setNegativeButton(context.getString(R.string.alert_dialog_cancel), null)
                    .setPositiveButton("Ok", (dialog1, which) -> {
                        try{
                            mCurrentPhotoPath = "";
                            saveEditedImage(dv_smcv.getBitmap());
                            ImageModel signatureSMCV = new ImageModel(
                                    0,
                                    mCurrentPhotoPath,
                                    receptionOrder.getOrdernNumberApi(),
                                    receptionOrder.getOrderNumber(),
                                    "0", "S", "SMCV","","","","","","");

                            SqliteClass.getInstance(context).databasehelp.imageSql.addImage(signatureSMCV);
                            SqliteClass.getInstance(context).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDRESSIGDAT,Util.getFecha()+ " " +Util.getHora(),receptionOrder.getOrderNumber());
                            SqliteClass.getInstance(context).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORD_METHODOLOGY,sharedPref.getString("methodology","comptometer"),receptionOrder.getOrderNumber());
                            ArrayList<ImageModel> imageModels = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByField(receptionOrder.getOrdernNumberApi(),KEY_IMAORDNUM);
                            if (cd.isConnectingToInternet()) {
                                if(imageModels.size()>0){
                                    new sendDataTask().execute(true);
                                } else {
                                    Toast.makeText(getApplicationContext(),"Shipment - Necesita al menos una foto como evidencia del trabajo realizado",Toast.LENGTH_LONG).show();
                                }
                            } else {
                                Toast.makeText(getApplicationContext(),"Shipment - Su dispositivo no cuenta con conexión a internet. \n Los datos seran guardados para ser enviados una ves el equipo tenga conexión",Toast.LENGTH_LONG).show();
                                //ShipmentModel shipmentModel = SqliteClass.getInstance(context).databasehelp.shipmentSql.getShipment(sharedPref.getString("numeroGuia",""));
                                SqliteClass.getInstance(context).databasehelp.shipmentSql.changeState(String.valueOf(shipmentModel.getId_Sql()), "2");
                                Intent i = new Intent(context, MainActivity.class);
                                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                                context.startActivity(i);
                                finish();
                            }
                        }
                        catch (Exception e){
                            e.printStackTrace();
                        }
                    }).show();
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_inner, menu);
        menu.findItem(R.id.action_version2).setTitle(BuildConfig.VERSION_NAME);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if(id == android.R.id.home){
            finish();
        }
        else if (id == R.id.action_logout) {
            CommonDialog.showLogoutDialog(ReceptionOrderValidationActivity.this, context);
        }
        return super.onOptionsItemSelected(item);
    }

    private File createImageFile() throws IOException {
        @SuppressLint("SimpleDateFormat") String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        imageFileName = "JPEG_" + timeStamp;
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(imageFileName, ".jpg", storageDir );
        mCurrentPhotoPath = image.getAbsolutePath();
        return image;
    }

    private void saveEditedImage(Bitmap bitmap) {
        File file;
        try {
            file = createImageFile();
            OutputStream outputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
            outputStream.flush();
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        finish();
    }

    private Bitmap getBitmapFromUri(String url_path){
        Bitmap imageBitmap = null;
        try {
            imageBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), Uri.parse(url_path));
            int origWidth = Objects.requireNonNull(imageBitmap).getWidth();
            int origHeight = imageBitmap.getHeight();
            int targetWidth = 400;
            int targetHeight = 600;
            if (origWidth<=origHeight) {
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

    public void createEvidence(List<ImageModel> arrayList){
        for (int i = 0; i<arrayList.size();i++){
            if (!arrayList.get(i).getType().equals("S") && !arrayList.get(i).getType().equals("Slope") && getBitmapFromUri(arrayList.get(i).getName())!=null){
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
                Common.postImage(context,photoEvidence,ConstValue.ORDER_PHOTO,"receipt_ballot");
            }
        }
    }

    class sendDataTask extends AsyncTask<Boolean, Void, String> {

        @Override
        protected void onPreExecute() {
            progressBar.setVisibility(View.VISIBLE);
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String result) {
            if(result.equals("")){
                ArrayList<ImageModel> images = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByField(receptionOrder.getOrdernNumberApi(), KEY_IMAORDNUM);
                createEvidence(images);
                for(int x=0; x<images.size(); x++){
                    SqliteClass.getInstance(context).databasehelp.imageSql.deleteImage(images.get(x).getOrderNumber());
                }
                new sendCompartimentTask().execute(true);
            }
        }

        @Override
        protected String doInBackground(Boolean... params) {
            String responseString = "";
            SharedPreferences sharedPref = getSharedPreferences("values",Context.MODE_PRIVATE);
            ShipmentModel shipmentModel=SqliteClass.getInstance(context).databasehelp.shipmentSql.getShipment(sharedPref.getString("numeroGuia",""));
            images = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByField(receptionOrder.getOrdernNumberApi(), KEY_IMAORDNUM);
            HashMap<String, String> base64images = new HashMap<>();
            for(int x=0; x<images.size(); x++){
                if(images.get(x).getType().equals("S")) {
                    String firm=Util.getFileToByte(images.get(x).getName());
                    base64images.put("signatureSMCV", firm);
                }
            }
            try {
                common = new Common();
                DecimalFormat df= new DecimalFormat("#.0000000000");
                Double latitud,longitud;
                try {
                    latitud = Double.parseDouble(receptionOrder.getLatitude());
                    longitud = Double.parseDouble(receptionOrder.getLongitude());
                } catch (Exception e) {
                    if(Position.getLastBestLocation(context)!=null){
                        Location location = Position.getLastBestLocation(context);
                        latitud = location.getLatitude();
                        longitud = location.getLongitude();
                    }else {
                        latitud = Double.parseDouble(sharedPref.getString("lastLatitud",""));
                        longitud = Double.parseDouble(sharedPref.getString("lastLongitud",""));
                    }
                }
                ArrayList<CompartmentModel> compartments= SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByOrderNumber(sharedPref.getString("numeroGuia","000001"));
                double volumenesTotalCompartimentos=0.0;
                for(int i=0;i<compartments.size();i++){
                    if(Util.checkValidCompartmentComptometer(compartments.get(i))){
                        volumenesTotalCompartimentos=volumenesTotalCompartimentos+Double.parseDouble(compartments.get(i).getTotalVolume());
                    }
                }
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("transport_unit",Integer.parseInt(shipmentModel.getTranport_unitId()));
                jsonobj.put("driver", Integer.parseInt(shipmentModel.getDriverId()));
                jsonobj.put("shipment_document_product", Integer.parseInt(shipmentModel.getShipment_document_shipment_document_productsID()));
                jsonobj.put("location_tap", Integer.parseInt(receptionOrder.getId_location_tap()));
                jsonobj.put("creation_comment", receptionOrder.getComment());
                if(sharedPref.getString("methodology","comptometer").equals("comptometer")){
                    jsonobj.put("cistern_waiting_shift",receptionOrder.getCistern_waiting_shift());
                    jsonobj.put("physical",receptionOrder.getPhysical());
                }
                jsonobj.put("receipt_ballot_date", receptionOrder.getReceptionDate());
                jsonobj.put("receipt_ballot_responsible_signature", base64images.get("signatureSMCV"));
                if (receptionOrder.getResponsible_signature_datetime()!=null&&!receptionOrder.getResponsible_signature_datetime().equals("")
                &&!receptionOrder.getResponsible_signature_datetime().equals("no"))
                    jsonobj.put("responsible_signature_datetime", receptionOrder.getResponsible_signature_datetime());
                jsonobj.put("observation_approbation","Sin Observaciones");
                jsonobj.put("latitude",Double.parseDouble(df.format(latitud)));
                jsonobj.put("longitude",Double.parseDouble(df.format(longitud)));
                jsonobj.put("programming_cistern",receptionOrder.getProgramming_cistern());
                jsonobj.put("water_test",receptionOrder.getWater_test());
                jsonobj.put("multiload",receptionOrder.getMultiload());
                jsonobj.put("transaction_number",receptionOrder.getTransaction_number());
                jsonobj.put("final_flag", receptionOrder.getFinal_flag().equals("true"));
                jsonobj.put("tare_weight",receptionOrder.getTare_weight());
                jsonobj.put("gross_weight",receptionOrder.getGross_weight());
                jsonobj.put("net_weight",receptionOrder.getNet_weight());
                jsonobj.put("methodology",sharedPref.getString("methodology","comptometer"));
                Common.putBallot(context,jsonobj,ConstValue.PUT_ORDER+receptionOrder.getOrdernNumberApi()+"/");
                //if(sharedPref.getString("methodology","comptometer").equals("comptometer")){
                    //double galonesGuias = Double.parseDouble(shipmentModel.getTotalGalons());
                    //double galonesGuiasActuales = Double.parseDouble(shipmentModel.getQuantityGalons());
                    //double restanteActual=galonesGuiasActuales-volumenesTotalCompartimentos;
                    //double porcentaje_admisible=(galonesGuias*1)/100;

                    //JSONObject jsonObjectShipm = new JSONObject();
                    //jsonObjectShipm.put("pk",shipmentModel.getId());
                    //if(restanteActual<=porcentaje_admisible){
                        //JSONObject jsonObject=Util.convertModel1(shipmentModel,ConstValue.SHIPMENT_COMPLETED);
                        //jsonObject.put("shipment_company_id",shipmentModel.getId());
                        //Common.putShipment(context,jsonObject,ConstValue.SHIPMENT_ORDER_PUT+shipmentModel.getId()+"/");
                    //}
                //} else if (sharedPref.getString("methodology","comptometer").equals("weight")){
                    //JSONObject jsonObject=Util.convertModel1(shipmentModel,ConstValue.SHIPMENT_COMPLETED);
                    //jsonObject.put("shipment_company_id",shipmentModel.getId());
                    //Common.putShipment(context,jsonObject,ConstValue.SHIPMENT_ORDER_PUT+shipmentModel.getId()+"/");
                //}
                SqliteClass.getInstance(context).databasehelp.shipmentSql.deleteShipment(shipmentModel.getId_Sql());
            } catch (Exception e) {
                responseString = e.toString();
                e.printStackTrace();
            }
            return responseString;
        }
    }

    class sendCompartimentTask extends AsyncTask<Boolean, Void, String>{

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String s) {
            progressBar.setVisibility(View.GONE);
            SharedPreferences sharedPref = getSharedPreferences("values",Context.MODE_PRIVATE);
            SharedPreferences sharedPrefGuia = getSharedPreferences(sharedPref.getString("numeroGuia",""),Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPrefGuia.edit();
            int ordernumberId = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getId(sharedPref.getString("numeroGuia",""),sharedPref.getString("numeroGuia",""));
            SqliteClass.getInstance(context).databasehelp.receptionOrderSql.deleteReceipt(ordernumberId);
            editor.clear();
            Intent i = new Intent(ReceptionOrderValidationActivity.this, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
            finish();
            super.onPostExecute(s);
        }

        @Override
        protected String doInBackground(Boolean... booleans) {
            SharedPreferences sharedPref = getSharedPreferences("values",Context.MODE_PRIVATE);
            JSONObject jsonCompartiment;
            ReceptionOrderModel receptionOrder = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia",""));
            ArrayList<CompartmentModel> compartments= SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByOrderNumber(sharedPref.getString("numeroGuia","000001"));
            for(int i = 0; i< compartments.size(); i++){
                CompartmentModel model = compartments.get(i);
                if(sharedPref.getString("methodology","comptometer").equals("comptometer")){
                    jsonCompartiment = new JSONObject();
                    try {
                        jsonCompartiment.put("start_time", model.getInitialHourVerification() );
                        jsonCompartiment.put("valve_box", model.getValvBox() );
                        jsonCompartiment.put("discharge_valve1", model.getValvCharge() );
                        jsonCompartiment.put("discharge_valve2", model.getValvCharge_2() );
                        jsonCompartiment.put("manhole1", model.getManhole() );
                        jsonCompartiment.put("manhole2", model.getManhole_2() );
                        jsonCompartiment.put("cap_state", model.getManholeCoverState() );
                        jsonCompartiment.put("mahole_stains", model.getNoSpotManhole() );
                        jsonCompartiment.put("plataform_stains", model.getNoSpotPlatform() );
                        jsonCompartiment.put("discharge_valve_state", model.getValvChargeState() );
                        jsonCompartiment.put("state_vapor_recup_valve", model.getRecupValueVapeState() );
                        jsonCompartiment.put("reception_point",receptionOrder.getLocation_tap());
                        jsonCompartiment.put("contometer_identificator", model.getContometerIdent() );
                        jsonCompartiment.put("inicial_lecture", model.getInitialLecture()!=null&&!model.getInitialLecture().equals("")?model.getInitialLecture():0.0);
                        jsonCompartiment.put("final_lecture", model.getFinalLecture()!=null&&!model.getFinalLecture().equals("")?model.getFinalLecture():0.0);
                        //jsonCompartiment.put("final_lecture", model.getFinalLecture() );
                        jsonCompartiment.put("partial_volumen", model.getPartialVolume() );
                        //jsonCompartiment.put("remainder_inicial_lecture", model.getInitialLectureRemaining() );
                        jsonCompartiment.put("remainder_inicial_lecture", model.getInitialLectureRemaining()!=null&&!model.getInitialLectureRemaining().equals("")?model.getInitialLectureRemaining():0.0);
                        jsonCompartiment.put("remainder_final_lecture", model.getFinalLectureRemaining()!=null&&!model.getFinalLectureRemaining().equals("")?model.getFinalLectureRemaining():0.0);
                        //jsonCompartiment.put("remainder_final_lecture", model.getFinalLectureRemaining() );
                        jsonCompartiment.put("remainder_partial_volumen", model.getPartialVolumenRemaining() );
                        jsonCompartiment.put("total_volumen", model.getTotalVolume() );
                        jsonCompartiment.put("reception_final_time", model.getFinalReceptionHour() );
                        jsonCompartiment.put("cistern_compartiment", model.getPkCisternCompartme());
                        jsonCompartiment.put("receipt_ballot",receptionOrder.getOrdernNumberApi());
                        jsonCompartiment.put("shipment_document_product_compartiment",model.getPk());
                        Common.sendWorkPostRequest(context,jsonCompartiment,ConstValue.POST_COMPARTMENT);
                        SqliteClass.getInstance(context).databasehelp.compartmentSql.deleteCopartiment(String.valueOf(model.getPk()));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (sharedPref.getString("methodology","comptometer").equals("weight")){
                    jsonCompartiment = new JSONObject();
                    try {
                        jsonCompartiment.put("start_time", model.getInitialHourVerification() );
                        jsonCompartiment.put("reception_point",receptionOrder.getLocation_tap());
                        jsonCompartiment.put("total_volumen_60", model.getTotalVolume60() );
                        jsonCompartiment.put("reception_final_time", model.getFinalReceptionHour());
                        jsonCompartiment.put("cistern_compartiment", model.getPkCisternCompartme());
                        jsonCompartiment.put("receipt_ballot",receptionOrder.getOrdernNumberApi());
                        jsonCompartiment.put("shipment_document_product_compartiment",model.getPk());
                        Common.sendWorkPostRequest(context,jsonCompartiment,ConstValue.POST_COMPARTMENT);
                        SqliteClass.getInstance(context).databasehelp.compartmentSql.deleteCopartiment(String.valueOf(model.getPk()));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            return null;
        }
    }

}
