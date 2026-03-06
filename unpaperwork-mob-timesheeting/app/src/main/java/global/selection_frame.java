package global;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;

import androidx.annotation.Nullable;

import java.util.Calendar;

public class selection_frame {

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


}
