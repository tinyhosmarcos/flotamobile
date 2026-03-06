package petroperu.connecttix.tareo;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import api.retrofit_con;
import global.data_global;
import global.dialog_timehour;
import api.InterfaceAPI;

import retrofit2.Retrofit;


public class activity_hr_incidencia_new extends AppCompatActivity
{
    Retrofit retrofit;//        <=== LIBRERIA PARA LA API
    InterfaceAPI api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hr_incidencia_new);

        card_hr_elementos element = (card_hr_elementos) getIntent().getSerializableExtra("ListElement");

        //========================================================================== [DECLARACION DE VARIABLES]
        data_global datos = (data_global) getApplication();//                   <=== Clase de datos globales
        dialog_timehour dialogos = new dialog_timehour();//                                     <=== Clase que crea cuadros de dialogo de fecha
        Button documento = (Button) findViewById(R.id.btn_documento);//         <=== Boton para subir el documentp
        Button guardar = (Button) findViewById(R.id.btn_guardar);//             <=== Boton para guardar
        TextView titulo = (TextView) findViewById(R.id.txt_titulo);//           <=== Titulo
        EditText licencia = (EditText) findViewById(R.id.txt_licencia);//       <=== comentario
        EditText fecha_inicio = (EditText) findViewById(R.id.txt_fecha_inicio);//<== fecha de inicio
        EditText fecha_final = (EditText) findViewById(R.id.txt_fecha_fin);//   <=== fecha de fin
        EditText comentario = (EditText) findViewById(R.id.txt_comentario);//   <=== licencia
        EditText nombre = (EditText) findViewById(R.id.txt_nombre);//           <=== Nombre


        nombre.setText(element.getParty_name());
        nombre.setInputType(InputType.TYPE_NULL);

        //========================================================================== [MENSAJE DE ENTORNO]
        LinearLayout mensaje = (LinearLayout) findViewById(R.id.msg_entorno);// <=== Layaut del mensaje
        TextView entorno = (TextView) findViewById(R.id.txt_entorno);//         <=== Texto del mensaje

        if(datos.getENTORNO() == "[PRODUCCIÓN]")
        {
            mensaje.setVisibility(View.GONE);// En caso de que el entorno sea produccíon oculta el layout
        }
        else
        {
            entorno.setText(datos.getENTORNO().toString());// Si no, muestra el tipo de entorno
        }

        //========================================================================== [AL HACER CLICK EN LAS FECHAS]
        fecha_inicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { dialogos.fecha(view.getContext(),fecha_inicio); }
        });

        fecha_final.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { dialogos.fecha(view.getContext(), fecha_final); }
        });

        //========================================================================== [ACCIÓN DEL BOTON PARA SELECCIONAR UN DOCUMENTO]
        documento.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){

            }
        });

        //========================================================================== [ACCIÓN DEL BOTON PARA SELECCIONAR UN DOCUMENTO]
        licencia.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){

                retrofit_con asd = new retrofit_con();
                retrofit = asd.getRetrofitInstance();
                api = retrofit.create(InterfaceAPI.class);

                CharSequence[] incidencias = {"Descanso", "Licencia", "Vacaciones", "Inducción-capacitación", "Descanso médico", "Retirado"};

                AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                builder.setIcon(R.drawable.ic_logo_short);
                builder.setTitle("Lista de incidencias");

                builder.setItems(incidencias, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (licencia.getText().length()>0){licencia.setText("");}
                        licencia.append(incidencias[which]);
                    }
                });

                builder.show();
            }
        });


    }


}