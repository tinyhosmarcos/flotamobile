package com.example.shipmnet.views.fragments.compartments;

import static com.example.shipmnet.utils.Util.isNotOperationSMCV;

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
import android.widget.Toast;

import com.example.shipmnet.R;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.utils.Util;
import com.google.android.material.textfield.TextInputLayout;

import java.text.DecimalFormat;
import java.util.Calendar;

public class ContometerFragment extends Fragment {
    EditText receptionPoint, contometerIdent, initLecture, finalLecture,
             partialVolume, initialLectureRemainning, finalLectureRemainning,
             partialVolumeRemainning, totalVolume, finalReceptionHour, initialVerificationHour;
    TextInputLayout form_input_initial_hour;
    public double lecturaInicial=0.0;
    public double lecturaFinal=0.0;
    public double volumenParcia=0.0;

    public double lecturaFinalRemanente=0.0;
    public double lecturaInicialRemanente=0.0;
    public double volumenParcialRemanente=0.0;

    public double volumenTotal=0.0;
    String operationName;

    public ContometerFragment() {}


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView =  inflater.inflate(R.layout.fragment_contometer, container, false);
        SharedPreferences sharedPref1 = getActivity().getSharedPreferences("values", Context.MODE_PRIVATE);
        operationName = sharedPref1.getString("operation","");
        SharedPreferences sharedPrefOrder = getActivity().getSharedPreferences(sharedPref1.getString("numeroGuia","1"), Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPrefOrder.edit();
        ReceptionOrderModel receptionOrderModel = SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref1.getString("numeroGuia","1"));
        ShipmentModel shipmentModel =  SqliteClass.getInstance(getActivity()).databasehelp.shipmentSql.getShipment(sharedPref1.getString("numeroGuia","1"));
        CompartmentModel model = SqliteClass.getInstance(getContext()).databasehelp.compartmentSql.getCompartmentByPk(sharedPref1.getString("pkCompartimento","1"));
        totalVolume = rootView.findViewById(R.id.et_vol_tot);
        receptionPoint = rootView.findViewById(R.id.et_reception_point_frag);
        partialVolume = rootView.findViewById(R.id.et_par_vol);
        initLecture = rootView.findViewById(R.id.et_init_lec);
        finalLecture = rootView.findViewById(R.id.et_fin_lec);
        partialVolumeRemainning = rootView.findViewById(R.id.et_vol_par_rem);
        initialLectureRemainning = rootView.findViewById(R.id.et_init_lec_rem);
        finalLectureRemainning = rootView.findViewById(R.id.et_fin_lec_rem);
        initialVerificationHour = rootView.findViewById(R.id.et_init_verification_hour);
        form_input_initial_hour = rootView.findViewById(R.id.form_input_initial_hour);
        if (isNotOperationSMCV(operationName)) {
            form_input_initial_hour.setVisibility(View.VISIBLE);
        }
        initialVerificationHour.setText(model.getInitialHourVerification());
        initialVerificationHour.setOnClickListener(v -> {
            obtenerHoraStart();
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMINIHOUVER, Util.getHora(),sharedPref1.getString("pkCompartimento","0.0"));
        });
        DecimalFormat df = new DecimalFormat("0.00");
        try {
            lecturaFinal = Math.min(Double.parseDouble(model.getCapacidad()), Double.parseDouble(shipmentModel.getCapacidadActualizada()));
            finalLecture.setText(String.valueOf(lecturaFinal));
        } catch (Exception e) {
            Toast.makeText(this.getActivity(),"La guia no contiene los datos necesarios",Toast.LENGTH_SHORT).show();
            this.getActivity().finish();
        }
        if(model.getInitialLecture().equals("")){
            lecturaInicial = 0.0;
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMINILEC, "0.0",sharedPref1.getString("pkCompartimento","0.0"));
        } else {
            lecturaInicial =  Double.parseDouble(model.getInitialLecture());
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMINILEC, model.getInitialLecture(),sharedPref1.getString("pkCompartimento","0.0"));
        }
        initLecture.setText(String.valueOf(lecturaInicial));
        volumenParcia = lecturaFinal - lecturaInicial;
        partialVolume.setText(String.valueOf(volumenParcia));
        if(model.getInitialLectureRemaining().equals("")){
            lecturaInicialRemanente = 0.0;
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMINILECREM, "0.0",sharedPref1.getString("pkCompartimento","0.0"));
        } else {
            lecturaInicialRemanente = Double.parseDouble(model.getInitialLectureRemaining());
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMINILECREM, model.getInitialLectureRemaining(),sharedPref1.getString("pkCompartimento","0.0"));
        }
        initialLectureRemainning.setText(String.valueOf(lecturaInicialRemanente));
        if(model.getFinalLectureRemaining().equals("")){
            lecturaFinalRemanente = 0.0;
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMFINLECREM, "0.0",sharedPref1.getString("pkCompartimento","0.0"));
        } else {
            lecturaFinalRemanente = Double.parseDouble(model.getFinalLectureRemaining());
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMFINLECREM, model.getFinalLectureRemaining(),sharedPref1.getString("pkCompartimento","0.0"));
        }
        finalLectureRemainning.setText(String.valueOf(lecturaFinalRemanente));
        volumenParcialRemanente = lecturaFinalRemanente - lecturaInicialRemanente;
        partialVolumeRemainning.setText(String.valueOf(volumenParcialRemanente));
        volumenTotal = volumenParcialRemanente + volumenParcia;
        totalVolume.setText(String.valueOf(volumenTotal));
        SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMTOTVOL,String.valueOf(volumenTotal),sharedPref1.getString("pkCompartimento","0.0"));
        receptionPoint.setText(receptionOrderModel.getLocation_tap());
        SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMRECPOI,receptionOrderModel.getId_location_tap(),sharedPref1.getString("pkCompartimento","0.0"));
        contometerIdent = rootView.findViewById(R.id.et_cont_ident);
        contometerIdent.setText(model.getContometerIdent());
        contometerIdent.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMCONTIDE,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });
        SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMPARVOL,String.valueOf(lecturaFinal-lecturaInicial),sharedPref1.getString("pkCompartimento","0.0"));
        initLecture.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(s.length()>0){
                    lecturaInicial=Double.parseDouble(s.toString());
                } else {
                    lecturaInicial=0.0;
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (model.getFinalLecture().equals("")){
                    return;
                }
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMINILEC, s.toString(),sharedPref1.getString("pkCompartimento","0.0"));

                volumenParcia=lecturaFinal-lecturaInicial;
                partialVolume.setText(df.format(volumenParcia));//tractPlate
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMPARVOL,df.format(volumenParcia),sharedPref1.getString("pkCompartimento","0.0"));

                volumenTotal=volumenParcia+volumenParcialRemanente;
                totalVolume.setText(df.format(volumenTotal));

                editor.putString("GalonajeRestante","");
                editor.apply();

                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMTOTVOL,df.format(volumenTotal),sharedPref1.getString("pkCompartimento","0.0"));

                double inicial= Double.parseDouble(model.getFinalLecture());
                double restante = inicial-volumenTotal;
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMRES,String.valueOf(restante),sharedPref1.getString("pkCompartimento","0.0"));

                //KEY_COMRES
                //editor.putString("restante",String.valueOf(restante));
                //editor.apply();

            }
        });
        finalLecture.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(s.length()>0){
                    lecturaFinal=Double.parseDouble(s.toString());
                } else {
                    lecturaFinal=0.0;
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                volumenParcia=lecturaFinal-lecturaInicial;
                partialVolume.setText(df.format(volumenParcia));

                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMFINLEC,df.format(volumenParcia),s.toString());

                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMPARVOL,df.format(volumenParcia),sharedPref1.getString("pkCompartimento","0.0"));

                volumenTotal=volumenParcia+volumenParcialRemanente;
                totalVolume.setText(df.format(volumenTotal));
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMTOTVOL,df.format(volumenTotal),sharedPref1.getString("pkCompartimento","0.0"));

                double inicial= lecturaFinal;
                double restante = inicial-volumenTotal;
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMRES,String.valueOf(restante),sharedPref1.getString("pkCompartimento","0.0"));

                //editor.putString("restante",String.valueOf(restante));
                //editor.apply();

            }
        });
        partialVolumeRemainning.setText(String.valueOf(volumenParcialRemanente));
        SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMPARVOLREM,String.valueOf(volumenParcialRemanente),sharedPref1.getString("pkCompartimento","0.0"));
        initialLectureRemainning.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(s.length()>0){
                    lecturaInicialRemanente=Double.parseDouble(s.toString());
                } else {
                    lecturaInicialRemanente=0.0;
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMINILECREM,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
                lecturaFinalRemanente = Double.parseDouble(finalLecture.getText().toString());
                volumenParcialRemanente = lecturaFinalRemanente-lecturaInicialRemanente;
                partialVolumeRemainning.setText(df.format(volumenParcialRemanente));
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMPARVOLREM,df.format(volumenParcialRemanente),sharedPref1.getString("pkCompartimento","0.0"));
                volumenTotal = volumenParcia + volumenParcialRemanente;
                totalVolume.setText(df.format(volumenTotal));
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMTOTVOL,df.format(volumenTotal),sharedPref1.getString("pkCompartimento","0.0"));
                double inicial = lecturaFinal;
                double restante = inicial - volumenTotal;
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMRES,String.valueOf(restante),sharedPref1.getString("pkCompartimento","0.0"));

            }
        });
        finalLectureRemainning.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(s.length()>0){
                    lecturaFinalRemanente=Double.parseDouble(s.toString());
                } else {
                    lecturaFinalRemanente=0.0;
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMFINLECREM,s.toString(),sharedPref1.getString("pkCompartimento","0.0"));
                volumenParcialRemanente=lecturaFinalRemanente-lecturaInicialRemanente;
                partialVolumeRemainning.setText(df.format(volumenParcialRemanente));
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMPARVOLREM,df.format(volumenParcialRemanente),sharedPref1.getString("pkCompartimento","0.0"));
                volumenTotal=volumenParcia+volumenParcialRemanente;
                totalVolume.setText(df.format(volumenTotal));
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMTOTVOL,df.format(volumenTotal),sharedPref1.getString("pkCompartimento","0.0"));
                double inicial= lecturaFinal;
                double restante = inicial-volumenTotal;
                SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMRES,String.valueOf(restante),sharedPref1.getString("pkCompartimento","0.0"));
            }
        });
        finalReceptionHour = rootView.findViewById(R.id.et_fin_recep_hour);
        finalReceptionHour.setText(model.getFinalReceptionHour());
        finalReceptionHour.setOnClickListener(v -> {
            obtenerHora();
            SqliteClass.getInstance(getActivity()).databasehelp.compartmentSql.updateValueCompartiment(SqliteClass.KEY_COMFINRECHOU, Util.getHora(),sharedPref1.getString("pkCompartimento","0.0"));
        });

        return rootView;
    }
    private void obtenerHoraStart(){
        final Calendar c = Calendar.getInstance();
        final int hora = c.get(Calendar.HOUR_OF_DAY);
        final int minuto = c.get(Calendar.MINUTE);
        @SuppressLint("SetTextI18n") TimePickerDialog recogerHora = new TimePickerDialog(getActivity(), (view, hourOfDay, minute) -> {
            String horaFormateada =  (hourOfDay < 10)? "0" + hourOfDay : String.valueOf(hourOfDay);
            String minutoFormateado = (minute < 10)? "0" + minute :String.valueOf(minute);
            String AM_PM;
            if(hourOfDay < 12) {
                AM_PM = "a.m.";
            } else {
                AM_PM = "p.m.";
            }
            initialVerificationHour.setText(horaFormateada + ":" + minutoFormateado + " " + AM_PM);
        }, hora, minuto, false);
        recogerHora.show();
    }

    private void obtenerHora(){
        final Calendar c = Calendar.getInstance();
        final int hora = c.get(Calendar.HOUR_OF_DAY);
        final int minuto = c.get(Calendar.MINUTE);
        @SuppressLint("SetTextI18n") TimePickerDialog recogerHora = new TimePickerDialog(getActivity(), (view, hourOfDay, minute) -> {
            String horaFormateada =  (hourOfDay < 10)? "0" + hourOfDay : String.valueOf(hourOfDay);
            String minutoFormateado = (minute < 10)? "0" + minute :String.valueOf(minute);
            String AM_PM;
            if(hourOfDay < 12) {
                AM_PM = "a.m.";
            } else {
                AM_PM = "p.m.";
            }
            finalReceptionHour.setText(horaFormateada + ":" + minutoFormateado + " " + AM_PM);
        }, hora, minuto, false);
        recogerHora.show();
    }

}
