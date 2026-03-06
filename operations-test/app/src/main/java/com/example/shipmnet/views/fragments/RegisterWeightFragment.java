package com.example.shipmnet.views.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import com.example.shipmnet.R;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.FreightModel;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.models.VariationModel;
import com.example.shipmnet.utils.Util;
import com.google.android.material.textfield.TextInputEditText;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class RegisterWeightFragment extends Fragment {

    TextInputEditText tara_discharge, gross_weight_discharge, net_weight_discharge,
                charge_60_volume, discharge_60_volume, net_weight_charge;
    TextView variation_diff_weight, variation_percent, notification_variation_1,
            diff_volumens, variation_net, notification_variation_2;
    double volume_to_60 = 0, api_guide = 0, net_weight = 0, diff_net_weight = 0, tara_number = 0, gross_number = 0;
    LinearLayout layout_variation_1,layout_variation_2;
    ShipmentModel shipmentModel;
    ReceptionOrderModel receptionOrder;
    ArrayList<CompartmentModel> compartments;
    String pattern = "###,###.00";
    DecimalFormat decimalFormat;
    String pattern3 = "###,###.000";
    DecimalFormat decimalFormat3;
    double permissible_variation = 0.005;
    boolean isPetro = false;
    public RegisterWeightFragment(){}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        decimalFormat = new DecimalFormat(pattern);
        decimalFormat3 = new DecimalFormat(pattern3);
        View rootView =inflater.inflate(R.layout.fragment_register_weight, container, false);

        SharedPreferences sharedPref = getActivity().getSharedPreferences("values", Context.MODE_PRIVATE);
        SharedPreferences sharedPrefLogin = getActivity().getSharedPreferences("login_preferences",Context.MODE_PRIVATE);
        isPetro = sharedPrefLogin.getString("companyName",
                "PETROLEOS DEL PERU PETROPERU SA").equals("PETROLEOS DEL PERU PETROPERU SA");
        receptionOrder = SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia",""));
        shipmentModel = SqliteClass.getInstance(getActivity()).databasehelp.shipmentSql.getShipment(sharedPref.getString("numeroGuia",""));
        compartments = SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.getAllCompartmentsByPkShipment(sharedPref.getString("numeroCompartimento","-"));

        double sumaTotalVolParRem = 0.0;

        ArrayList<CompartmentModel> compartments = SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.getAllCompartmentsByOrderNumber(sharedPref.getString("numeroGuia","000001"));

        for (int i=0;i<compartments.size();i++) {
            if(compartments.get(i).getPartialVolumenRemaining() != null && !compartments.get(i).getPartialVolumenRemaining().equals("") ){
                double volParRem= Double.parseDouble(compartments.get(i).getPartialVolumenRemaining());
                sumaTotalVolParRem = sumaTotalVolParRem+volParRem;
            }
        }
        initFragment(rootView);
        return rootView;
    }

    private void initFragment(View rootView){
        tara_discharge = rootView.findViewById(R.id.tara_discharge);
        gross_weight_discharge = rootView.findViewById(R.id.gross_weight_discharge);
        net_weight_discharge = rootView.findViewById(R.id.net_weight_discharge);
        net_weight_charge = rootView.findViewById(R.id.net_weight_charge);
        charge_60_volume = rootView.findViewById(R.id.charge_60_volume);
        layout_variation_1 = rootView.findViewById(R.id.layout_variation_1);
        layout_variation_2 = rootView.findViewById(R.id.layout_variation_2);
        if(!isPetro){
            layout_variation_2.setVisibility(View.GONE);
            layout_variation_1.setVisibility(View.GONE);
        }
        charge_60_volume.setText(decimalFormat.format(Double.parseDouble(shipmentModel.getCharged_volume_60())));
        net_weight_charge.setText(decimalFormat3.format(Double.parseDouble(shipmentModel.getNet_weight())));
        discharge_60_volume = rootView.findViewById(R.id.discharge_60_volume);
        variation_diff_weight = rootView.findViewById(R.id.variation_diff_weight);
        variation_percent = rootView.findViewById(R.id.variation_percent);
        notification_variation_1 = rootView.findViewById(R.id.notification_variation_1);
        diff_volumens = rootView.findViewById(R.id.diff_volumens);
        variation_net = rootView.findViewById(R.id.variation_net);
        notification_variation_2 = rootView.findViewById(R.id.notification_variation_2);
        SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(
                SqliteClass.KEY_COMINIHOUVER,
                Util.getHora(),
                String.valueOf(compartments.get(0).getPk())
        );
        tara_discharge.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (filterLong()) {
                    getNetWeight();
                }
            }
        });
        gross_weight_discharge.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (filterLong()) {
                    getNetWeight();
                }
            }
        });

        /*ArrayList<FreightModel> freightModels = SqliteClass.getInstance(getActivity()).databasehelp.freightSql.getFreightActive(
                shipmentModel.getCharge_date(),
                shipmentModel.getOperacionPk()+"",
                shipmentModel.getRouteId(),
                receptionOrder.getProductoId(),
                shipmentModel.getShipment_companyId()
        );*/
        ArrayList<VariationModel> dataVariation =  SqliteClass.getInstance(getActivity()).databasehelp.variationSql.getVariationActive(
                shipmentModel.getCharge_date(),
                shipmentModel.getOperacionPk()+"",
                receptionOrder.getProductoId()
        );
        if (dataVariation.size()>0){
            permissible_variation = dataVariation.get(0).getPermissible_variation()/100;
        } else {
            if(isPetro)
                Toast.makeText(getActivity(),"NO HAY UN VALOR PERMISIBLE CONFIGURADO",Toast.LENGTH_SHORT).show();
            layout_variation_2.setVisibility(View.GONE);
            layout_variation_1.setVisibility(View.GONE);
        }

        if(receptionOrder!=null){
            tara_discharge.setText(receptionOrder.getTare_weight());
            gross_weight_discharge.setText(receptionOrder.getGross_weight());
            if (filterLong()) {
                getNetWeight();
            }
        }


    }
    private boolean filterLong() {
        return tara_discharge.getText().toString().trim().length() >= 1 && gross_weight_discharge.getText().toString().trim().length() >= 1;
    }

    @SuppressLint("SetTextI18n")
    public void getNetWeight(){
        try {
            tara_number = Double.parseDouble(String.valueOf(tara_discharge.getText()));
            gross_number = Double.parseDouble(String.valueOf(gross_weight_discharge.getText()));
            diff_net_weight = gross_number - tara_number;
            diff_net_weight = Math.round(diff_net_weight*1000.0)/1000.0;
            net_weight_discharge.setText(decimalFormat3.format(diff_net_weight) +"");
            double diff_wight_net_variation =  Math.round((Double.parseDouble(shipmentModel.getNet_weight()) - diff_net_weight)*100.0)/100.0 ;
            double variation_percent_number =  Math.round((diff_wight_net_variation/Double.parseDouble(shipmentModel.getNet_weight()))*100.0)/100.0;  ;
            variation_diff_weight.setText("DIFERENCIA DE PESOS NETOS: "+decimalFormat.format(diff_wight_net_variation));
            variation_percent.setText("VARIACIÓN PORCENTUAL EN DIFERENCIA DE PESOS NETOS: "+ decimalFormat.format(variation_percent_number));

            if(variation_percent_number> permissible_variation){
                notification_variation_1.setVisibility(View.VISIBLE);
            } else {
                notification_variation_1.setVisibility(View.GONE);
            }
            double discharge =  Math.round(((diff_net_weight/((141.5/(Double.parseDouble(shipmentModel.getApi_weight())+131.5))*999.016))*264.172)*100.0)/100.0  ;
            discharge_60_volume.setText(decimalFormat.format(discharge)+"");
            double diff_volumen_charge =  Math.round(( discharge - Double.parseDouble(shipmentModel.getCharged_volume_60()))*100.0)/100.0 ;
            diff_volumens.setText("VARIACIÓN BRUTA: " + decimalFormat.format(diff_volumen_charge));
            // TODO: VALIDATE SIGN NEGATIVE
            double lp = - (permissible_variation) * Double.parseDouble(!shipmentModel.getCharged_volume_60().equals("null")?shipmentModel.getCharged_volume_60():"0");
            variation_net.setText("VARIACION PERMISIBLE: " + decimalFormat.format(lp));
            if(diff_volumen_charge<lp){
                notification_variation_2.setVisibility(View.VISIBLE);
                notification_variation_2.setText("SE HA EXCESIDO EL LIMITE PERMISIBLE, LA VARIACION NETA ES: " + decimalFormat.format(lp-diff_volumen_charge));
            } else {
                notification_variation_2.setVisibility(View.VISIBLE);
                notification_variation_2.setText("LA VARIACION NETA ES: 0.00");
            }
            SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(
                    SqliteClass.KEY_RECORD_TARE_WEIGHT,
                    tara_number+"",
                    receptionOrder.getOrderNumber()
            );
            SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(
                    SqliteClass.KEY_RECORD_GROSS_WEIGHT,
                    gross_number+"",
                    receptionOrder.getOrderNumber()
            );
            SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(
                    SqliteClass.KEY_RECORD_NET_WEIGHT,
                    diff_net_weight+"",
                    receptionOrder.getOrderNumber()
            );


            /* Punto de recepción **/
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(
                    SqliteClass.KEY_COMRECPOI,
                    receptionOrder.getId_location_tap(),
                    String.valueOf(compartments.get(0).getPk())
            );
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(
                    SqliteClass.KEY_COMFINRECHOU,
                    Util.getHora(),
                    String.valueOf(compartments.get(0).getPk())
            );

            DecimalFormat df= new DecimalFormat("0.00");
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(
                    SqliteClass.KEY_COM_TOTAL_VOL_60,
                    df.format(discharge),
                    String.valueOf(compartments.get(0).getPk())
            );
        } catch (Exception e){
            e.printStackTrace();
            net_weight_discharge.setText("");
        }
    }
}
