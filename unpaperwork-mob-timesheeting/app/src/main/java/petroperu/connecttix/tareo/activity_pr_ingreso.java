package petroperu.connecttix.tareo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import global.data_global;
import global.dialog_timehour;

public class activity_pr_ingreso extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pr_ingreso);

        //========================================================================== [DECLARACION DE VARIABLES]
        data_global datos = (data_global) getApplication();//                 <=== Clase de datos globales
        dialog_timehour tiempo = new dialog_timehour();//                             <=== Clase que crea cuadros de dialogo de fecha
        EditText fechaT = (EditText) findViewById(R.id.fecha_tareo);//          <=== fecha de TAREO
        EditText fechaP = (EditText) findViewById(R.id.fecha_programacion);//   <=== fecha de programación

        //========================================================================== [MENSAJE DE ENTORNO]
        LinearLayout mensaje = (LinearLayout) findViewById(R.id.msg_entorno);// <=== Layaut del mensaje
        TextView entorno = (TextView) findViewById(R.id.txt_entorno);//         <=== Texto del mensaje
        //TextView cadena = (TextView) findViewById(R.id.txt_cadena);//           <=== Texto del mensaje

        if(datos.getENTORNO() == "[PRODUCCIÓN]")
        {
            mensaje.setVisibility(View.GONE);// En caso de que el entorno sea produccíon oculta el layout
        }
        else
        {
            entorno.setText(datos.getENTORNO().toString());// Si no, muestra el tipo de entorno
            //cadena.setText(datos.getCADENA().toString());
        }

        //========================================================================== ACCION DEL BOTON PARA AGREGAR
        Button btn_ingreso = (Button) findViewById(R.id.boton_subir) ;
        btn_ingreso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Datos registrados", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
            }
        });

        //========================================================================== [AL HACER CLICK EN LAS FECHAS]
        fechaT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { tiempo.fecha(view.getContext(),fechaT); }
        });

        fechaP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { tiempo.fecha(view.getContext(),fechaP); }
        });
    }


}
