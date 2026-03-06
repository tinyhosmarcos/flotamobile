package com.example.shipmnet.views.activities;

import static com.example.shipmnet.utils.Util.isNotOperationSMCV;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import com.example.shipmnet.BuildConfig;
import com.example.shipmnet.R;
import com.example.shipmnet.views.adapters.TabCompartmentAdapter;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.utils.Position;
import com.example.shipmnet.utils.Util;
import com.example.shipmnet.views.dialog.CommonDialog;
import com.example.shipmnet.views.fragments.compartments.ContometerFragment;
import com.example.shipmnet.views.fragments.compartments.SealNumberFragment;
import com.example.shipmnet.views.fragments.compartments.SecurityInspectionFragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.Objects;

import github.chenupt.springindicator.SpringIndicator;

public class CompartmentsFormActivity extends AppCompatActivity {

    Context context;
    ViewPager viewPager;
    TabCompartmentAdapter sectionsPageAdapter;
    FloatingActionButton floatingActionButton;
    SpringIndicator springIndicator;
    SealNumberFragment fragment1 = new SealNumberFragment();
    SecurityInspectionFragment fragment2 = new SecurityInspectionFragment();
    ContometerFragment fragment3 = new ContometerFragment();
    Position position;
    String operationName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compartments_form);
        Objects.requireNonNull(getSupportActionBar()).setTitle("Compartimientos");
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        context = this;
        position = new Position(context);
        viewPager = findViewById(R.id.view_pager);
        springIndicator =  findViewById(R.id.indicator);
        sectionsPageAdapter = new TabCompartmentAdapter(getSupportFragmentManager());
        SharedPreferences shared = getSharedPreferences("values", Context.MODE_PRIVATE);
        operationName = shared.getString("operation","");
        int numberTitle = 0;
        //if (!isOperationExalmar(operationName)) {
          //  numberTitle++;
            sectionsPageAdapter.addFragment(fragment1, ""+numberTitle);
        //}
        numberTitle++;
        sectionsPageAdapter.addFragment(fragment2, ""+numberTitle);
        numberTitle++;
        sectionsPageAdapter.addFragment(fragment3, ""+numberTitle);
        viewPager.setAdapter(sectionsPageAdapter);
        springIndicator.setViewPager(viewPager);
        floatingActionButton =  findViewById(R.id.floating_done_button);
        floatingActionButton.setOnClickListener(v -> {
            SharedPreferences sharedPref1 = getSharedPreferences("values", Context.MODE_PRIVATE);
            CompartmentModel model1=SqliteClass.getInstance(context).databasehelp.compartmentSql.getCompartmentByPk(sharedPref1.getString("pkCompartimento","1"));
            ShipmentModel shipmentModel = SqliteClass.getInstance(context).databasehelp.shipmentSql.getShipment(sharedPref1.getString("numeroGuia","1"));
            if(Util.checkValidCompartmentComptometer(model1)||(isNotOperationSMCV(operationName)&&Util.checkSimpleValidCompartmentComptometer(model1))){
                    new MaterialAlertDialogBuilder(context)
                            .setTitle("Agregar Compartimento")
                            .setMessage("¿Está seguro de agregar un compartimento? ")
                            .setNegativeButton("Cancelar", null)
                            .setPositiveButton("OK", (dialog, which) -> {
                                double descargado = Double.parseDouble(model1.getTotalVolume());
                                double habia = Double.parseDouble(shipmentModel.getQuantityGalons());
                                double restante = habia -descargado;
                                SqliteClass.getInstance(context).databasehelp.shipmentSql.updateValueShipment(SqliteClass.KEY_SHIPCAPACT,String.valueOf(restante),String.valueOf(shipmentModel.getId_Sql()));
                                Intent intent = new Intent(context, ReceptionOrderFormActivity.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                                Toast.makeText(context, "Se guardó el compartimento.", Toast.LENGTH_SHORT).show();
                                intent.putExtra("response","success");
                                startActivity(intent);
                                finish();
                            })
                            .show();
            } else {
                Toast.makeText(context, "Debe completar todos los campos antes de hacer el envío", Toast.LENGTH_SHORT).show();
            }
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
            CommonDialog.showCompartmentBackDialog(CompartmentsFormActivity.this);
        }
        else if (id == R.id.action_logout) {
            CommonDialog.showLogoutDialog(CompartmentsFormActivity.this,context);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        CommonDialog.showCompartmentBackDialog(CompartmentsFormActivity.this);
    }
}
