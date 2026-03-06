package com.example.shipmnet.views.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.shipmnet.R;
import com.example.shipmnet.views.adapters.CompartmentAdapter;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.models.VariationModel;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class CompartmentsFragment extends Fragment {

    RecyclerView recyclerView;
    ArrayList<CompartmentModel> compartments;
    Context context;
    EditText comentarios;
    boolean isPetro = false;
    String pattern = "###,###.00";
    TextView diff_volumens, variation_net, notification_variation_2;
    DecimalFormat decimalFormat;
    double permissible_variation = 0.001;
    LinearLayout layout_variation_2;
    ShipmentModel shipmentModel;
    public CompartmentsFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_part_two, container, false);
        context = getContext();
        decimalFormat = new DecimalFormat(pattern);
        recyclerView = rootView.findViewById(R.id.recycler_compartment);
        layout_variation_2 = rootView.findViewById(R.id.layout_variation_2);
        diff_volumens = rootView.findViewById(R.id.diff_volumens);
        variation_net = rootView.findViewById(R.id.variation_net);
        notification_variation_2 = rootView.findViewById(R.id.notification_variation_2);
        SharedPreferences sharedPref = getActivity().getSharedPreferences("values", Context.MODE_PRIVATE);
        SharedPreferences sharedPrefLogin = getActivity().getSharedPreferences("login_preferences",Context.MODE_PRIVATE);
        isPetro = sharedPrefLogin.getString("companyName",
                "PETROLEOS DEL PERU PETROPERU SA").equals("PETROLEOS DEL PERU PETROPERU SA");
        ReceptionOrderModel receptionOrder = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia",""));
        compartments = SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByPkShipment(sharedPref.getString("numeroCompartimento","-"));
        shipmentModel = SqliteClass.getInstance(getActivity()).databasehelp.shipmentSql.getShipment(sharedPref.getString("numeroGuia",""));
        CompartmentAdapter adapter = new CompartmentAdapter(context, compartments);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));

        comentarios = rootView.findViewById(R.id.et_comentario);
        comentarios.setText(receptionOrder.getComment());
        comentarios.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                SqliteClass.getInstance(context).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDCOM, s.toString(),receptionOrder.getOrderNumber());

            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        double total_volume = 0;
        for (int i = 0; i < compartments.size(); i++){
            if (compartments.get(i).getTotalVolume()!=null&&!compartments.get(i).getTotalVolume().equals(""))
                total_volume =+ Double.parseDouble(compartments.get(i).getTotalVolume());
        }
        if(!isPetro){
            layout_variation_2.setVisibility(View.GONE);
        }
        ArrayList<VariationModel> dataVariation =  SqliteClass.getInstance(getActivity()).databasehelp.variationSql.getVariationActive(
                shipmentModel.getCharge_date(),
                shipmentModel.getOperacionPk()+"",
                receptionOrder.getProductoId()
        );
        if (dataVariation.size()>0){
            permissible_variation = dataVariation.get(0).getPermissible_variation()/100;
        } else {
            if (isPetro)
                Toast.makeText(getActivity(),"NO HAY UN VALOR PERMISIBLE CONFIGURADO",Toast.LENGTH_SHORT).show();
            layout_variation_2.setVisibility(View.GONE);
        }
        if (total_volume == 0){
            layout_variation_2.setVisibility(View.GONE);
        }
        double lp = - (permissible_variation) * Double.parseDouble(!shipmentModel.getQuantityGalons().equals("null")?shipmentModel.getQuantityGalons():"0");
        double diff_volumen_charge =  Math.round(( total_volume - Double.parseDouble(shipmentModel.getQuantityGalons()))*100.0)/100.0 ;
        diff_volumens.setText("VARIACIÓN BRUTA: " + decimalFormat.format(diff_volumen_charge));
        variation_net.setText("VARIACION PERMISIBLE: " + decimalFormat.format(lp));
        if(diff_volumen_charge<lp){
            notification_variation_2.setVisibility(View.VISIBLE);
            notification_variation_2.setText("SE HA EXCESIDO EL LIMITE PERMISIBLE, LA VARIACION NETA ES: " + decimalFormat.format(lp-diff_volumen_charge));
        } else {
            notification_variation_2.setVisibility(View.VISIBLE);
            notification_variation_2.setText("LA VARIACION NETA ES: 0.00");
        }

        return rootView;
    }


}
