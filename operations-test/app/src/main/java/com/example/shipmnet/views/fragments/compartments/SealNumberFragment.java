package com.example.shipmnet.views.fragments.compartments;

import android.annotation.SuppressLint;
import android.app.TimePickerDialog;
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
import com.example.shipmnet.utils.Util;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Calendar;

public class SealNumberFragment extends Fragment {
    final Calendar c = Calendar.getInstance();

    //Variables para obtener la hora hora
    final int hora = c.get(Calendar.HOUR_OF_DAY);
    final int minuto = c.get(Calendar.MINUTE);
    EditText initialVerificationHour, valvBox, valvCharge, valvCharge2, manhole, manhole2;
    TextInputLayout form_et_manhole_2, form_et_manhole, imput_et_valv_box;

    public SealNumberFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_seal_number, container, false);
        SharedPreferences sharedPref1 = getActivity().getSharedPreferences("values", Context.MODE_PRIVATE);
        CompartmentModel model=SqliteClass.getInstance(getContext()).databasehelp.compartmentSql.getCompartmentByPk(sharedPref1.getString("pkCompartimento","1"));

        initialVerificationHour = rootView.findViewById(R.id.et_init_verification_hour);
        valvBox = rootView.findViewById(R.id.et_valv_box);
        valvCharge = rootView.findViewById(R.id.et_valv_charge);
        valvCharge2 = rootView.findViewById(R.id.et_valv_charge_2);
        manhole = rootView.findViewById(R.id.et_manhole);
        manhole2 = rootView.findViewById(R.id.et_manhole_2);

        valvBox.setText(model.getValvBox());
        valvBox.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMVALBOX,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        valvCharge.setText(model.getValvCharge());
        valvCharge.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMVALCHA,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        valvCharge2.setText(model.getValvCharge_2());
        valvCharge2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMVALCHA2,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        manhole.setText(model.getManhole());
        manhole.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMMANHOLE,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        manhole2.setText(model.getManhole_2());
        manhole2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMMANHOLE2,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });

        initialVerificationHour.setText(model.getInitialHourVerification());
        initialVerificationHour.setOnClickListener(v -> {
            obtenerHora();
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMINIHOUVER, Util.getHora(),sharedPref1.getString("pkCompartimento","0.0"));
        });

        return rootView;
    }

    private void obtenerHora(){
        @SuppressLint("SetTextI18n") TimePickerDialog recogerHora = new TimePickerDialog(getActivity(), (view, hourOfDay, minute) -> {
            //Formateo el hora obtenido: antepone el 0 si son menores de 10
            String horaFormateada =  (hourOfDay < 10)? "0" + hourOfDay : String.valueOf(hourOfDay);
            //Formateo el minuto obtenido: antepone el 0 si son menores de 10
            String minutoFormateado = (minute < 10)? "0" + minute :String.valueOf(minute);
            //Obtengo el valor a.m. o p.m., dependiendo de la selección del usuario
            String AM_PM;
            if(hourOfDay < 12) {
                AM_PM = "a.m.";
            } else {
                AM_PM = "p.m.";
            }
            //Muestro la hora con el formato deseado
            initialVerificationHour.setText(horaFormateada + ":" + minutoFormateado + " " + AM_PM);

        }, hora, minuto, false);
        recogerHora.show();
    }
}
