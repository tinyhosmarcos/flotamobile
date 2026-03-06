package com.example.shipmnet.views.fragments;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shipmnet.R;
import com.example.shipmnet.views.adapters.ShipmentAdapter;
import com.example.shipmnet.config.ConstValue;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.network.ConnectionDetector;
import com.example.shipmnet.utils.Protocol;
import java.util.ArrayList;

public class ShipmentsFragment extends Fragment {
    ArrayList<ShipmentModel> shipments;
    Context context;
    RecyclerView recyclerView;
    SearchView editsearch;
    TextView empty;
    Protocol protocol;
    ConnectionDetector connectionDetector;
    LinearLayout lnt_filter, lnt_detail_filter;
    Spinner spinner_options,spinner_option_select;
    CardView crd_ok,crd_cancel;
    String param="";
    ArrayList<ShipmentModel> getShipments;
    ArrayList<ShipmentModel> shipmentsFilters;
    ArrayList<String> options_result , options;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_shipments, container, false);
        context = getActivity();
        protocol= new Protocol();
        connectionDetector = new ConnectionDetector(context);
        shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentClean();
        shipmentsFilters = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentClean();
        empty =  root.findViewById(R.id.tv_empty);
        recyclerView =  root.findViewById(R.id.recycler_view);
        editsearch =  root.findViewById(R.id.searchView);
        editsearch.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (newText == null || newText.trim().isEmpty()) {
                    resetSearch();
                    return false;
                }
                ArrayList<ShipmentModel> filteredValues = new ArrayList<>(shipments);
                for (ShipmentModel value : shipments) {
                    if (!value.getShipmentNumber().toLowerCase().contains(newText.toLowerCase())) {
                        filteredValues.remove(value);
                    }
                }
                getList(filteredValues);
                return false;
            }
        });

        getList(shipments);

        lnt_filter =  root.findViewById(R.id.lnt_filter_shipment);
        lnt_filter.setOnClickListener(v -> {
            Dialog dialog = new Dialog(context);
            dialog.setContentView(R.layout.dialog_filter);
            spinner_options=  dialog.findViewById(R.id.spnr_filter_general);
            lnt_detail_filter =  dialog.findViewById(R.id.lnt_detail_filter);
            crd_ok =  dialog.findViewById(R.id.ideaCard_ok);
            crd_cancel =  dialog.findViewById(R.id.ideaCard_cancel);
            options = new ArrayList<>();
            options_result= new ArrayList<>();
            options.add("Seleccione");      //0
            options.add("Mostrar Todo");            //1
            options.add("Empresa de Transporte");   //2
            options.add("Tractos");               //3
            options.add("Conductores");             //4
            options.add("Estado de G.Remisión");    //5
            options.add("Operación");    //6

            ArrayAdapter<String> adapterFilter=new ArrayAdapter<>(context,android.R.layout.simple_spinner_dropdown_item,options);
            spinner_options.setAdapter(adapterFilter);
            spinner_option_select=  dialog.findViewById(R.id.spnr_filter_detail);
            spinner_options.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    lnt_detail_filter.setVisibility(View.GONE);

                    switch (position){
                        case 0:
                            options_result.clear();
                            lnt_detail_filter.setVisibility(View.GONE);
                            break;

                        case 1:
                            options_result.clear();
                            getList(shipments);
                            dialog.dismiss();
                            break;

                        case 2:
                            options_result.clear();
                            param=SqliteClass.KEY_SHIPSHIPCOMP;
                            for (int i = 0; i<shipmentsFilters.size();i++){
                                if(!options_result.contains(shipmentsFilters.get(i).getShipment_company())){
                                    options_result.add(shipmentsFilters.get(i).getShipment_company());
                                }
                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;

                        case 3:
                            options_result.clear();
                            param=SqliteClass.KEY_SHIPPLATRA;
                            for (int i = 0; i<shipmentsFilters.size();i++){
                                if(!options_result.contains(shipmentsFilters.get(i).getPlateTracto())){
                                    options_result.add(shipmentsFilters.get(i).getPlateTracto());
                                }

                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;

                        case 4:
                            options_result.clear();
                            param=SqliteClass.KEY_SHIPDRI;
                            for (int i = 0; i<shipmentsFilters.size();i++){
                                if(!options_result.contains(shipmentsFilters.get(i).getDriver())){
                                    options_result.add(shipmentsFilters.get(i).getDriver());
                                }
                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;

                        case 5:
                            options_result.clear();
                            param=SqliteClass.KEY_SHIPSTA;
                            options_result.add("Activos");
                            options_result.add("En Proceso");
                            lnt_detail_filter.setVisibility(View.VISIBLE);

                            break;

                        case 6:
                            options_result.clear();
                            param=SqliteClass.KEY_OPERACINAME;
                            for (int i = 0; i<shipmentsFilters.size();i++){
                                if(!options_result.contains(shipmentsFilters.get(i).getOperacionName()) && shipmentsFilters.get(i).getOperacionName()!=null){
                                    options_result.add(shipmentsFilters.get(i).getOperacionName());
                                }
                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;
                        default:
                            break;
                    }
                    ArrayAdapter<String> adapterFilter_result=new ArrayAdapter<>(context,android.R.layout.simple_spinner_dropdown_item,options_result);
                    spinner_option_select.setAdapter(adapterFilter_result);
                }
                @Override
                public void onNothingSelected(AdapterView<?> parent) {}
            });

            spinner_option_select.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if(param.equals(SqliteClass.KEY_SHIPSTA)){
                        if(position==0){
                            getShipments = SqliteClass.getInstance(getActivity()).databasehelp.shipmentSql.getAllShipmentByType(ConstValue.SHIPMENT_READY);
                        } else if (position==1){
                            getShipments = SqliteClass.getInstance(getActivity()).databasehelp.shipmentSql.getAllShipmentByType(ConstValue.SHIPMENT_ON_PROGRESS);

                        }
                    }else {
                        getShipments =SqliteClass.getInstance(getActivity()).databasehelp.shipmentSql.getAllShipmentsByParam(param,options_result.get(position));
                    }

                }
                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            dialog.show();

            crd_ok.setOnClickListener(v1 -> {
                try {
                    if(param.equals("") || param.equals("Seleccione")){
                        Toast.makeText(context,"Debe seleccionar un filtro",Toast.LENGTH_LONG).show();
                    }else {
                        getList(getShipments);
                    }

                }catch (Exception e)
                {
                    e.printStackTrace();
                }
                dialog.dismiss();
            });
            crd_cancel.setOnClickListener(v12 -> dialog.dismiss());
        });

        return root;
    }

    public void getList(ArrayList<ShipmentModel> list){
        empty.setVisibility(View.VISIBLE);
        if(list.size()>0){
            empty.setVisibility(View.GONE);
            ShipmentAdapter adapter = new ShipmentAdapter(context, list);
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
    }

    public void resetSearch() {
        shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentClean();
        getList(shipments);
    }

    @Override
    public void onResume() {
        super.onResume();
        shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentClean();
        ShipmentAdapter adapter = new ShipmentAdapter(context, shipments);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}