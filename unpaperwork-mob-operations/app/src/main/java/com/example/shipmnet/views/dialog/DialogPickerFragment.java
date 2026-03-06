package com.example.shipmnet.views.dialog;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.DatePicker;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.example.shipmnet.R;
import java.util.*;

public class DialogPickerFragment extends DialogFragment implements DatePickerDialog.OnDateSetListener {

    int year, month, day;
    public DialogPickerFragment(){  }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Calendar c =Calendar.getInstance();
        year = c.get(Calendar.YEAR);
        month = c.get(Calendar.MONTH);
        day = c.get(Calendar.DAY_OF_MONTH);
        return new DatePickerDialog(getActivity(), this, year, month, day);
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        String dayStr = twoDigits(dayOfMonth);
        String monthStr = twoDigits((month + 1));
        String selectedDate = dayStr + "/" + monthStr + "/" + year;
        EditText etPlannedDate = Objects.requireNonNull(getActivity()).findViewById(R.id.etPlannedDate);
        etPlannedDate.setText(selectedDate);
    }

    private String twoDigits(int a){
        if (a <= 9) return "0"+a;
        else return String.valueOf(a);
    }
}
