package com.example.shipmnet.views.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.views.activities.LoginActivity;
import com.example.shipmnet.views.activities.ReceptionOrderFormActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class CommonDialog {

    public static void showLogoutDialog(Activity activity,Context context){
        new MaterialAlertDialogBuilder(activity)
                .setTitle("Salir")
                .setMessage("¿Está seguro de salir de la aplicación? Todos los datos no enviados serán eliminados.")
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Salir", (dialog, which) -> {
                    SqliteClass.getInstance(context).databasehelp.shipmentSql.deleteShipmentTable();
                    SqliteClass.getInstance(context).databasehelp.receptionOrderSql.deleteReceptionOrderTable();
                    SqliteClass.getInstance(context).databasehelp.imageSql.deleteImageTable();
                    SqliteClass.getInstance(context).databasehelp.locationSql.deleteLocationTable();
                    SqliteClass.getInstance(context).databasehelp.compartmentSql.deleteCompartmentTable();
                    SharedPreferences sharedPref = context.getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPref.edit();
                    editor.putString("logueado", "inactive");
                    editor.apply();
                    activity.finish();
                    Intent i = new Intent(activity, LoginActivity.class);
                    activity.startActivity(i);
                })
                .show();
    }
    public static void showCompartmentBackDialog(Activity activity){
        new MaterialAlertDialogBuilder(activity)
                .setTitle("Salir")
                .setMessage("¿Está seguro de salir de la edición de compartimentos? ")
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Salir", (dialog, which) -> {
                    Intent i = new Intent(activity, ReceptionOrderFormActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    activity.startActivity(i);
                    activity.finish();
                })
                .show();
    }

    public static void showFormGuideBackDialog(Activity activity){
        new MaterialAlertDialogBuilder(activity)
                .setTitle("Salir")
                .setMessage("¿Está seguro de salir del formulario de datos de carga? ")
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Salir", (dialog, which) -> {
                    activity.finish();
                })
                .show();
    }
}
