package com.example.shipmnet.views.fragments;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.example.shipmnet.R;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.utils.Util;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.Calendar;

public class ControlFragment extends Fragment {
    EditText et_cistenr_dev,et_control_multi,et_conto_fisico,et_nro_transac;
    RadioGroup rdgrp_cistern_wit,rdgp_test_water;
    RadioButton rdbtn_cistern_wait_ok,rdbtn_cistern_wait_no,rdbtn_test_water_ok,rdbtn_test_water_no;
    LinearLayout layout_wait_cistern, layout_control_remanent;
    TextInputLayout text_form_transaction;
    String operationName;

    public ControlFragment(){}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView =inflater.inflate(R.layout.fragment_control, container, false);

        SharedPreferences sharedPref = getActivity().getSharedPreferences("values", Context.MODE_PRIVATE);
        operationName = sharedPref.getString("operation","");
        ReceptionOrderModel receptionOrder= SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia",""));
        ShipmentModel shipmentModel = SqliteClass.getInstance(getActivity()).databasehelp.shipmentSql.getShipment(sharedPref.getString("numeroGuia",""));

        double sumaTotalVolParRem=0.0;

        ArrayList<CompartmentModel> arrayListmodel = SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.getAllCompartmentsByOrderNumber(sharedPref.getString("numeroGuia","000001"));

        for (int i=0;i<arrayListmodel.size();i++) {
            if(arrayListmodel.get(i).getPartialVolumenRemaining() != null && !arrayListmodel.get(i).getPartialVolumenRemaining().equals("") ){
                double volParRem= Double.parseDouble(arrayListmodel.get(i).getPartialVolumenRemaining());
                sumaTotalVolParRem = sumaTotalVolParRem+volParRem;
            }
        }
        layout_wait_cistern = rootView.findViewById(R.id.layout_wait_cistern);
        layout_control_remanent = rootView.findViewById(R.id.layout_control_remanent);
        text_form_transaction = rootView.findViewById(R.id.text_form_transaction);
        if(Util.isNotOperationSMCV(operationName)){
            layout_control_remanent.setVisibility(View.GONE);
            layout_wait_cistern.setVisibility(View.GONE);
            text_form_transaction.setVisibility(View.GONE);
        }

        rdgrp_cistern_wit =  rootView.findViewById(R.id.radio_group_cistern_wait);
        rdbtn_cistern_wait_ok =  rootView.findViewById(R.id.rdbtn_ok);
        rdbtn_cistern_wait_no =  rootView.findViewById(R.id.rdbtn_no);
        String rdGroup= receptionOrder.getCistern_waiting_shift();
        if (rdGroup != null) {
            if (rdGroup.equals("si")) {
                rdbtn_cistern_wait_ok.setChecked(true);
            } else if (rdGroup.equals("no")) {
                rdbtn_cistern_wait_no.setChecked(true);
            }
        }
        rdgrp_cistern_wit.setOnCheckedChangeListener((group, checkedId) -> {
            if(checkedId==R.id.rdbtn_ok) {
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDCISWAISHI, "si",receptionOrder.getOrderNumber());
            }else if(checkedId==R.id.rdbtn_no){
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDCISWAISHI, "no",receptionOrder.getOrderNumber());
            }
        });

        et_cistenr_dev =  rootView.findViewById(R.id.et_cistern_dev);et_cistenr_dev.setText(shipmentModel.getCharge_date());
        SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDPROCIS, shipmentModel.getCharge_date(),receptionOrder.getOrderNumber());

        et_cistenr_dev.setOnClickListener(v -> {
            final Calendar calendario = Calendar.getInstance();
            int yy = calendario.get(Calendar.YEAR);
            int mm = calendario.get(Calendar.MONTH);
            int dd = calendario.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog datePicker = new DatePickerDialog(getActivity(), (view, year, monthOfYear, dayOfMonth) -> {
                String fecha = year +"-"+ (monthOfYear + 1) +"-"+ dayOfMonth;
                et_cistenr_dev.setText(fecha);
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDPROCIS, fecha,receptionOrder.getOrderNumber());
            }, yy, mm, dd);
            datePicker.show();
        });

        rdgp_test_water =  rootView.findViewById(R.id.radio_group_test_water);
        rdbtn_test_water_ok =  rootView.findViewById(R.id.rdbtn_test_ok);
        rdbtn_test_water_no =  rootView.findViewById(R.id.rdbtn_test_no);

        String rdGroupWater= receptionOrder.getWater_test();
        if (rdGroupWater!=null){
            if(rdGroupWater.equals("positivo")){ rdbtn_test_water_ok.setChecked(true); }
            else if(rdGroupWater.equals("negativo")){ rdbtn_test_water_no.setChecked(true); }
        } else if (rdGroupWater==null||rdGroupWater.equals("")){
            rdbtn_test_water_no.setChecked(true);
            SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDWATTES, "negativo",receptionOrder.getOrderNumber());
        }

        rdgp_test_water.setOnCheckedChangeListener((group, checkedId) -> {
            if(checkedId==R.id.rdbtn_test_ok) {
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDWATTES, "positivo",receptionOrder.getOrderNumber());
            }else if(checkedId==R.id.rdbtn_test_no){
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDWATTES, "negativo",receptionOrder.getOrderNumber());
            }
        });


        et_control_multi =  rootView.findViewById(R.id.et_multi);
        et_control_multi.setText(receptionOrder.getMultiload());
        et_control_multi.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDMUL, s.toString(),receptionOrder.getOrderNumber());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
        et_conto_fisico =  rootView.findViewById(R.id.et_fisico);
        et_conto_fisico.setText(String.valueOf(sumaTotalVolParRem));
        SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDPHY, String.valueOf(sumaTotalVolParRem),receptionOrder.getOrderNumber());

        et_nro_transac =  rootView.findViewById(R.id.et_nro_transaccion);et_nro_transac.setText(receptionOrder.getTransaction_number());
        et_nro_transac.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.updateValueReceiptOrder(SqliteClass.KEY_RECORDTRANUM, s.toString(),receptionOrder.getOrderNumber());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
        return rootView;
    }
}
