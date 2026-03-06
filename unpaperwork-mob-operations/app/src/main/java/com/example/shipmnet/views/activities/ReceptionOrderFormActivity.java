package com.example.shipmnet.views.activities;

import static com.example.shipmnet.database.SqliteClass.KEY_IMAORDNUM;
import static com.example.shipmnet.resource.HorizontalValues.galleryEvidencePhotoFragment;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import com.example.shipmnet.BuildConfig;
import com.example.shipmnet.R;
import com.example.shipmnet.views.adapters.TabLayoutAdapter;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ImageModel;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.resource.OnIntentReceived;
import com.example.shipmnet.utils.Position;
import com.example.shipmnet.views.fragments.ControlFragment;
import com.example.shipmnet.views.fragments.DataGeneralFragment;
import com.example.shipmnet.views.fragments.CompartmentsFragment;
import com.example.shipmnet.views.fragments.GalleryEvidencePhotoFragment;
import com.example.shipmnet.views.fragments.RegisterWeightFragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;

import github.chenupt.springindicator.SpringIndicator;

public class ReceptionOrderFormActivity extends AppCompatActivity {
    Context context;
    ViewPager viewPager;
    SpringIndicator springIndicator;
    TabLayout tabs;
    TabLayoutAdapter sectionsPageAdapter;
    FloatingActionButton floatingActionButton;
    DataGeneralFragment fragment1 = new DataGeneralFragment();
    CompartmentsFragment fragment2 = new CompartmentsFragment();
    GalleryEvidencePhotoFragment fragment3 = new GalleryEvidencePhotoFragment();
    private static final int REQUEST = 115;
    ControlFragment fragment4 = new ControlFragment();
    RegisterWeightFragment fragment5 = new RegisterWeightFragment();
    boolean hasPhotoY = false;
    boolean hasPhotoC = false;
    Position position;
    String methodology = "comptometer";
    ReceptionOrderModel receptionOrderModel;
    String operationName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reception_order_form);

        getSupportActionBar().setTitle("Boleta de Recepción");
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        context = this;

        SharedPreferences shared = getSharedPreferences("values", Context.MODE_PRIVATE);
        receptionOrderModel = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getReceptionOrder(shared.getString("numeroGuia",""));
        methodology = shared.getString("methodology","comptometer");
        operationName = shared.getString("operation","");

        tabs = findViewById(R.id.tabs);
        viewPager = findViewById(R.id.view_pager);
        springIndicator = findViewById(R.id.indicator);
        sectionsPageAdapter = new TabLayoutAdapter(getSupportFragmentManager());
        position = new Position(context);

        position.actualizarPosicion(context,true);

        sectionsPageAdapter.addFragment(fragment1, getString(R.string.form_part_one));
        if(methodology.equals("comptometer")){
            sectionsPageAdapter.addFragment(fragment2, getString(R.string.form_part_two));
            sectionsPageAdapter.addFragment(fragment4, getString(R.string.form_part_control));
        } else if (methodology.equals("weight")){
            sectionsPageAdapter.addFragment(fragment5, "DESCARGA POR PESO");
        }
        sectionsPageAdapter.addFragment(fragment3, getString(R.string.form_part_three));

        viewPager.setAdapter(sectionsPageAdapter);
        tabs.setupWithViewPager(viewPager);

        if(getIntent().hasExtra("response")){
            if(getIntent().getExtras().getString("response").equals("success")){ /* Means this comes from Compartment Activity*/
                TabLayout.Tab compartmentTab = tabs.getTabAt(1);
                compartmentTab.select();
            }
            else if(getIntent().getExtras().getString("response").equals("photoSaved")){ /* Means this comes from PicturePreview Activity*/
                if(methodology.equals("comptometer")){
                    TabLayout.Tab compartmentTab;
                    compartmentTab = tabs.getTabAt(3);
                    compartmentTab.select();
                } else if (methodology.equals("weight")){
                    TabLayout.Tab compartmentTab = tabs.getTabAt(2);
                    compartmentTab.select();
                }
            }
        }

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {}
            @Override
            public void onPageSelected(int position) {
                floatingActionButton.setVisibility(View.VISIBLE);
            }
            @Override
            public void onPageScrollStateChanged(int state) {}
        });

        floatingActionButton = findViewById(R.id.btn_validate_order);
        floatingActionButton.setOnClickListener(v -> {
            hasPhotoY = SqliteClass.getInstance(context).databasehelp.imageSql.checkIfExistsPhoto(shared.getString("numeroGuia",""),"PU");
            hasPhotoC = SqliteClass.getInstance(context).databasehelp.imageSql.checkIfExistsPhoto(shared.getString("numeroGuia",""),"PC");
            // no es necesario controlar que todos los compartimentos haya sido descargados, hay casos en los que no se descargan
            if(checkDataGeneral()){
                if(methodology.equals("comptometer")){
                    ArrayList<ImageModel> imageModels = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByField(receptionOrderModel.getOrdernNumberApi(),KEY_IMAORDNUM);
                    if(imageModels.size()>0){
                        SharedPreferences sharedPref = getSharedPreferences("values", Context.MODE_PRIVATE);

                        ArrayList<CompartmentModel> listCompartment = SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByPkShipment(sharedPref.getString("numeroCompartimento","-"));
                        double volumeTotalCompartment= 0.0;
                        for(int i=0;i<listCompartment.size();i++){
                            if(listCompartment.get(i).getTotalVolume() != null && !listCompartment.get(i).getTotalVolume().equals("") ){
                                volumeTotalCompartment = volumeTotalCompartment+Double.parseDouble(listCompartment.get(i).getTotalVolume());
                            }
                        }
                        ShipmentModel shipmentModel = SqliteClass.getInstance(context).databasehelp.shipmentSql.getShipment(sharedPref.getString("numeroGuia",""));

                        double galGuide = Double.parseDouble(shipmentModel.getTotalGalons());
                        double galCurrentGuide = Double.parseDouble(shipmentModel.getQuantityGalons());
                        double resting = galGuide - volumeTotalCompartment;
                        double currentResting = galCurrentGuide - volumeTotalCompartment;
                        if(resting>=1){
                            alertFaltaDecargar(volumeTotalCompartment,currentResting);
                        } else {
                            alertValidad();
                        }
                    } else {
                        Toast.makeText(getApplicationContext(),"No ha tomado una foto como evidencia",Toast.LENGTH_SHORT).show();
                    }
                } else if(methodology.equals("weight")) {
                    ArrayList<ImageModel> imageModels = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByField(receptionOrderModel.getOrdernNumberApi(),KEY_IMAORDNUM);
                    if(imageModels.size()>0){
                        SharedPreferences sharedPref = getSharedPreferences("values", Context.MODE_PRIVATE);
                        ArrayList<CompartmentModel> listCompartment = SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByPkShipment(sharedPref.getString("numeroCompartimento","-"));
                        double volumeTotalCompartment = 0;
                        for(int i=0;i<listCompartment.size();i++){
                            if(listCompartment.get(i).getTotalVolume60() != null && !listCompartment.get(i).getTotalVolume60().equals("") ){
                                volumeTotalCompartment = volumeTotalCompartment+Double.parseDouble(listCompartment.get(i).getTotalVolume60());
                            }
                        }
                        if (volumeTotalCompartment > 0) {
                            alertValidad();
                        } else {
                            Toast.makeText(getApplicationContext(),"El volumen descargado esta en 0",Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(getApplicationContext(),"No ha tomado una foto como evidencia",Toast.LENGTH_LONG).show();
                    }
                }
            } else {
                Toast.makeText(getApplicationContext(),"No ha llenado todos los datos generales",Toast.LENGTH_SHORT).show();
            }
        });
    }
    public void alertFaltaDecargar(double restante, double descargado){
        SharedPreferences shared = getSharedPreferences("values", Context.MODE_PRIVATE);
        new MaterialAlertDialogBuilder(context)
                .setTitle("Alerta")
                .setMessage("Se ha descargado "+restante+", faltando  "+descargado+ " ¿Va a generar otra boleta bajo la misma Guia de Remisión mas adelante?")
                .setNegativeButton("NO", (dialog, which) -> {
                   SqliteClass.getInstance(context).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDCAPRES,"no",shared.getString("numeroGuia",""));
                   alertValidad();
                })
                .setPositiveButton("SI", (dialog, which) -> {
                    SqliteClass.getInstance(context).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDCAPRES,"si",shared.getString("numeroGuia",""));
                    alertValidad();
                }).show();
    }

    public void alertValidad(){
        SharedPreferences shared = getSharedPreferences("values", Context.MODE_PRIVATE);
        SharedPreferences sharedPrefOrder = getSharedPreferences(shared.getString("numeroGuia","000001"), Context.MODE_PRIVATE);
        SharedPreferences.Editor editor= sharedPrefOrder.edit();
        new MaterialAlertDialogBuilder(context)
                .setTitle("Confirmación")
                .setMessage("¿Está seguro de pasar a validar la creación de la Boleta de Recepción?")
                .setNegativeButton("CANCELAR", null)
                .setPositiveButton("ACEPTAR", (dialog, which) -> {
                    position.actualizarPosicion(context,false);
                    editor.putString("final_flag","false");
                    editor.apply();
                    Intent i = new Intent(context, ReceptionOrderValidationActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(i);
                    finish();

                }).show();
    }

    public boolean checkDataGeneral(){
        boolean isValid = true;
        SharedPreferences sharedPref = this.getSharedPreferences("values", Context.MODE_PRIVATE);
        ReceptionOrderModel receptionOrderModel = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia",""));
        String date=receptionOrderModel.getReceptionDate();
        if(date.equals(" ") || date.equals("-") || date.equals("")) return false;
        return isValid;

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
            Intent i = new Intent(context, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
    @Override
    public void onBackPressed() {
        position.actualizarPosicion(context,false);
        Intent i = new Intent(context, MainActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(i);
        finish();
        super.onBackPressed();
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST) {
            if (grantResults.length <= 0 || grantResults[0] != PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(context, "El aplicativo necesita permisos.", Toast.LENGTH_LONG).show();
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 80) {
            OnIntentReceived mIntentListener2 = galleryEvidencePhotoFragment;
            if (mIntentListener2 != null) {
                mIntentListener2.onIntent(data, resultCode);
            }
        }
    }
}
