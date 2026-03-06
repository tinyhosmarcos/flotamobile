package petroperu.connecttix.tareo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import api.InterfaceAPI;
import global.data_global;
import global.dialog_timehour;
import retrofit2.Retrofit;

public class activity_hr_incidencias extends AppCompatActivity {
    Retrofit retrofit;//                                                       <=== LIBRERIA PARA LA API
    InterfaceAPI api;//                                                        <=== Interfaz de la API
    List<card_incidencia_elementos> elements;//                                <=== Variable para crear la lista
    data_global datos = (data_global) getApplication();//                      <=== Clase de datos globales
    Context context = this;
    TextView nombre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hr_incidencias);

        //========================================================================== [DECLARACION DE VARIABLES]
        dialog_timehour tiempo = new dialog_timehour();//                                       <=== Clase que crea cuadros de dialogo de fecha
        EditText finicio = (EditText) findViewById(R.id.txt_fecha_inicio);//    <=== Filtro de fecha inicial
        EditText ffinal = (EditText) findViewById(R.id.txt_fecha_fin);//        <=== Filtro de fecha final
        Button btn_bus = (Button) findViewById(R.id.btn_buscar);//              <=== Boton para reiniciar las tablas
        FloatingActionButton btn_ing = findViewById(R.id.boton_ingresar);//     <=== Boton flotante

        //========================================================================== [MENSAJE DE ENTORNO]
        LinearLayout mensaje = (LinearLayout) findViewById(R.id.msg_entorno);// <=== Layaut del mensaje
        TextView entorno = (TextView) findViewById(R.id.txt_entorno);//         <=== Texto del mensaje
        //TextView cadena = (TextView) findViewById(R.id.txt_cadena);//         <=== Texto del mensaje

        if(datos.getENTORNO() == "[PRODUCCIÓN]")
        {
            mensaje.setVisibility(View.GONE);//<==================================== En caso de que el entorno sea produccíon oculta el layout
        }
        else { entorno.setText(datos.getENTORNO().toString()); }
        /*===================================================================================================*/
        /*                          DATOS DE LA TARGETA QUE PASAN ENTRE FORMULARIOS                          */
        card_hr_elementos element = (card_hr_elementos) getIntent().getSerializableExtra("ListElement");
        /*===================================================================================================*/

        finicio.setInputType(InputType.TYPE_NULL);
        ffinal.setInputType(InputType.TYPE_NULL);
        //asd.setText(element.getId());


        //========================================================================== [AL HACER CLICK EN LA FECHA DE INICIO]
        finicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { tiempo.fecha(view.getContext(),finicio); }
        });


        //========================================================================== [AL HACER CLICK EN LA FECHA FINAL]
        ffinal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { tiempo.fecha(view.getContext(),ffinal); }
        });


        //========================================================================== [AL HACER CLICK EN LA FECHA]
        btn_ing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(view.getContext(), activity_hr_incidencia_new.class);
                intent.putExtra("ListElement", element);
                startActivity(intent);
            }
        });

        /*String id = element.getId();
        String idd = id + " ";
        Toast toast1 = Toast.makeText(getApplicationContext(), idd, Toast.LENGTH_SHORT);
        toast1.setGravity(CENTER,0,0);
        toast1.show();*/

        CREAR_LISTA();
    }

    /************************************ FUNCIONALIDAD DE LA LISTA (RECYCLERVIEW) *************************************/
    public void CREAR_LISTA(){
        elements = new ArrayList<>();//                                         <=== Lista de datos para asignar a la tarjeta

        //retrofit_con asd = new retrofit_con();
        //retrofit = asd.getRetrofitInstance();
        //api = retrofit.create(InterfaceAPI.class);

        elements.add(new card_incidencia_elementos("2020-02-15", "2020-03-16", "T", "comentario uno", "Documento 1"));
        elements.add(new card_incidencia_elementos("2020-02-15", "2020-03-16", "D", "comentario uno", "Documento 1"));
        elements.add(new card_incidencia_elementos("2020-02-15", "2020-03-16", "L", "comentario uno", "Documento 1"));
        elements.add(new card_incidencia_elementos("2020-02-15", "2020-03-16", "V", "comentario uno", "Documento 1"));
        elements.add(new card_incidencia_elementos("2020-02-15", "2020-03-16", "I", "comentario uno", "Documento 1"));
        elements.add(new card_incidencia_elementos("2020-02-15", "2020-03-16", "DM", "comentario uno", "Documento 1"));
        elements.add(new card_incidencia_elementos("2020-02-15", "2020-03-16", "R", "comentario uno", "Documento 1"));

        //========================================================================== [DECLARACION DE VARIABLES]

        card_incidencia_adaptador carincidenciaradaptador = new card_incidencia_adaptador(elements, this, new card_incidencia_adaptador.OnItemClickListener(){
            @Override
            public void onItemClick(card_incidencia_elementos item) { Documento(item);/* NO HACE NADA*/ }
            public void onDocumentoClick(card_incidencia_elementos item) { Documento(item); }
        });

        RecyclerView recyclerView = findViewById(R.id.rv_lista);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager((new LinearLayoutManager(this)));
        recyclerView.setAdapter(carincidenciaradaptador);
    }

    public void Documento(card_incidencia_elementos item)
    {
        //nombre.setText("Documento papai");
    }

}
