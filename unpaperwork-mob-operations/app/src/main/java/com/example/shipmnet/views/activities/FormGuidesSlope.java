package com.example.shipmnet.views.activities;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shipmnet.BuildConfig;
import com.example.shipmnet.R;
import com.example.shipmnet.views.adapters.PhotoAdapter;
import com.example.shipmnet.config.ConstValue;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ImageModel;
import com.example.shipmnet.models.PhotoEvidence;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.network.Common;
import com.example.shipmnet.network.ConnectionDetector;
import com.example.shipmnet.resource.HorizontalValues;
import com.example.shipmnet.utils.Position;
import com.example.shipmnet.utils.Protocol;
import com.example.shipmnet.views.dialog.CommonDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class FormGuidesSlope extends AppCompatActivity {

    Context context;
    FloatingActionButton btn_form_register, takephotoevidence;
    TextInputEditText guide_number, volume_charge, volume_charge_60, api, tara, wight_gross;
    TextInputLayout form_text_input_guide_number, form_text_input_volume_charge,
            form_text_input_volume_charge_60, form_text_input_api, form_text_input_tara,
            form_text_input_wight_gross;
    TextView weight_net_form, weight_net_diff_form, weight_variation_charge_form, result_charge, header_photo;
    String methodology;
    int idSQL,idAPI;
    ProgressDialog dialog;
    ConnectionDetector connectionDetector;
    ArrayList<CompartmentModel> compartments;
    double volume_to_60 = 0, api_guide = 0, net_weight = 0, diff_net_weight = 0, tara_number = 0, gross_number = 0;
    boolean isPetro;
    Protocol protocol;
    ShipmentModel currentShipment;
    private final int CAPTURE_IMAGE_ACTIVITY_REQUEST_CODE = 1;
    private RecyclerView recyclerView;
    private static final int REQUEST = 112;
    private PhotoAdapter adapter;
    private RecyclerView.LayoutManager layoutManager;
    private List<PhotoEvidence> list;
    String label_select_type_photo;
    TextInputEditText comment;
    String mCurrentPhotoPath;
    String pattern = "###,###.##";
    DecimalFormat decimalFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_guides_slope);
        decimalFormat = new DecimalFormat(pattern);
        getSupportActionBar().setTitle("Registro de Carga");
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        context = this;
        protocol= new Protocol();
        connectionDetector = new ConnectionDetector(context);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            methodology = extras.getString("methodology");
            idSQL = extras.getInt("idSQL");
            idAPI = extras.getInt("idAPI");
            isPetro = extras.getBoolean("isPetro");
        }
        initActivity();
        initForm();
    }

    private String zeroToEmpty(String number){
        if (number.equals("0"))
            return "";
        return number;
    }

    private void initForm() {
        ArrayList<ShipmentModel> shipmentModels = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentsByParam(SqliteClass.KEY_SHIPIDID,idSQL+"");
        if(shipmentModels.size()==1){
            currentShipment = shipmentModels.get(0);
            guide_number.setText(zeroToEmpty(currentShipment.getShipmentNumber()));
            volume_charge.setText(zeroToEmpty(currentShipment.getQuantityGalons()));
            volume_charge_60.setText(zeroToEmpty(currentShipment.getCharged_volume_60()));
            api.setText(zeroToEmpty(currentShipment.getApi_weight()));
            tara.setText(zeroToEmpty(currentShipment.getTare_weight()));
            wight_gross.setText(zeroToEmpty(currentShipment.getGross_weight()));
            if(methodology.equals("weight")){
                if (filterLongWeightCharge()) {
                    result_charge.setVisibility(View.VISIBLE);
                    weight_net_form.setVisibility(View.VISIBLE);
                    getNetWeightCharge();
                    getVariationCharge();
                } else {
                    result_charge.setVisibility(View.GONE);
                    weight_net_form.setVisibility(View.GONE);
                    net_weight = 0;
                }
                if (filterLongWeightPetro()&&isPetro) {
                    result_charge.setVisibility(View.VISIBLE);
                    weight_net_diff_form.setVisibility(View.VISIBLE);
                    getNetWeightPetro();
                    getVariationCharge();
                } else {
                    result_charge.setVisibility(View.GONE);
                    weight_net_diff_form.setVisibility(View.GONE);
                    diff_net_weight = 0;
                }
            } else {
                result_charge.setVisibility(View.GONE);
                weight_net_form.setVisibility(View.GONE);
                weight_net_diff_form.setVisibility(View.GONE);
            }
        }

        form_text_input_guide_number.setVisibility(View.VISIBLE);

        if (methodology.equals("weight")){
            form_text_input_volume_charge_60.setVisibility(View.VISIBLE);
            form_text_input_api.setVisibility(View.VISIBLE);
            form_text_input_tara.setVisibility(View.VISIBLE);
            form_text_input_wight_gross.setVisibility(View.VISIBLE);
        } else {
            form_text_input_volume_charge.setVisibility(View.VISIBLE);
        }

    }

    @SuppressLint("SetTextI18n")
    public void getNetWeightCharge(){
        try {
            volume_to_60 = Double.parseDouble(String.valueOf(volume_charge_60.getText()));
            api_guide = Double.parseDouble(String.valueOf(api.getText()));
            net_weight = (volume_to_60 * ((141.5 / (api_guide + 131.5)) * 999.016)) / 264.172;
            net_weight = Math.round(net_weight*100.0)/100.0;
            weight_net_form.setText("Peso neto de carga: " + decimalFormat.format(net_weight) + " Kg");
        } catch (Exception e){
            weight_net_form.setText("Peso neto de carga: ERROR");
        }
    }

    @SuppressLint("SetTextI18n")
    public void getNetWeightPetro(){
        try {
            tara_number = Double.parseDouble(String.valueOf(tara.getText()));
            gross_number = Double.parseDouble(String.valueOf(wight_gross.getText()));
            diff_net_weight = gross_number - tara_number;
            diff_net_weight = Math.round(diff_net_weight*100.0)/100.0;
            weight_net_diff_form.setText("Peso Neto (B. fuera de terminal): " + decimalFormat.format(diff_net_weight) + " Kg");
        } catch (Exception e){
            weight_net_diff_form.setText("Peso Neto (B. fuera de terminal): ERROR");
        }
    }

    @SuppressLint("SetTextI18n")
    public void getVariationCharge(){
        try {
            if(diff_net_weight!=0 && net_weight!=0){
                weight_variation_charge_form.setVisibility(View.VISIBLE);
                double variation = Math.round (((diff_net_weight - net_weight)/net_weight)*100.0)/100.0;
                weight_variation_charge_form.setText("Variacion de Carga " + decimalFormat.format(variation) + " %");
            } else {
                weight_variation_charge_form.setVisibility(View.GONE);
            }
        } catch (Exception e){
            weight_variation_charge_form.setText("Variacion de Carga: ERROR");
            weight_variation_charge_form.setVisibility(View.GONE);
        }
    }

    private boolean filterLongWeightCharge() {
        return volume_charge_60.getText().toString().trim().length() > 2 && api.getText().toString().trim().length() >= 1;
    }
    private boolean filterLongWeightPetro() {
        return tara.getText().toString().trim().length() >= 1 && wight_gross.getText().toString().trim().length() >= 1;
    }

    private void initActivity(){
        btn_form_register = findViewById(R.id.btn_form_register);
        guide_number = findViewById(R.id.guide_number);
        volume_charge = findViewById(R.id.volume_charge);
        volume_charge_60 = findViewById(R.id.volume_charge_60);
        api = findViewById(R.id.api);
        tara = findViewById(R.id.tara);
        wight_gross = findViewById(R.id.wight_gross);
        weight_net_form = findViewById(R.id.weight_net_form);
        weight_net_diff_form = findViewById(R.id.weight_net_diff_form);
        weight_variation_charge_form = findViewById(R.id.weight_variation_charge_form);
        result_charge = findViewById(R.id.result_charge);

        form_text_input_guide_number = findViewById(R.id.form_text_input_guide_number);
        form_text_input_volume_charge = findViewById(R.id.form_text_input_volume_charge);
        form_text_input_volume_charge_60 = findViewById(R.id.form_text_input_volume_charge_60);
        form_text_input_api = findViewById(R.id.form_text_input_api);
        form_text_input_tara = findViewById(R.id.form_text_input_tara);
        form_text_input_wight_gross = findViewById(R.id.form_text_input_wight_gross);
        header_photo = findViewById(R.id.header_photo);

        volume_charge_60.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (filterLongWeightCharge()) {
                    result_charge.setVisibility(View.VISIBLE);
                    weight_net_form.setVisibility(View.VISIBLE);
                    getNetWeightCharge();
                    getVariationCharge();
                } else {
                    result_charge.setVisibility(View.GONE);
                    weight_net_form.setVisibility(View.GONE);
                    net_weight = 0;
                }
            }
        });
        api.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (filterLongWeightCharge()) {
                    result_charge.setVisibility(View.VISIBLE);
                    weight_net_form.setVisibility(View.VISIBLE);
                    getNetWeightCharge();
                    getVariationCharge();
                } else {
                    result_charge.setVisibility(View.GONE);
                    weight_net_form.setVisibility(View.GONE);
                    net_weight = 0;
                }
            }
        });
        wight_gross.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (filterLongWeightPetro()) {
                    result_charge.setVisibility(View.VISIBLE);
                    weight_net_diff_form.setVisibility(View.VISIBLE);
                    getNetWeightPetro();
                    getVariationCharge();
                } else {
                    result_charge.setVisibility(View.GONE);
                    weight_net_diff_form.setVisibility(View.GONE);
                    diff_net_weight = 0;
                }
            }
        });
        tara.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (filterLongWeightPetro()) {
                    result_charge.setVisibility(View.VISIBLE);
                    weight_net_diff_form.setVisibility(View.VISIBLE);
                    getNetWeightPetro();
                    getVariationCharge();
                } else {
                    result_charge.setVisibility(View.GONE);
                    weight_net_diff_form.setVisibility(View.GONE);
                    diff_net_weight = 0;
                }
            }
        });

        btn_form_register.setOnClickListener(v -> {
            if(methodology.equals("weight")){
                try {
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateValueShipment(SqliteClass.KEY_SHIP_API,api_guide,idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SHIPNUM,String.valueOf(guide_number.getText()),idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateValueShipment(SqliteClass.KEY_SHIP_CHARGE_VOLUME_60,volume_to_60,idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateValueShipment(SqliteClass.KEY_SHIP_NET,net_weight,idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateValueShipment(SqliteClass.KEY_SHIP_TARA,tara_number,idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateValueShipment(SqliteClass.KEY_SHIP_GROSS,gross_number,idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateValueShipment(SqliteClass.KEY_SHIP_DIFF_NET,diff_net_weight,idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SHIPSTA,"ready",idSQL+"");
                    if(connectionDetector.isConnectingToInternet()){
                        Calendar c = Calendar.getInstance();
                        Date nowMinus15 = c.getTime();
                        String pattern = "yyyy-MM-dd";
                        @SuppressLint("SimpleDateFormat") SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
                        String currentDate =  simpleDateFormat.format(nowMinus15) + "T00:00:00";
                        JSONObject jsonObject= new JSONObject();
                        try {
                            jsonObject.put("number",String.valueOf(guide_number.getText()));
                            jsonObject.put("api_weight",api_guide);
                            jsonObject.put("net_weight",net_weight);
                            jsonObject.put("diff_net_weight",diff_net_weight);
                            jsonObject.put("tare_weight",tara_number);
                            jsonObject.put("gross_weight",gross_number);
                            jsonObject.put("state","ready");
                            // TODO : VALIDATE NUMBER
                            Common.patchShipment(context,jsonObject,ConstValue.SHIPMENT_ORDER+idAPI+"/");
                            SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SEND_SERVER,"si",idSQL+"");
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        JSONObject jsonObjectCompartment = new JSONObject();
                        JSONObject detailCompartment = new JSONObject();
                        try {
                            detailCompartment.put("quantity_60",volume_to_60);
                            detailCompartment.put("quantity",null);
                            jsonObjectCompartment.put("shipment_document_product",detailCompartment);
                            compartments = SqliteClass.getInstance(context).
                                    databasehelp.compartmentSql.getAllCompartmentsByPkShipment(idAPI+"");
                            if(compartments.size()>0){
                                Common.patchShipment(context,jsonObjectCompartment,
                                        ConstValue.SHIPMENT_PRODUCT_COMPARTMENT+compartments.get(0).getPk()+"/");
                                createEvidence(list);
                            }
                            new getDraftOrders().execute(currentDate);

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    } else {
                        SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SEND_SERVER,"no",idSQL+"");
                        Toast.makeText(context,"REGISTRO EXITOSO, SE ENVIARA CUANDO SE CONECTE A INTERNET", Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e){
                    e.printStackTrace();
                    Toast.makeText(context,"ERROR EN EL REGISTRO, REVISE SI LA INFORMACION ES CORRECTA", Toast.LENGTH_LONG).show();
                }
            } else { // CONTOMETRO
                try {
                    double volume_number = Double.parseDouble(String.valueOf(volume_charge.getText()));
                    if(volume_number<=0){
                        Toast.makeText(context,"INGRESE UN VALOR VÁLIDO", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SHIPNUM,String.valueOf(guide_number.getText()),idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateValueShipment(SqliteClass.KEY_SHIPQUAGAL,volume_number,idSQL+"");
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SHIPSTA,"ready",idSQL+"");
                    if(connectionDetector.isConnectingToInternet()){
                        Calendar c = Calendar.getInstance();
                        Date nowMinus15 = c.getTime();
                        String pattern = "yyyy-MM-dd";
                        @SuppressLint("SimpleDateFormat") SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
                        String currentDate =  simpleDateFormat.format(nowMinus15) + "T00:00:00";
                        JSONObject jsonObject= new JSONObject();
                        try {
                            jsonObject.put("number",String.valueOf(guide_number.getText()));
                            jsonObject.put("state","ready");
                            Common.patchShipment(context,jsonObject,ConstValue.SHIPMENT_ORDER+idAPI+"/");
                            SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SEND_SERVER,"si",idSQL+"");
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        JSONObject jsonObjectCompartment = new JSONObject();
                        JSONObject detailCompartment = new JSONObject();
                        try {
                            detailCompartment.put("quantity_60",0);
                            detailCompartment.put("quantity",volume_number);
                            jsonObjectCompartment.put("shipment_document_product",detailCompartment);
                            compartments = SqliteClass.getInstance(context).
                                    databasehelp.compartmentSql.getAllCompartmentsByPkShipment(idAPI+"");
                            if(compartments.size()>0){
                                Common.patchShipment(context,jsonObjectCompartment,
                                        ConstValue.SHIPMENT_PRODUCT_COMPARTMENT+compartments.get(0).getPk()+"/");
                                createEvidence(list);
                            }
                            new getDraftOrders().execute(currentDate);

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    } else {
                        SqliteClass.getInstance(context).databasehelp.shipmentSql.updateShipment(SqliteClass.KEY_SEND_SERVER,"no",idSQL+"");
                        Toast.makeText(context,"REGISTRO EXITOSO, SE ENVIARA CUANDO SE CONECTE A INTERNET", Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e){
                    e.printStackTrace();
                    Toast.makeText(context,"ERROR EN EL REGISTRO, REVISE SI LA INFORMACION ES CORRECTA", Toast.LENGTH_LONG).show();
                }
            }
        });

        takephotoevidence = findViewById(R.id.takephotoevidence);
        takephotoevidence.setOnClickListener(v -> checkOpenCamera());
        recyclerView = findViewById(R.id.recicler_photos);
        recyclerView.setHasFixedSize(true);
        layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.HORIZONTAL,false);
        recyclerView.setLayoutManager(layoutManager);
        list = new ArrayList();
        adapter = new PhotoAdapter(list, FormGuidesSlope.this, header_photo);
        recyclerView.setAdapter(adapter);
    }

    private static boolean hasPermissions(Context context, String... permissions) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && context != null && permissions != null) {
            for (String permission : permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }
        return true;
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case REQUEST: {
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    openCamera();
                } else {
                    Toast.makeText(context, "El aplicativo necesita permisos.", Toast.LENGTH_LONG).show();
                }
            }
        }
    }

    public static boolean isLocationEnabled(Context context) {
        int locationMode = 0;
        String locationProviders;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT){
            try {
                locationMode = Settings.Secure.getInt(context.getContentResolver(), Settings.Secure.LOCATION_MODE);

            } catch (Settings.SettingNotFoundException e) {
                e.printStackTrace();
                return false;
            }
            return locationMode != Settings.Secure.LOCATION_MODE_OFF;
        }else{
            locationProviders = Settings.Secure.getString(context.getContentResolver(), Settings.Secure.LOCATION_PROVIDERS_ALLOWED);
            return !TextUtils.isEmpty(locationProviders);
        }
    }

    public void checkOpenCamera(){
        if(!isLocationEnabled(context)){
            Toast.makeText(context, "EL GPS NO ESTA HABILITADO", Toast.LENGTH_LONG).show();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            String[] PERMISSIONS = {android.Manifest.permission.READ_EXTERNAL_STORAGE,android.Manifest.permission.WRITE_EXTERNAL_STORAGE};
            if (!hasPermissions(context, PERMISSIONS)) {
                ActivityCompat.requestPermissions((Activity) context, PERMISSIONS, REQUEST );
            } else {
                openCamera();
            }
        } else {
            openCamera();
        }
    }

    public void openCamera() {
        AlertDialog alertDialog;
        AlertDialog.Builder builder = new AlertDialog.Builder(FormGuidesSlope.this);
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view_modal = inflater.inflate(R.layout.dialog_settings, null);
        Button btnFire = view_modal.findViewById(R.id.btn_ok);
        Button btnCancel = view_modal.findViewById(R.id.btn_cancel);
        Spinner spinner = view_modal.findViewById(R.id.spnr_type_photo);
        comment = view_modal.findViewById(R.id.comment_photo);
        ArrayList<String> type_photos = new ArrayList<>();
        type_photos.add("-");
        type_photos.add("UNIDAD DE TRANSPORTE");
        if(methodology.equals("weight")) {
            type_photos.add("TICKET DE PESOS");
        }
        type_photos.add("DOCUMENTO");
        spinner.setAdapter(new ArrayAdapter<>(context, android.R.layout.simple_list_item_1,type_photos));
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                label_select_type_photo = type_photos.get(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        builder.setView(view_modal);
        alertDialog = builder.create();
        btnFire.setOnClickListener(view1 -> {
            if(label_select_type_photo.equals("")||label_select_type_photo.equals("-")){
                Toast.makeText(context, "Seleccione un tipo",Toast.LENGTH_SHORT).show();
                return;
            }
            Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            try {
                File photoFile = null;
                try {
                    photoFile = createImageFile();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
                if (photoFile != null) {
                    i.putExtra(MediaStore.EXTRA_OUTPUT,
                            FileProvider.getUriForFile(this,
                                    context.getApplicationContext().getPackageName() + ".provider", photoFile));
                }
                startActivityForResult(i, CAPTURE_IMAGE_ACTIVITY_REQUEST_CODE);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(context,"NO HAY CÁMARAS DISPONIBLES",Toast.LENGTH_SHORT).show();
            }
            alertDialog.dismiss();
        });
        btnCancel.setOnClickListener(view12 -> alertDialog.dismiss());
        alertDialog.show();
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Bitmap imageBitmap = null;
        if (requestCode == CAPTURE_IMAGE_ACTIVITY_REQUEST_CODE) {
            try {
                if (resultCode == RESULT_OK) {
                    try {
                        imageBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), Uri.parse(mCurrentPhotoPath));
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    int origWidth = Objects.requireNonNull(imageBitmap).getWidth();
                    int origHeight = imageBitmap.getHeight();
                    int targetWidth = 400;
                    int targetHeight = 600;
                    Location location = Position.getLastBestLocation(context);
                    if (origWidth<=origHeight) {
                        if (origWidth > targetWidth) {
                            int destHeight = origHeight / (origWidth / targetWidth);
                            Bitmap b2 = Bitmap.createScaledBitmap(imageBitmap, targetWidth, destHeight, false);
                            ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                            b2.compress(Bitmap.CompressFormat.JPEG, 80, outStream);
                            PhotoEvidence photoEvidence = new PhotoEvidence(
                                    b2,
                                    label_select_type_photo,
                                    "",comment.getText().toString(),
                                    ""+idAPI,
                                    location.getLongitude()+"",
                                    location.getLatitude()+"",
                                    new Date() + ""
                            );
                            adapter.addElement(photoEvidence);
                        } else {
                            PhotoEvidence photoEvidence = new PhotoEvidence(
                                    imageBitmap,
                                    label_select_type_photo,
                                    "",
                                    comment.getText().toString(),
                                    ""+idAPI,
                                    location.getLongitude()+"",
                                    location.getLatitude()+"",
                                    new Date() + "");
                            adapter.addElement(photoEvidence);
                        }
                    } else {
                        if (origHeight > targetHeight) {
                            int destWidth = origWidth / (origHeight / targetHeight);
                            Bitmap b2 = Bitmap.createScaledBitmap(imageBitmap, destWidth, targetHeight, false);
                            ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                            b2.compress(Bitmap.CompressFormat.JPEG, 80, outStream);
                            PhotoEvidence photoEvidence = new PhotoEvidence(b2, label_select_type_photo,"",comment.getText().toString(),""+idAPI,
                                    location.getLongitude()+"",
                                    location.getLatitude()+"",
                                    new Date() + "");
                            adapter.addElement(photoEvidence);
                        } else {
                            PhotoEvidence photoEvidence = new PhotoEvidence(imageBitmap, label_select_type_photo,"",comment.getText().toString(),""+idAPI,
                                    location.getLongitude()+"",
                                    location.getLatitude()+"",
                                    new Date() + "");
                            adapter.addElement(photoEvidence);
                        }
                    }
                    ImageModel imageModel = new ImageModel(0,
                            HorizontalValues.photoCompliance,
                            idAPI+"",
                            "",
                            "0",
                            "Slope",
                            "No",
                            location.getLongitude()+"",
                            location.getLatitude()+"",
                            new Date() + "",
                            label_select_type_photo,
                            "",
                            comment.getText().toString()
                    );
                    SqliteClass.getInstance(context).databasehelp.imageSql.addImage(imageModel);
                } else if (resultCode == RESULT_CANCELED) {
                    Toast.makeText(this, "No hay seleccion de foto", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, "Ocurrio un error ...", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void createEvidence(List<PhotoEvidence> arrayList) {
        for (int i = 0; i<arrayList.size();i++){
            Common.postImage(context,arrayList.get(i),ConstValue.SHIPMENT_PHOTO,"shipment_document");
        }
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
            CommonDialog.showFormGuideBackDialog(FormGuidesSlope.this);
        }
        else if (id == R.id.action_logout) {
            CommonDialog.showLogoutDialog(FormGuidesSlope.this,context);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        CommonDialog.showFormGuideBackDialog(FormGuidesSlope.this);
    }


    @SuppressLint("StaticFieldLeak")
    class getDraftOrders extends AsyncTask<String, Void, String> {

        @Override
        protected void onPreExecute() {
            dialog = ProgressDialog.show(FormGuidesSlope.this, "", getString(R.string.action_loading), true);
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String s) {
            Toast.makeText(context,"REGISTRO EXITOSO", Toast.LENGTH_LONG).show();
            finish();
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
                String token = sharedPrefLogin.getString("token","default");

                JSONArray jsonarrayOrders = new JSONArray(protocol.getJson(ConstValue.GET_ORDER + "?created__gte="+keys[0],token));
                if(jsonarrayOrders.length()>0){
                for (int i = 0; i < jsonarrayOrders.length(); i++) {
                    JSONObject obj;
                        obj = jsonarrayOrders.getJSONObject(i);
                    JSONObject jsonProduct = new JSONObject(obj.getString("shipment_document_product"));
                    JSONObject jsonProductDetail = new JSONObject(jsonProduct.getString("product"));
                    JSONObject jsonTransportUnit = new JSONObject(obj.getString("transport_unit"));
                    JSONObject jsonOperation = null;
                    try {
                        jsonOperation = new JSONObject(obj.getString("operation"));
                    } catch (JSONException ignored) { }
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
                        if (jsonOperation!=null){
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

    private File createImageFile() throws IOException {
        // Create an image file name
        @SuppressLint("SimpleDateFormat") String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,
                ".jpg",
                storageDir
        );
        mCurrentPhotoPath = "file:" + image.getAbsolutePath();
        return image;
    }

    @Override
    protected void onDestroy()
    {
        super.onDestroy();
        if (dialog!=null && dialog.isShowing()){
            dialog.dismiss();
        }
    }

}