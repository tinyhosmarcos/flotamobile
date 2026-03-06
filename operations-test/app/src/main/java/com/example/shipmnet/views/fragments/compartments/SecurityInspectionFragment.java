package com.example.shipmnet.views.fragments.compartments;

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
import com.example.shipmnet.R;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;

public class SecurityInspectionFragment extends Fragment {

    EditText manholeState, manholeNoSpot, plattformNoSpot, valvStateCharge, valvStateRecupValue;
    String isOk = "OK";

    public SecurityInspectionFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView =  inflater.inflate(R.layout.fragment_security_inspection, container, false);

        SharedPreferences sharedPref1 = getActivity().getSharedPreferences("values", Context.MODE_PRIVATE);

        CompartmentModel compartmentModel = SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.getCompartmentByPk(sharedPref1.getString("pkCompartimento",""));
        manholeState = rootView.findViewById(R.id.et_manhole_tape_state);
        manholeNoSpot = rootView.findViewById(R.id.et_no_manhole_spot);
        plattformNoSpot = rootView.findViewById(R.id.et_plattform_no_spot);
        valvStateCharge = rootView.findViewById(R.id.et_valv_charge_state);
        valvStateRecupValue = rootView.findViewById(R.id.et_valv_recup_state_value);

        if (compartmentModel.getManholeCoverState()==null||compartmentModel.getManholeCoverState().equals("")) {
            manholeState.setText(isOk);
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMMANCOVSTA,isOk,sharedPref1.getString("pkCompartimento","0.0"));
        } else {
            manholeState.setText(compartmentModel.getManholeCoverState());
        }

        manholeState.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMMANCOVSTA,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        if (compartmentModel.getNoSpotManhole()==null||compartmentModel.getNoSpotManhole().equals("")) {
            manholeNoSpot.setText(isOk);
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMNOSPOMAN,isOk,sharedPref1.getString("pkCompartimento","0.0"));
        } else {
            manholeNoSpot.setText(compartmentModel.getNoSpotManhole());
        }

        manholeNoSpot.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMNOSPOMAN,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        if (compartmentModel.getNoSpotPlatform()==null||compartmentModel.getNoSpotPlatform().equals("")) {
            plattformNoSpot.setText(isOk);
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMNOSPOPLAT,isOk,sharedPref1.getString("pkCompartimento","0.0"));
        } else {
            plattformNoSpot.setText(compartmentModel.getNoSpotPlatform());
        }

        plattformNoSpot.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMNOSPOPLAT,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        if (compartmentModel.getValvChargeState()==null||compartmentModel.getValvChargeState().equals("")) {
            valvStateCharge.setText(isOk);
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMVALCHASTA,isOk,sharedPref1.getString("pkCompartimento","0.0"));
        } else {
            valvStateCharge.setText(compartmentModel.getValvChargeState());
        }

        valvStateCharge.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMVALCHASTA,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        if (compartmentModel.getRecupValueVapeState()==null||compartmentModel.getRecupValueVapeState().equals("")) {
            valvStateRecupValue.setText(isOk);
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMRECVALVAPSTA,isOk,sharedPref1.getString("pkCompartimento","0.0"));
        } else {
            valvStateRecupValue.setText(compartmentModel.getRecupValueVapeState());
        }

        valvStateRecupValue.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMRECVALVAPSTA,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });
        return rootView;
    }
}
