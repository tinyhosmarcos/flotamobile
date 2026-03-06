package petroperu.connecttix.tareo;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import api.InterfaceAPI;
import api.Model_PartiesSchedule;
import api.retrofit_con;
import global.data_global;
import global.dialog_timehour;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class activity_hr_relevo extends AppCompatActivity {
    Retrofit retrofit;//        <=== LIBRERIA PARA LA API
    InterfaceAPI api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hr_relevo);

        card_hr_elementos element = (card_hr_elementos) getIntent().getSerializableExtra("ListElement");

        //========================================================================== [DECLARACION DE VARIABLES]
        data_global datos = (data_global) getApplication();//                   <=== Clase de datos globales
        dialog_timehour tiempo = new dialog_timehour();//                                       <=== Clase que crea cuadros de dialogo de fecha
        EditText fecha = (EditText) findViewById(R.id.txt_fecha);//             <=== fecha

        //========================================================================== [MENSAJE DE ENTORNO]
        LinearLayout mensaje = (LinearLayout) findViewById(R.id.msg_entorno);// <=== Layaut del mensaje
        TextView entorno = (TextView) findViewById(R.id.txt_entorno);//         <=== Entorno
        TextView nombre = (TextView) findViewById(R.id.txt_nombre);//           <=== Nombre del relevado
        TextView nombre2 = (TextView) findViewById(R.id.txt_nombre2);//         <=== Nombre del relevo

        nombre.setText(element.getParty_name());
        nombre.setInputType(InputType.TYPE_NULL);
        nombre2.setInputType(InputType.TYPE_NULL);
        fecha.setInputType(InputType.TYPE_NULL);

        if(datos.getENTORNO() == "[PRODUCCIÓN]")
        {
            mensaje.setVisibility(View.GONE);//<==================================== En caso de que el entorno sea produccíon oculta el layout
        }
        else { entorno.setText(datos.getENTORNO().toString()); }
        //========================================================================== [AL HACER CLICK EN LA FECHA]
        fecha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { tiempo.fecha(view.getContext(), fecha); }
        });
        //========================================================================== [AL HACER CLICK EN LA FECHA]
        nombre2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                retrofit_con asd = new retrofit_con();
                retrofit = asd.getRetrofitInstance();
                api = retrofit.create(InterfaceAPI.class);

                Call<List<Model_PartiesSchedule>> party = api.getParties("token " + datos.getTOKEN());
                party.enqueue(new Callback<List<Model_PartiesSchedule>>() {
                    @Override
                    public void onResponse(Call<List<Model_PartiesSchedule>> call, Response<List<Model_PartiesSchedule>> response) {
                        List<Model_PartiesSchedule> p = response.body();

                        ArrayList<Integer> id = new ArrayList<>();
                        ArrayList<String> name = new ArrayList<>();

                        for(Model_PartiesSchedule elemento : p){
                            id.add(elemento.getId());
                            name.add(elemento.getName().toString());
                        }

                        CharSequence[] nombre_array = name.toArray(new CharSequence[name.size()]);

                        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                        builder.setIcon(R.drawable.ic_logo_short);
                        builder.setTitle("Lista de personas");

                        builder.setItems(nombre_array, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                if (nombre2.getText().length()>0){nombre2.setText("");}
                                nombre2.append(nombre_array[which]);
                            }
                        });

                        builder.show();
                    }

                    @Override
                    public void onFailure(Call<List<Model_PartiesSchedule>> call, Throwable t) {
                        nombre2.setText(t.getMessage());
                    }
                });

            }
        });


    }
}
