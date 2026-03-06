package petroperu.connecttix.tareo;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;

import api.InterfaceAPI;
import api.retrofit_con;
import api.Model_CurrentUser;
import global.data_global;

import global.dialog_loading;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;

public class activity_login extends AppCompatActivity {
    data_global datos = (data_global) getApplication();//        <=== CLASE DE DATOS GLOBALES

    Context context = this;//   <=== CONTEXTO
    ProgressDialog dialog;//    <=== CUADRO DE DIALOGO
    EditText txt_usu;//         <=== TEXTO DEL USUARIO
    EditText txt_con;//         <=== TEXTO DE LA CONTRASEÑA
    Button btn_log;//           <=== BOTON PARA INGRESAR

    Retrofit retrofit;//        <=== LIBRERIA PARA LA API
    InterfaceAPI api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setTheme(R.style.SplashTheme);//                                        <=== Hace que se ejecute la pantalla de bienvenida
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        txt_usu = (EditText) findViewById(R.id.username);//                     <=== TEXTO DEL USUARIO
        txt_con = (EditText) findViewById(R.id.password);//                     <=== TEXTO DE LA CONTRASEÑA
        btn_log = (Button) findViewById(R.id.button);//                         <=== BOTON PARA INGRESAR

        txt_usu.setText("admin");
        txt_con.setText("P4ssw0rd!");

        /*SharedPreferences sharedPref = getSharedPreferences("login_preferences",Context.MODE_PRIVATE);
        String logueado=sharedPref.getString("logueado","inactive");

        if(logueado.equals("active")){
            Intent intent = new Intent(activity_login.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        }*/

        //========================================================================== [ACCION DEL BOTON PARA INGRESAR]
        btn_log.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //================================================================== Verifica su usuario y contraseña estan vacios
                if (txt_usu.getText().toString().length()==0 && txt_con.getText().toString().length()==0) {
                    Snackbar.make(v, "Escriba un usuario y su contraseña", Snackbar.LENGTH_LONG)
                            .setAction("Action", null).show();
                    //============================================================== Verifica si usuario esta vacio
                }else if(txt_usu.getText().toString().length()==0){
                    Snackbar.make(v, "Escriba un usuario", Snackbar.LENGTH_LONG)
                            .setAction("Action", null).show();
                    //============================================================== Verifica si contraseña esta vacio
                }else if (txt_con.getText().toString().length()==0){
                    Snackbar.make(v, "Escriba la contraseña", Snackbar.LENGTH_LONG)
                            .setAction("Action", null).show();
                    //============================================================== Abre el main y asigna los valores globales
                } else {
                    String entorno = txt_usu.getText().toString().substring(0,4);
                    switch (entorno)
                    {
                        case "dev_":
                            datos.setUSUARIO(txt_usu.getText().toString().substring(4));
                            txt_usu.setText(datos.getUSUARIO());
                            datos.setCADENA(entorno);
                            datos.setENTORNO("[DEVELOPMENT]");
                            break;
                        case "stg_":
                            datos.setUSUARIO(txt_usu.getText().toString().substring(4));
                            txt_usu.setText(datos.getUSUARIO());
                            datos.setCADENA(entorno);
                            datos.setENTORNO("[STAYING]");
                            break;
                        default:
                            datos.setUSUARIO(txt_usu.getText().toString());
                            datos.setCADENA(entorno);
                            datos.setENTORNO("[PRODUCCIÓN]");
                            break;
                    }

                    retrofit_con asd = new retrofit_con();
                    retrofit = asd.getRetrofitInstance();
                    api = retrofit.create(InterfaceAPI.class);

                    //Toast toast = Toast.makeText(context, asd.getBASE_URL(), Toast.LENGTH_LONG);
                    //toast.show();

                    new loginTask().execute(true);

                }
            }
        });
    }


    class loginTask extends AsyncTask<Boolean, Void, String> {
        String username, password;
        dialog_loading cargando = new dialog_loading(activity_login.this);

        @Override
        protected void onPreExecute() {
            username = txt_usu.getText().toString();
            password = txt_con.getText().toString();
            //dialog = ProgressDialog.show(activity_login.this, "", "Cargando...", true);

            cargando.iniciar();

            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(String s) {
            cargando.terminar();
            //dialog.dismiss();
            if(s.equals("ok")){
                SharedPreferences sharedPref = getSharedPreferences("login_preferences", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPref.edit();
                editor.putString("logueado","active");
                editor.apply();

                if(datos.getTIPO()!="Admin"){}

                Intent intent = new Intent(activity_login.this, activity_hr.class);
                //Intent intent = new Intent(activity_login.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);


                finish();
            } else if(s.equals("nouser")){
                Toast.makeText(context,"Este Usuario no tiene permiso para acceder",Toast.LENGTH_LONG).show();

            }else {
                Toast.makeText(context,"Problemas para acceder al servidor",Toast.LENGTH_LONG).show();
            }

            super.onPostExecute(s);
        }

        @Override
        protected String doInBackground(Boolean... booleans) {
            String result = "";
            String token="";
            String type="";
            Call<Model_CurrentUser> login = api.loginWithCredentials(new Model_CurrentUser(username,password));
            SharedPreferences sharedPref = getSharedPreferences("login_preferences",Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPref.edit();
            try {
                Response<Model_CurrentUser> response = login.execute();
                Model_CurrentUser apiResponse = response.body();
                if(apiResponse==null){
                    return "";
                } else {
                    token="token " + apiResponse.getToken();//<==================== OBTIENE EL TOKEN
                    datos.setTOKEN(apiResponse.getToken());
                    editor.putString("token",token);
                    editor.apply();
                }

                Call<Model_CurrentUser> getTypeUser = api.getType(token);
                Response<Model_CurrentUser> responseType = getTypeUser.execute();
                Model_CurrentUser apiResponseType = responseType.body();
                if(apiResponseType !=null){
                    if(apiResponseType.getType() ==null){
                        return "nouser";
                    } else {
                        type = apiResponseType.getType();
                        datos.setTIPO(type);
                        editor.putString("type_user",type);
                        editor.apply();
                    }
                } else {
                    return "nouser";
                }

                return "ok";

            } catch (IOException e) {
                e.printStackTrace();
            }

            return result;
        }
    }



}
