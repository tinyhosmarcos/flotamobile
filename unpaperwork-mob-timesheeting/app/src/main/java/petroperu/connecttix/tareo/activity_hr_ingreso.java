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

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

import api.InterfaceAPI;
import api.Model_Company;
import api.Model_OperationSchudule;
import api.Model_PartiesSchedule;
import api.Model_Regime;
import api.retrofit_con;
import global.data_global;
import global.dialog_timehour;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class activity_hr_ingreso extends AppCompatActivity {
    Retrofit retrofit;//        <=== LIBRERIA PARA LA API
    InterfaceAPI api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hr_ingreso);
        card_hr_elementos element = (card_hr_elementos) getIntent().getSerializableExtra("ListElement");

        //========================================================================== [DECLARACION DE VARIABLES]
        data_global datos = (data_global) getApplication();//                   <=== Clase de datos globales
        dialog_timehour tiempo = new dialog_timehour();//                                       <=== Clase que crea cuadros de dialogo de fecha
        EditText fecha = (EditText) findViewById(R.id.txt_fecha);//             <=== Fecha
        EditText regimen = (EditText) findViewById(R.id.txt_regimen);//         <=== Regimen
        EditText nombre = (EditText) findViewById(R.id.txt_nombre);//           <=== Nombre para
        EditText compañia = (EditText) findViewById(R.id.txt_compañia);//       <=== Compañia
        EditText empresa = (EditText) findViewById(R.id.txt_empresa);//         <=== Empresa
        Button btn_ingreso = (Button) findViewById(R.id.btn_agregar) ;//        <=== Boton para ingresar datos

        compañia.setInputType(InputType.TYPE_NULL);
        empresa.setInputType(InputType.TYPE_NULL);
        regimen.setInputType(InputType.TYPE_NULL);
        nombre.setInputType(InputType.TYPE_NULL);

        //========================================================================== [MENSAJE DE ENTORNO]
        LinearLayout mensaje = (LinearLayout) findViewById(R.id.msg_entorno);// <=== Layaut del mensaje
        TextView entorno = (TextView) findViewById(R.id.txt_entorno);//         <=== Texto del mensaje
        //TextView cadena = (TextView) findViewById(R.id.txt_cadena);//         <=== Texto del mensaje

        if(datos.getENTORNO() == "[PRODUCCIÓN]")
        {
            mensaje.setVisibility(View.GONE);//<==================================== En caso de que el entorno sea produccíon oculta el layout
        }
        else { entorno.setText(datos.getENTORNO().toString()); }
        //========================================================================== [AL HACER CLICK EN LA FECHA]
        fecha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { tiempo.fecha(view.getContext(),fecha); }
        });

        //========================================================================== ACCION DEL BOTON PARA AGREGAR
        btn_ingreso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Datos registrados", Snackbar.LENGTH_LONG).setAction("Action", null).show();
            }

        });

        //========================================================================== ACCION DEL TEXTO PARA VER REGIMENES
        regimen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                retrofit_con asd = new retrofit_con();
                retrofit = asd.getRetrofitInstance();
                api = retrofit.create(InterfaceAPI.class);

                Call<List<Model_Regime>> regime = api.getRegimes("token " + datos.getTOKEN());
                regime.enqueue(new Callback<List<Model_Regime>>() {
                    @Override
                    public void onResponse(Call<List<Model_Regime>> call, Response<List<Model_Regime>> response) {
                        List<Model_Regime> lista = response.body();

                        ArrayList<Integer> id = new ArrayList<>();
                        ArrayList<String> nombre = new ArrayList<>();

                        for(Model_Regime elemento : lista){
                            id.add(elemento.getId());
                            nombre.add(elemento.getName().toString());
                        }

                        CharSequence[] nombre_array = nombre.toArray(new CharSequence[nombre.size()]);

                        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                        builder.setIcon(R.drawable.ic_logo_short);
                        builder.setTitle("Lista de regimenes");

                        builder.setItems(nombre_array, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                if (regimen.getText().length()>0){regimen.setText("");}
                                regimen.append(nombre_array[which]);
                            }
                        });

                        builder.show();
                    }

                    @Override
                    public void onFailure(Call<List<Model_Regime>> call, Throwable t) {
                        regimen.setText(t.getMessage());
                    }
                });


            }
        });
        //========================================================================== ACCION DEL TEXTO PARA VER NOMBRES
        nombre.setOnClickListener(new View.OnClickListener() {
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
                                if (nombre.getText().length()>0){nombre.setText("");}
                                nombre.append(nombre_array[which]);
                            }
                        });

                        builder.show();
                    }

                    @Override
                    public void onFailure(Call<List<Model_PartiesSchedule>> call, Throwable t) {
                        nombre.setText(t.getMessage());
                    }
                });
            }
        });
        //========================================================================== ACCION DEL TEXTO PARA VER COMPAÑIAS
        empresa.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                retrofit_con asd = new retrofit_con();
                retrofit = asd.getRetrofitInstance();
                api = retrofit.create(InterfaceAPI.class);

                Call<List<Model_Company>> party = api.getCompany("token " + datos.getTOKEN());
                party.enqueue(new Callback<List<Model_Company>>() {
                    @Override
                    public void onResponse(Call<List<Model_Company>> call, Response<List<Model_Company>> response) {
                        List<Model_Company> p = response.body();

                        ArrayList<Integer> id = new ArrayList<>();
                        ArrayList<String> name = new ArrayList<>();

                        for(Model_Company elemento : p){
                            id.add(elemento.getPk());
                            name.add(elemento.getParty().toString());
                        }

                        CharSequence[] nombre_array = name.toArray(new CharSequence[name.size()]);

                        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                        builder.setIcon(R.drawable.ic_logo_short);
                        builder.setTitle("Empresas");

                        builder.setItems(nombre_array, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                if (empresa.getText().length()>0){empresa.setText("");}
                                empresa.append(nombre_array[which]);
                            }
                        });

                        builder.show();
                    }

                    @Override
                    public void onFailure(Call<List<Model_Company>> call, Throwable t) {
                        compañia.setText(t.getMessage());
                    }
                });
            }
        });

        //========================================================================== ACCION DEL TEXTO PARA VER COMPAÑIAS
        compañia.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                retrofit_con asd = new retrofit_con();
                retrofit = asd.getRetrofitInstance();
                api = retrofit.create(InterfaceAPI.class);

                Call<List<Model_OperationSchudule>> party = api.getOperations("token " + datos.getTOKEN());
                party.enqueue(new Callback<List<Model_OperationSchudule>>() {
                    @Override
                    public void onResponse(Call<List<Model_OperationSchudule>> call, Response<List<Model_OperationSchudule>> response) {
                        List<Model_OperationSchudule> p = response.body();

                        ArrayList<Integer> id = new ArrayList<>();
                        ArrayList<String> name = new ArrayList<>();

                        for(Model_OperationSchudule elemento : p){
                            id.add(elemento.getPk());
                            name.add(elemento.getName().toString());
                        }

                        CharSequence[] nombre_array = name.toArray(new CharSequence[name.size()]);

                        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                        builder.setIcon(R.drawable.ic_logo_short);
                        builder.setTitle("Operaciones");

                        builder.setItems(nombre_array, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                if (compañia.getText().length()>0){compañia.setText("");}
                                compañia.append(nombre_array[which]);
                            }
                        });

                        builder.show();
                    }

                    @Override
                    public void onFailure(Call<List<Model_OperationSchudule>> call, Throwable t) {
                        empresa.setText(t.getMessage());
                    }
                });
            }
        });





    }
}
