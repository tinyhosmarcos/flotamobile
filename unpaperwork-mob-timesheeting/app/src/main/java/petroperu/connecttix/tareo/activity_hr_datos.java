package petroperu.connecttix.tareo;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import global.data_global;
import global.dialog_timehour;

public class activity_hr_datos extends AppCompatActivity {

    TextView numero, nombre, empresa, puesto, regimen, horas;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hr_datos);

        card_hr_elementos element = (card_hr_elementos) getIntent().getSerializableExtra("ListElement");

        //========================================================================== [DECLARACION DE VARIABLES]
        data_global datos = (data_global) getApplication();//                   <=== Clase de datos globales
        dialog_timehour tiempo = new dialog_timehour();//                                       <=== Clase que crea cuadros de dialogo de fecha
        EditText fecha = (EditText) findViewById(R.id.txt_fecha);//             <=== fecha

        //========================================================================== [MENSAJE DE ENTORNO]
        LinearLayout mensaje = (LinearLayout) findViewById(R.id.msg_entorno);// <=== Layaut del mensaje
        TextView entorno = (TextView) findViewById(R.id.txt_entorno);//         <=== Texto del mensaje
        //TextView cadena = (TextView) findViewById(R.id.txt_cadena);//         <=== Texto del mensaje

        if(datos.getENTORNO() == "[PRODUCCIÓN]")
        {
            mensaje.setVisibility(View.GONE);// En caso de que el entorno sea produccíon oculta el layout
        }
        else
        {
            entorno.setText(datos.getENTORNO());// Si no, muestra el tipo de entorno
            //cadena.setText(datos.getCADENA().toString());
        }

        //========================================================================== [AL HACER CLICK EN LA FECHA]
        fecha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { tiempo.fecha(view.getContext(),fecha); }
        });

    }

}
