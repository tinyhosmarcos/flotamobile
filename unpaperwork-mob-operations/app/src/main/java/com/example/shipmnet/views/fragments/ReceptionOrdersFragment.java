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
import com.example.shipmnet.views.adapters.ReceptionAdapter;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.ReceptionOrderModel;

import java.util.ArrayList;

public class ReceptionOrdersFragment extends Fragment {
    ArrayList<ReceptionOrderModel> receiptOrders;
    ArrayList<ReceptionOrderModel> receiptOrdersFilters;
    ArrayList<ReceptionOrderModel> getReceiptOrdersFilters;
    Context context;
    RecyclerView recyclerView;
    SearchView editsearch;
    TextView empty;
    LinearLayout lnt_filter, lnt_detail_filter;
    Spinner spinner_options,spinner_option_select;
    CardView crd_ok,crd_cancel;
    String param="";
    ArrayList<String> options_result , options;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_reception_orders, container, false);
        context = getContext();

        recyclerView =  root.findViewById(R.id.recycler_view_order);
        receiptOrders = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getAllReceptionOrder();
        receiptOrdersFilters = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getAllReceptionOrder();
        empty =  root.findViewById(R.id.tv_empty);

        editsearch =  root.findViewById(R.id.searchView);
        editsearch.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (newText == null || newText.trim().isEmpty()) {
                    resetSearch();
                    return false;
                }
                ArrayList<ReceptionOrderModel> filteredValues = new ArrayList<>(receiptOrders);
                for (ReceptionOrderModel value : receiptOrders) {
                    if (!value.getOrderNumber().toLowerCase().contains(newText.toLowerCase())) {
                        filteredValues.remove(value);
                    }
                }
                getList(filteredValues);
                return false;
            }
        });
        getList(receiptOrders);

        lnt_filter =  root.findViewById(R.id.lnt_filter);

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
            options.add("Tractos");                 //3
            options.add("Conductores");             //4
            options.add("Cisternas");               //5
            options.add("Operación");               //6

            ArrayAdapter<String> adapterFilter=new ArrayAdapter<>(context,android.R.layout.simple_spinner_dropdown_item,options);
            spinner_options.setAdapter(adapterFilter);
            spinner_option_select= dialog.findViewById(R.id.spnr_filter_detail);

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
                            getList(receiptOrders);
                            dialog.dismiss();
                            break;
                        case 2:
                            options_result.clear();
                            param="aro_tra_com";
                            for (int i = 0; i<receiptOrdersFilters.size();i++){
                                if(!options_result.contains(receiptOrdersFilters.get(i).getTransportCompany())){
                                    options_result.add(receiptOrdersFilters.get(i).getTransportCompany());
                                }
                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;
                        case 3:
                            options_result.clear();
                            param="aro_tra_pla";
                            for (int i = 0; i<receiptOrdersFilters.size();i++){
                                if(!options_result.contains(receiptOrdersFilters.get(i).getTractPlate())){
                                    options_result.add(receiptOrdersFilters.get(i).getTractPlate());
                                }
                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;
                        case 4:
                            options_result.clear();
                            param="aro_dri";
                            for (int i = 0; i<receiptOrdersFilters.size();i++){
                                if(!options_result.contains(receiptOrdersFilters.get(i).getDriver())){
                                    options_result.add(receiptOrdersFilters.get(i).getDriver());
                                }
                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;
                        case 5:
                            options_result.clear();
                            param="aro_cis_pla";
                            for (int i = 0; i<receiptOrdersFilters.size();i++){
                                if(!options_result.contains(receiptOrdersFilters.get(i).getCisternPlate())){
                                    options_result.add(receiptOrdersFilters.get(i).getCisternPlate());
                                }

                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;
                        case 6:
                            options_result.clear();
                            param="as_reoperaciname";
                            for (int i = 0; i<receiptOrdersFilters.size();i++){
                                if(!options_result.contains(receiptOrdersFilters.get(i).getReoperaciName()) && receiptOrdersFilters.get(i).getReoperaciName()!=null){
                                    options_result.add(receiptOrdersFilters.get(i).getReoperaciName());
                                }
                            }
                            lnt_detail_filter.setVisibility(View.VISIBLE);
                            break;
                        default:
                            options_result.clear();
                            break;
                    }
                    ArrayAdapter<String> adapterFilter_result=new ArrayAdapter<>(context,android.R.layout.simple_spinner_dropdown_item,options_result);
                    spinner_option_select.setAdapter(adapterFilter_result);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) { }
            });

            spinner_option_select.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    getReceiptOrdersFilters=SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.getAllReceptionOrderByParam(param,options_result.get(position));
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
                        getList(getReceiptOrdersFilters);
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
                dialog.dismiss();
            });
            crd_cancel.setOnClickListener(v12 -> dialog.dismiss());

        });

        return root;
    }

    public void getList(ArrayList<ReceptionOrderModel> list){
        if(list.size()>0){
            empty.setVisibility(View.GONE);
            ReceptionAdapter adapter = new ReceptionAdapter(context, list);
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }else {
            empty.setVisibility(View.VISIBLE);
        }

    }

    public void resetSearch() {
        receiptOrders = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getAllReceptionOrder();
        getList(receiptOrders);
    }

    @Override
    public void onResume() {
        super.onResume();
        receiptOrders = SqliteClass.getInstance(context).databasehelp.receptionOrderSql.getAllReceptionOrder();
        ReceptionAdapter adapter = new ReceptionAdapter(context, receiptOrders);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

}