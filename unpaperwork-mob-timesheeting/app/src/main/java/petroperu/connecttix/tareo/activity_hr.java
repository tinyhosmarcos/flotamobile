package petroperu.connecttix.tareo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

import api.InterfaceAPI;
import api.Model_Schedule;
import api.retrofit_con;
import global.data_global;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class activity_hr extends AppCompatActivity {
    Retrofit retrofit;//                                                       <=== LIBRERIA PARA LA API
    InterfaceAPI api;//                                                        <=== Interfaz de la API
    List<card_hr_elementos> elements;//                                        <=== Variable para crear la lista
    data_global datos = (data_global) getApplication();//                      <=== Clase de datos globales
    Context context = this;//                                                  <=== Contexto de la aplicacion
    boolean show = false;//                                                    <=== Variable que controla si se muestran u ocultan los botones
    FloatingActionButton btn_pet;//                                            <=== Boton flotante PETROPERU
    FloatingActionButton btn_new;//                                            <=== Boton flotante Nuevo registro
    FloatingActionButton btn_mas;//                                            <=== Boton flotante Carga Masiva
    FloatingActionButton btn_rep;//                                            <=== Boton flotante Reporte

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hr);

        //========================================================================== [DECLARACION DE VARIABLES]

         btn_pet = findViewById(R.id.btn_petro);//          <--- Boton flotante PETROPERU
         btn_new = findViewById(R.id.btn_new);//            <--- Boton flotante Nuevo registro
         btn_mas = findViewById(R.id.btn_mass);//           <--- Boton flotante Carga Masiva
         btn_rep = findViewById(R.id.btn_rep);//            <--- Boton flotante Reporte
        Button btn_rec = (Button) findViewById(R.id.btn_recarga);//             <=== Boton para recargar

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
            entorno.setText(datos.getENTORNO().toString() + " " + datos.getTIPO());// Si no, muestra el tipo de entorno
            //cadena.setText(datos.getCADENA().toString());
        }

        //========================================================================== [ACCION DEL BOTON FLOTANTE]
        btn_rec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CREAR_LISTA();
                Snackbar.make(v, "Informacion Refrescada", Snackbar.LENGTH_LONG).setAction("Action", null).show();
            }
        });

        //========================================================================== [ACCION DEL BOTON FLOTANTE PETROPERU]
        btn_pet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(show == false)
                {
                    MOSTRAR_BOTONES();
                }
                else
                {
                    OCULTAR_BOTONES();
                }
            }
        });

        //========================================================================== [ACCION DEL BOTON FLOTANTE AGREGAR]
        btn_new.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OCULTAR_BOTONES();
                Intent i = new Intent(activity_hr.this, activity_hr_ingreso.class);
                startActivity(i);
            }
        });

        btn_rep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                OCULTAR_BOTONES();
                CharSequence text = "Reporte en Construcción";
                int duration = Toast.LENGTH_SHORT;
                Toast toast = Toast.makeText(context, text, duration);
                toast.show();

                //Snackbar.make(v, "En desarrollo", Snackbar.LENGTH_LONG).setAction("Action", null).show();
            }
        });

        btn_mas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OCULTAR_BOTONES();
                CharSequence text = "Carga en Construcción";
                int duration = Toast.LENGTH_SHORT;
                Toast toast = Toast.makeText(context, text, duration);
                toast.show();
                //Snackbar.make(v, "En desarrollo", Snackbar.LENGTH_LONG).setAction("Action", null).show();
            }
        });

        //========================================================================== [CLASE PARA CREAR LA LISTA DE TARJETAS]
        OCULTAR_BOTONES();
        CREAR_LISTA();
    }
    /*************************************** FUNCIONALIDAD DE BOTONES FLOTANTES ****************************************/
    public void MOSTRAR_BOTONES(){
        show = true;
        btn_new.show();
        btn_mas.show();
        btn_rep.show();
    }

    public void OCULTAR_BOTONES(){
        show = false;
        btn_new.hide();
        btn_mas.hide();
        btn_rep.hide();
    }
    /************************************ FUNCIONALIDAD DE LA LISTA (RECYCLERVIEW) *************************************/
    public void CREAR_LISTA(){
        elements = new ArrayList<>();//                                         <=== Lista de datos para asignar a la tarjeta

        retrofit_con asd = new retrofit_con();
        retrofit = asd.getRetrofitInstance();
        api = retrofit.create(InterfaceAPI.class);

        Call<List<Model_Schedule>> regime = api.getSchedule("token " + datos.getTOKEN());
        regime.enqueue(new Callback<List<Model_Schedule>>() {
            @Override
            public void onResponse(Call<List<Model_Schedule>> call, Response<List<Model_Schedule>> response) {
                List<Model_Schedule> lista = response.body();

                ArrayList<Integer> id = new ArrayList<>();
                ArrayList<String> nombre = new ArrayList<>();

                for(int i = 0; i < 20; i++){
                    elements.add(new card_hr_elementos(
                            i + " ",
                            "nombre" + i,
                            "compañia" + i,
                            "regimen" + i,
                            "posicion" + i,
                            "2020-" + i + "0-" + i,
                            "2020-" + i + "0-" + i,
                            "regimen " + i
                    ));

                    /* ========= cuando esxista conexión con la API=========
                    for(Model_Schedule elemento : lista){
                    elements.add(new card_hr_elementos(
                            elemento.getId().toString(),
                            elemento.getModel_Party().getName().toString(),
                            elemento.getModel_Company().getParty().toString(),
                            elemento.getRegime().toString(),
                            elemento.getPosition().toString(),
                            elemento.getStartDate().toString(),
                            elemento.getEndDate().toString(),
                            elemento.getRegimeCounter().toString()
                    ));
                    */
                }
            }

            @Override
            public void onFailure(Call<List<Model_Schedule>> call, Throwable t) {
                //Snackbar.make( this, t.getMessage(), Snackbar.LENGTH_LONG).setAction("Action", null).show();
            }
        });

        //========================================================================== [DECLARACION DE VARIABLES]

        card_hr_adaptador cardhradaptador = new card_hr_adaptador(elements, this, new card_hr_adaptador.OnItemClickListener() {
            @Override
            public void onItemClick(card_hr_elementos item) { datos(item); }//
            public void onRelevoClick(card_hr_elementos item) { Relevo(item); }//
            public void onAccionCLick(card_hr_elementos item) { Accion(item); }
            public void onRetirarClick(card_hr_elementos item) { Retirar(item); }
        });

        RecyclerView recyclerView = findViewById(R.id.rv_lista);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager((new LinearLayoutManager(this)));
        recyclerView.setAdapter(cardhradaptador);
    }

    public void datos(card_hr_elementos item)
    {
        Intent intent = new Intent(this, activity_hr_time.class);
        intent.putExtra("ListElement", item);
        startActivity(intent);
    }

    public void Relevo (card_hr_elementos item)
    {
        Intent intent = new Intent(this, activity_hr_relevo.class);
        intent.putExtra("ListElement", item);
        startActivity(intent);
    }

    public void Accion(card_hr_elementos item)
    {
        Intent intent = new Intent(this, activity_hr_incidencias.class);
        intent.putExtra("ListElement", item);
        startActivity(intent);
    }

    public void Retirar(card_hr_elementos item)
    {
        Intent intent = new Intent(this, activity_hr_retirar.class);
        intent.putExtra("ListElement", item);
        startActivity(intent);
    }
}