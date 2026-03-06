package petroperu.connecttix.tareo;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import api.InterfaceAPI;
import global.data_global;
import global.dialog_timehour;
import retrofit2.Retrofit;

public class activity_hr_time extends AppCompatActivity {
    Retrofit retrofit;//                                                       <=== LIBRERIA PARA LA API
    InterfaceAPI api;//                                                        <=== Interfaz de la API
    List<card_time_elementos> elements;//                                      <=== Variable para crear la lista
    data_global datos = (data_global) getApplication();//                      <=== Clase de datos globales
    Context context = this;
    TextView nombre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hr_time);

        //========================================================================== [DECLARACION DE VARIABLES]
        dialog_timehour tiempo = new dialog_timehour();//                                       <=== Clase que crea cuadros de dialogo de fecha
        EditText finicio = (EditText) findViewById(R.id.txt_fecha_inicio);//    <=== Filtro de fecha inicial
        EditText ffinal = (EditText) findViewById(R.id.txt_fecha_fin);//        <=== Filtro de fecha final
        Button btn_bus = (Button) findViewById(R.id.btn_buscar);//              <=== Boton para reiniciar las tablas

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


        Lista_Elementos();

    }

    public void Lista_Elementos(){
        elements = new ArrayList<>();

        String n = "";
        for (int i = 1; i <= 10; i++)
        {
            elements.add(new card_time_elementos("6666-66-66", "T"));
            elements.add(new card_time_elementos("6666-66-66", "D"));
            elements.add(new card_time_elementos("6666-66-66", "L"));
            elements.add(new card_time_elementos("6666-66-66", "V"));
            elements.add(new card_time_elementos("6666-66-66", "I"));
            elements.add(new card_time_elementos("6666-66-66", "DM"));
            elements.add(new card_time_elementos("6666-66-66", "R"));
        }

        card_time_adaptador card_pr_adaptador = new card_time_adaptador(elements, this);

        RecyclerView recyclerView = findViewById(R.id.rv_lista);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager((new LinearLayoutManager(this)));
        recyclerView.setAdapter(card_pr_adaptador);
    }

}
