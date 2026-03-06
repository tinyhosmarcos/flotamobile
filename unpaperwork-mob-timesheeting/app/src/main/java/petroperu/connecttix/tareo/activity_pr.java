package petroperu.connecttix.tareo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

import global.data_global;
import global.dialog_timehour;

public class activity_pr extends AppCompatActivity {
    List<card_pr_elementos> elements;//  <========================================= Variable para crear la lista
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Context context = this;
        setContentView(R.layout.activity_pr);
        //========================================================================== [DECLARACION DE VARIABLES]
        data_global datos = (data_global) getApplication();//                   <=== Clase de datos globales
        dialog_timehour tiempo = new dialog_timehour();//                                       <=== Clase que crea cuadros de dialogo de fecha
        EditText fecha = (EditText) findViewById(R.id.txt_fecha);//             <=== Filtro de fecha
        EditText operacion = (EditText) findViewById(R.id.txt_operaciones);//   <=== Filtro de operaciones
        Button btn_rei = (Button) findViewById(R.id.boton_reiniciar);//         <=== Boton para reiniciar las tablas
        FloatingActionButton btn_ing = findViewById(R.id.boton_ingresar);//     <=== Boton flotante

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
           // cadena.setText(datos.getCADENA().toString());
        }
        //========================================================================== [AL HACER CLICK EN LA FECHA]
        fecha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { tiempo.fecha(view.getContext(),fecha); }
        });

        //========================================================================== [ACCION DEL BOTON REINICIAR]
        btn_rei.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fecha.setText("");
                operacion.setText("");
                Lista_Elementos();
                Snackbar.make(view, "Lista de programaciones reiniciada", Snackbar.LENGTH_LONG).setAction("Action", null).show();
            }
        });

        //========================================================================== [ACCION DEL BOTON FLOTANTE]
        btn_ing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(activity_pr.this, activity_pr_ingreso.class);
                startActivity(i);
            }
        });
        //========================================================================== [LLAMAR AL LLENADO DE TARGETAS]
        Lista_Elementos();
    }

    //============================================================================== FUNCIONALIDAD DE LA LISTA (RECYCLERVIEW)
    public void Lista_Elementos(){
        elements = new ArrayList<>();

        String n = "";
        for (int i = 1; i <= 10; i++)
        {
            n = String.valueOf(i);
            elements.add(new card_pr_elementos("Nombre " + n, "Connecttix " + n, "Mobile " + n, n + "x" + n));
        }

        card_pr_adaptador card_pr_adaptador = new card_pr_adaptador(elements, this);

        RecyclerView recyclerView = findViewById(R.id.rv_lista);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager((new LinearLayoutManager(this)));
        recyclerView.setAdapter(card_pr_adaptador);
    }

}
