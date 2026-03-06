package petroperu.connecttix.tareo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import global.data_global;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //========================================================================== [DECLARACION DE VARIABLES]
        data_global datos = (data_global) getApplication();//                   <=== Clase de datos globales
        CardView crd_hrh = (CardView) findViewById(R.id.card_hombre);//         <=== Boton de horas hombre
        CardView crd_pro = (CardView) findViewById(R.id.card_programacion);//   <=== Boton de programacion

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
            entorno.setText(datos.getENTORNO());// Si no, muestra el tipo de entorno
            //cadena.setText(datos.getTIPO() + " " + datos.getTOKEN() + " " + datos.getCADENA());
        }

        //========================================================================== [ACCION DEL BOTON HR HOMBRE]
        crd_hrh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, activity_hr.class);
                startActivity(i);
            }
        });

        //========================================================================== [ACCION DEL BOTON PROGRAMACION]
        crd_pro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, activity_pr.class);
                startActivity(i);
            }
        });

    }
}