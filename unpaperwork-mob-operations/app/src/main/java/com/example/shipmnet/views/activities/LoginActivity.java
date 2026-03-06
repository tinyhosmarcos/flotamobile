package com.example.shipmnet.views.activities;

import static com.example.shipmnet.utils.Util.getLast30Date;
import static com.example.shipmnet.utils.Util.transformNull2Number;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.shipmnet.BuildConfig;
import com.example.shipmnet.R;
import com.example.shipmnet.config.ConstValue;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.FreightModel;
import com.example.shipmnet.models.LocationTapsModel;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.models.VariationModel;
import com.example.shipmnet.network.Common;
import com.example.shipmnet.network.ConnectionDetector;
import com.example.shipmnet.utils.Protocol;
import com.google.android.material.textview.MaterialTextView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {

    ProgressDialog dialog;
    EditText et_user, et_pass;
    TextView name_version;
    ImageView settings_env;
    ImageView showHideBtn;
    MaterialTextView txtBranch;
    ConnectionDetector cd;
    Common common;
    Context context;
    Protocol protocol;
    String url;
    boolean flag_show = false;

    @RequiresApi(api = Build.VERSION_CODES.Q)
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_new);
        context = this;
        common = new Common();
        cd = new ConnectionDetector(this);
        protocol = new Protocol();

        int accessFinePermission = ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION);
        int accessCoarsePermission = ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION);
        int accessLocationPermission = ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_BACKGROUND_LOCATION);
        int accessCamera = ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA);
        int accessWriteExternalStorage = ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE);

        if (accessFinePermission != PackageManager.PERMISSION_GRANTED &&
                accessCoarsePermission != PackageManager.PERMISSION_GRANTED &&
                accessLocationPermission != PackageManager.PERMISSION_GRANTED &&
                accessCamera != PackageManager.PERMISSION_GRANTED &&
                accessWriteExternalStorage != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION,
                            Manifest.permission.ACCESS_BACKGROUND_LOCATION,
                            Manifest.permission.CAMERA,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE
                    }, 0);
        }
        SharedPreferences sharedPref = getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
        String logueado = sharedPref.getString("logueado", "inactive");
        String oldAppVersion = sharedPref.getString("app_version", "");
        String currentAppVersion = BuildConfig.VERSION_NAME;

        if (currentAppVersion.equals(oldAppVersion) && logueado.equals("active")) {
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        }

        txtBranch = findViewById(R.id.txtBranch);
        et_user = findViewById(R.id.username);
        et_pass = findViewById(R.id.password);
        name_version = findViewById(R.id.name_version);
        settings_env = findViewById(R.id.settings_env);
        showHideBtn = findViewById(R.id.showHideBtn);
        txtBranch.setText("");
        showHideBtn.setOnClickListener(view -> {
            if (!flag_show) {
                et_pass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                showHideBtn.setBackgroundResource(R.drawable.ic_baseline_visibility_24);
            } else {
                et_pass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                showHideBtn.setBackgroundResource(R.drawable.ic_baseline_visibility_off_24);
            }
            flag_show = !flag_show;
        });
        name_version.setText("VERSIÓN: " + BuildConfig.VERSION_NAME);

        Button btLogin = findViewById(R.id.bt_login);
        btLogin.setOnClickListener(v -> {
            if (et_user.getText().toString().length() == 0) {
                et_user.setError("Ingrese Usuario");
            } else if (et_pass.getText().toString().length() == 0) {
                et_pass.setError("Ingrese Contraseña");
            } else {
                if (cd.isConnectingToInternet()) {
                    setUrlApi(et_user.getText().toString());
                    new loginTask().execute(true);
                } else {
                    Toast.makeText(getApplicationContext(), "Shipment - Su dispositivo no cuenta con conexión a internet.", Toast.LENGTH_LONG).show();
                }
            }
        });

        settings_env.setOnClickListener(view -> {
            AlertDialog alertDialog;
            AlertDialog.Builder builder = new AlertDialog.Builder(LoginActivity.this);
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View view_modal = inflater.inflate(R.layout.dialog_setting_env, null);
            Button btnFire = view_modal.findViewById(R.id.btn_ok);
            Button btnCancel = view_modal.findViewById(R.id.btn_cancel);
            EditText et_obs = view_modal.findViewById(R.id.et_env);
            SharedPreferences sharedPref1 = getSharedPreferences("ev_settings", Context.MODE_PRIVATE);
            String url = sharedPref1.getString("baseurl", ConstValue.BASE_URL);
            et_obs.setText(url);
            builder.setView(view_modal);
            alertDialog = builder.create();
            btnFire.setOnClickListener(view1 -> {
                SharedPreferences.Editor editor_env = sharedPref.edit();
                editor_env.putString("baseurl", et_obs.getText().toString());
                editor_env.apply();
                ConstValue.BASE_URL = et_obs.getText().toString();
                switch (ConstValue.BASE_URL.substring(8, 11)) {
                    case "dev":
                        txtBranch.setText("DEVELOPMENT");
                        break;
                    case "stg":
                        txtBranch.setText("STAYING");
                        break;
                    default:
                        txtBranch.setText("");
                        break;
                }
                alertDialog.dismiss();
                Intent i = getBaseContext().getPackageManager()
                        .getLaunchIntentForPackage(getBaseContext().getPackageName());
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(i);
            });
            btnCancel.setOnClickListener(view12 -> alertDialog.dismiss());
            alertDialog.show();
        });
    }

    public void setUrlApi(String username) {
        String prefix = username.split("\\.")[0];
        switch (prefix) {
            case "sandbox":
                ConstValue.BASE_URL = ConstValue.BASE_URL_SANDBOX;
                txtBranch.setText("SANDBOX");
                break;
            case "dev":
                ConstValue.BASE_URL = ConstValue.BASE_URL_DEV;
                txtBranch.setText("DEVELOPMENT");
                break;
            case "qa":
                ConstValue.BASE_URL = ConstValue.BASE_URL_QA;
                txtBranch.setText("TESTING");
                break;
            default:
                if (ConstValue.IS_PRODUCTION) {
                    ConstValue.BASE_URL = ConstValue.BASE_URL_PROD;
                    txtBranch.setText("");
                }
                break;
        }
        et_user.setText(username.replace(prefix + ".", ""));
    }

    class loginTask extends AsyncTask<Boolean, Void, String> {
        String user, password;

        @Override
        protected void onPreExecute() {
            user = et_user.getText().toString();
            password = et_pass.getText().toString();
            SqliteClass.getInstance(context).databasehelp.
                    onUpgrade(SqliteClass.getInstance(context).databasehelp.getReadableDatabase(), 1, 2);
            dialog = ProgressDialog.show(LoginActivity.this, "", getString(R.string.action_loading), true);
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String result) {
            if (result != null) {
                Toast.makeText(getApplicationContext(), result, Toast.LENGTH_LONG).show();
            } else {
                SharedPreferences sharedPref = getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPref.edit();
                editor.putString("logueado", "active");
                editor.putString("app_version", BuildConfig.VERSION_NAME);
                editor.apply();
                ConstValue.setFinTarea("no");
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
            dialog.dismiss();
        }

        @Override
        protected String doInBackground(Boolean... params) {
            String responseString = null;
            try {
                String app_version = BuildConfig.VERSION_NAME;

                JSONObject jsonLogin = new JSONObject();
                jsonLogin.put("username", user);
                jsonLogin.put("password", password);
                jsonLogin.put("app_version", app_version);

                /* LOGIN */
                JSONObject jObj = protocol.postJsonLogin(ConstValue.JSON_LOGIN, jsonLogin);
                String error = jObj.optString("error");
                String token = jObj.optString("token");
                if (!error.equals("")) {
                    responseString = jObj.getString("error");
                } else if (token.equals("empty")) {
                    responseString = jObj.getString("Usuario y/o contraseña incorrectos.");
                } else {
                    /* To keep session open if the user has not logged out */
                    SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editorLogin = sharedPrefLogin.edit();
                    editorLogin.putString("token", token);
                    JSONObject operator = new JSONObject(jObj.getString("operator"));
                    editorLogin.putString("operator", operator.getString("id"));
                    editorLogin.apply();
                    /* Data of cloud server */
                    JSONObject jsonUser = new JSONObject(jObj.getString("user"));
                    editorLogin.putString("id", jsonUser.getString("id"));
                    try {
                        JSONObject jsonCompany = new JSONObject(jsonUser.getString("company"));
                        editorLogin.putString("companyName", jsonCompany.getString("name"));
                    } catch (JSONException ignored) {
                    }
                    editorLogin.apply();
                    /* Reference guides */
                    url = ConstValue.SHIPMENT_ORDER_DRAFT;
                    JSONArray jsonarrayDraftInProgram = new JSONArray(protocol.getJson(url, jObj.getString("token")));
                    for (int i = 0; i < jsonarrayDraftInProgram.length(); i++) {
                        JSONObject obj = jsonarrayDraftInProgram.getJSONObject(i);
                        ShipmentModel modelNew = new ShipmentModel();
                        modelNew.setSend_server("");
                        modelNew.setCompany(obj.getString("company"));
                        modelNew.setCustomer_company(obj.getString("customer_company"));
                        modelNew.setShipment_company(obj.getString("shipment_company"));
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

                    /* Reference guides */
                    url = ConstValue.SHIPMENT_ORDER_ACTIVE + "?created__gte=" + getLast30Date();
                    JSONArray jsonarray = new JSONArray(protocol.getJson(url, jObj.getString("token")));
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

                    /* ADD locations, points receipts */
                    url = ConstValue.GET_LOCATION;
                    LocationTapsModel locationTapsModel = new LocationTapsModel();
                    JSONArray jsonarrayLocation = new JSONArray(protocol.getJson(url, jObj.getString("token")));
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

                    /* ADD Freight data */
                    url = ConstValue.GET_FREIGHT;
                    FreightModel freightModel = new FreightModel();
                    JSONArray jsonArrayFreight = new JSONArray(protocol.getJson(url, jObj.getString("token")));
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

                    /* ADD Variation data */
                    url = ConstValue.GET_VARIATION;
                    VariationModel variationModel = new VariationModel();
                    JSONArray jsonArrayVariation = new JSONArray(protocol.getJson(url, jObj.getString("token")));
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

                    /* Reception Tickets */
                    url = ConstValue.GET_ORDER + "?created__gte=" + getLast30Date();
                    JSONArray jsonarrayOrders = new JSONArray(protocol.getJson(url, jObj.getString("token")));
                    if (jsonarrayOrders.length() > 0) {
                        for (int i = 0; i < jsonarrayOrders.length(); i++) {
                            JSONObject obj = jsonarrayOrders.getJSONObject(i);
                            JSONObject jsonProduct = new JSONObject(obj.getString("shipment_document_product"));
                            JSONObject jsonProductDetail = new JSONObject(jsonProduct.getString("product"));
                            JSONObject jsonTranportUnit = new JSONObject(obj.getString("transport_unit"));
                            JSONObject jsonOperation = null;
                            try {
                                jsonOperation = new JSONObject(obj.getString("operation"));
                            } catch (JSONException ignored) {
                            }
                            JSONArray jsonArrayCistern = (JSONArray) jsonTranportUnit.get("cisterns"); //its Array
                            JSONObject jsonCisterns = new JSONObject(jsonArrayCistern.get(0).toString());
                            JSONArray jsonArraytracto = (JSONArray) jsonTranportUnit.get("tractos");  //its Array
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
                            if (jsonOperation != null) {
                                model.setReoperaciName(jsonOperation.getString("name"));
                            }
                            SqliteClass.getInstance(context).databasehelp.receptionOrderSql.addReceptionOrder(model);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                responseString = "Error al recuperar la información del portal.";
            }
            return responseString;
        }

        @Override
        protected void onProgressUpdate(Void... values) {
            super.onProgressUpdate(values);
        }

        @Override
        protected void onCancelled() {
            super.onCancelled();
        }

        @Override
        protected void onCancelled(String result) {
            super.onCancelled(result);
        }

    }

}
