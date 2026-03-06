package com.example.shipmnet.views.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shipmnet.R;
import com.example.shipmnet.views.adapters.SlopeAdapter;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.network.ConnectionDetector;
import com.example.shipmnet.utils.Protocol;
import java.util.ArrayList;

public class SlopeFragment extends Fragment {
    ArrayList<ShipmentModel> shipments;
    Context context;
    RecyclerView recyclerView;
    SearchView editsearch;
    TextView empty;
    Protocol protocol;
    ConnectionDetector connectionDetector;
    ArrayList<ShipmentModel> shipmentsFilters;
    boolean isPetro;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_slope, container, false);
        context = getActivity();
        protocol= new Protocol();
        connectionDetector = new ConnectionDetector(context);
        SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences",Context.MODE_PRIVATE);
        isPetro = sharedPrefLogin.getString("companyName","PETROLEOS DEL PERU PETROPERU SA").equals("PETROLEOS DEL PERU PETROPERU SA");
        if(isPetro){
            shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentSlope();
            shipmentsFilters = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentSlope();
        } else {
            shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentByState("draft");
            shipmentsFilters = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentByState("draft");
        }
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
        return root;
    }

    public void getList(ArrayList<ShipmentModel> list){
        empty.setVisibility(View.VISIBLE);
        if(list.size()>0){
            empty.setVisibility(View.GONE);
            SlopeAdapter adapter = new SlopeAdapter(context, list);
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
    }

    public void resetSearch() {
        if(isPetro) {
            shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentSlope();
        } else {
            shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentByState("draft");
        }
        getList(shipments);
    }

    @Override
    public void onResume() {
        super.onResume();
        if(isPetro) {
            shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentSlope();
        } else {
            shipments = SqliteClass.getInstance(context).databasehelp.shipmentSql.getAllShipmentByState("draft");
        }
        SlopeAdapter adapter = new SlopeAdapter(context, shipments);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}