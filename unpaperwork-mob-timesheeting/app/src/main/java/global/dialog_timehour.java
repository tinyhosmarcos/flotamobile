package global;

import android.app.AlertDialog;
import android.app.Application;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;

import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import api.Model_PartiesSchedule;

import static androidx.core.app.ActivityCompat.startActivityForResult;

public class dialog_timehour {

    public  void hora(Context context,EditText texto)
    {
        int hora, minuto;
        final Calendar c = Calendar.getInstance();
        hora = c.get(Calendar.HOUR_OF_DAY);
        minuto = c.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(context, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hora, int minuto) {
                texto.setText(formatear(hora) + ":" + formatear(minuto));
            }
        }, hora, minuto, false);
        timePickerDialog.show();
    }

    public void fecha(Context context, EditText texto)
    {
        int año, mes, dia;
        final Calendar c = Calendar.getInstance();
        año = c.get(Calendar.YEAR);
        mes = c.get(Calendar.MONTH);
        dia = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(context, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int año, int mes, int dia) {
                texto.setText(año  + "-" + formatear(mes + 1) + "-" + formatear(dia));
            }
        }, año, mes, dia);
        datePickerDialog.show();
    }


    private String formatear(int n) {
        return (n<=9) ? ("0"+n) : String.valueOf(n);
    }


    //=======================================================================================================================






}
