package com.example.shipmnet.views.fragments;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.shipmnet.R;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.LocationTapsModel;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;

import java.util.ArrayList;
import java.util.Calendar;

public class DataGeneralFragment extends Fragment {

    EditText shipmentNumber, etPlannedDate;
    EditText transportCompany, driver, scop ,tractPlate, cisternPlate, receptionPoint;
    TextView radioGroup;
    RadioButton rdDiesel, rdFuel;
    ArrayList<String> options_result ;
    Spinner spinner_points_receipt;
    CardView crd_ok,crd_cancel;
    String resultado="", operation;
    public DataGeneralFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_part_one, container, false);

        SharedPreferences sharedPref = getActivity().getSharedPreferences("values", Context.MODE_PRIVATE);
        operation = sharedPref.getString("operation","");
        ReceptionOrderModel receptionOrder = SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia",""));
        ShipmentModel shipmentModel = SqliteClass.getInstance(getActivity()).databasehelp.shipmentSql.getShipment(sharedPref.getString("numeroGuia",""));
        options_result = new ArrayList<>();
        ArrayList<LocationTapsModel> locationTapsModels = SqliteClass.getInstance(getActivity()).databasehelp.locationSql.getAllLocations();

        for(int i=0;i<locationTapsModels.size();i++){
            if (locationTapsModels.get(i).getOperationName().contains(operation)){
                options_result.add(locationTapsModels.get(i).getName());
            }
        }

        shipmentNumber = rootView.findViewById(R.id.et_shipment_number);
        shipmentNumber.setText(receptionOrder.getShipmentNumber());
        shipmentNumber.setEnabled(false);

        etPlannedDate = rootView.findViewById(R.id.etPlannedDate);
        etPlannedDate.setText(receptionOrder.getReceptionDate());
        if (receptionOrder.getReceptionDate()==null||receptionOrder.getReceptionDate().equals("")){
            SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDRECDAT,shipmentModel.getCharge_date(),receptionOrder.getOrderNumber());
            etPlannedDate.setText(shipmentModel.getCharge_date());
        }
        etPlannedDate.setOnClickListener(v -> {
            final Calendar calendario = Calendar.getInstance();
            int yy = calendario.get(Calendar.YEAR);
            int mm = calendario.get(Calendar.MONTH);
            int dd = calendario.get(Calendar.DAY_OF_MONTH);
            @SuppressLint("SetTextI18n") DatePickerDialog datePicker = new DatePickerDialog(getActivity(), (view, year, monthOfYear, dayOfMonth) -> {
                monthOfYear++;
                etPlannedDate.setText(year+"-"+monthOfYear+"-"+dayOfMonth); //"aro_rec_dat"
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDRECDAT,year+"-"+monthOfYear+"-"+dayOfMonth,receptionOrder.getOrderNumber());
            }, yy, mm, dd);

            datePicker.show();
        });

        /* Esocger punto de recepción **/
        receptionPoint =  rootView.findViewById(R.id.et_reception_point);
        receptionPoint.setText(receptionOrder.getLocation_tap());
        if (receptionOrder.getLocation_tap()==null||receptionOrder.getLocation_tap().equals("")){
            if (options_result.size()==1){
                String resultado_aux = options_result.get(0);
                receptionPoint.setText(resultado_aux);
                LocationTapsModel locationTapsModel = SqliteClass.getInstance(getActivity()).databasehelp.locationSql.getLocation(resultado_aux);
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDLOC,locationTapsModel.getName(),receptionOrder.getOrderNumber());
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDLOCID,String.valueOf(locationTapsModel.getId()),receptionOrder.getOrderNumber());
            }
        }
        receptionPoint.setOnClickListener(v -> {
            Dialog dialog = new Dialog(getActivity());
            dialog.setContentView(R.layout.dialog_select_point_recept);
            spinner_points_receipt =  dialog.findViewById(R.id.spnr_point_receipt);
            crd_ok =  dialog.findViewById(R.id.ideaCard_ok);
            crd_cancel =  dialog.findViewById(R.id.ideaCard_cancel);
            ArrayAdapter<String> adapterFilter=new ArrayAdapter<>(getActivity(),android.R.layout.simple_spinner_dropdown_item,options_result);
            spinner_points_receipt.setAdapter(adapterFilter);
            spinner_points_receipt.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    resultado = options_result.get(position);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            dialog.show();
            crd_ok.setOnClickListener(v1 -> {
                receptionPoint.setText(resultado);
                LocationTapsModel locationTapsModel = SqliteClass.getInstance(getActivity()).databasehelp.locationSql.getLocation(resultado);
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDLOC,locationTapsModel.getName(),receptionOrder.getOrderNumber());
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDLOCID,String.valueOf(locationTapsModel.getId()),receptionOrder.getOrderNumber());

                dialog.dismiss();
            });
            crd_cancel.setOnClickListener(v12 -> dialog.dismiss());
        });
        radioGroup =  rootView.findViewById(R.id.radio_group);
        radioGroup.setText(receptionOrder.getProducto());
        transportCompany =  rootView.findViewById(R.id.et_transport_company);
        transportCompany.setText(receptionOrder.getTransportCompany());
        driver =  rootView.findViewById(R.id.et_driver);
        driver.setText(receptionOrder.getDriver());
        scop =  rootView.findViewById(R.id.et_scop);
        scop.setText(receptionOrder.getScop());
        tractPlate =  rootView.findViewById(R.id.et_tract_plate);
        tractPlate.setText(receptionOrder.getTractPlate());
        cisternPlate =  rootView.findViewById(R.id.et_cistern_plate);
        cisternPlate.setText(receptionOrder.getCisternPlate());
        return rootView;
    }


}
