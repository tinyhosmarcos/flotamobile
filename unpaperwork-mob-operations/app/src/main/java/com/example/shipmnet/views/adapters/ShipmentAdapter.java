package com.example.shipmnet.views.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shipmnet.R;
import com.example.shipmnet.config.ConstValue;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.network.Common;
import com.example.shipmnet.network.ConnectionDetector;
import com.example.shipmnet.utils.Protocol;
import com.example.shipmnet.utils.Util;
import com.example.shipmnet.views.activities.MainActivity;
import com.example.shipmnet.views.activities.ReceptionOrderFormActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class ShipmentAdapter extends RecyclerView.Adapter<ShipmentAdapter.ViewHolder> {

    Context context;
    List<ShipmentModel> items;
    ConnectionDetector connectionDetector;
    public String razon="";
    Protocol protocol;

    public ShipmentAdapter(Context context, ArrayList<ShipmentModel> items){
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View contactView = inflater.inflate(R.layout.row_item_shipment, parent, false);
        ViewHolder viewHolder = new ViewHolder(contactView);
        protocol = new Protocol();
        return viewHolder;

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.bind(items.get(position));
        SharedPreferences sharedPref = context.getSharedPreferences("values",Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        connectionDetector = new ConnectionDetector(context);
        String idSql = String.valueOf(items.get(position).getId_Sql());
        String state = SqliteClass.getInstance(context).databasehelp.shipmentSql.getState(idSql);
        if(state.equals(ConstValue.SHIPMENT_READY)){
            holder.state.setImageResource(R.drawable.ic_guide);
        }
        else if(state.equals(ConstValue.SHIPMENT_ON_PROGRESS)){
            holder.state.setImageResource(R.drawable.ic_edit_guide);
        }
        else if(state.equals("2")){
            holder.state.setImageResource(R.drawable.ic_filewait);
        }
        else if(state.equals("posted")){
            holder.state.setImageResource(R.drawable.ic_guideposted);
        }

        /* Rechazar una guia
        holder.itemView.setOnLongClickListener(v -> {
            new MaterialAlertDialogBuilder(context)
                    .setTitle("Alerta")
                    .setIcon(ic_caution)
                    .setMessage("Esta apunto de rechazar una guia de remisión \n¿Desea continuar con este proceso?")
                    .setNegativeButton("Cancelar", null)
                    .setPositiveButton("Ok", (dialog, which) -> {
                        final AlertDialog alertDialog;
                        final AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                        View v1 = inflater.inflate(R.layout.alert_content_reject_guide, null);
                        EditText et_razon = v1.findViewById(R.id.et_razon_rechazo);
                        Button btnFire = v1.findViewById(R.id.btn_ok);
                        Button btnCancel = v1.findViewById(R.id.btn_cancel);
                        builder.setView(v1);
                        alertDialog = builder.create();
                        // Add action buttons
                        btnFire.setOnClickListener(v11 -> {
                            if(connectionDetector.isConnectingToInternet()){
                                if(et_razon.length()>3){
                                    razon=et_razon.getText().toString();
                                    Toast.makeText(context, "Guia Nro: " +items.get(position).getShipmentNumber() + " rechazada", Toast.LENGTH_SHORT).show();
                                    ShipmentModel shipmentModel=SqliteClass.getInstance(context).databasehelp.shipmentSql.getShipment(String.valueOf(items.get(position).getShipmentNumber()));
                                    JSONObject jsonObjectReject=Util.convertModel(shipmentModel,ConstValue.SHIPMENT_REJECT,razon);
                                    try {
                                        Common.putShipment(context, jsonObjectReject, ConstValue.SHIPMENT_ORDER_PUT + items.get(position).getId() + "/");
                                        SqliteClass.getInstance(context).databasehelp.shipmentSql.deleteShipment(items.get(position).getId_Sql());
                                        Intent intent = new Intent(context, MainActivity.class);
                                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                                        context.startActivity(intent);
                                        alertDialog.dismiss();
                                    } catch (Exception e){
                                        e.printStackTrace();
                                    }
                                }else {
                                    Toast.makeText(context, "Tiene que escribir una razon detallada ", Toast.LENGTH_SHORT).show();
                                }
                            }else {
                                Toast.makeText(context, "El equipo no tiene acceso a internet ", Toast.LENGTH_SHORT).show();
                            }
                        });
                        btnCancel.setOnClickListener(
                                v112 -> alertDialog.dismiss()
                        );
                        alertDialog.show();
                    }).show();
            return true;
        });*/

        /* Crear una nueva boleta o si ya esta creada */
        holder.itemView.setOnClickListener(v -> {
                if(holder.methodology.equals("comptometer") && Double.parseDouble(items.get(position).getQuantityGalons())<=0.0 ){
                    if(connectionDetector.isConnectingToInternet()){
                        ShipmentModel shipment=SqliteClass.getInstance(context).databasehelp.shipmentSql.getShipment(String.valueOf(items.get(position).getShipmentNumber()));
                        JSONObject jsonObject=Util.convertModel(shipment,ConstValue.SHIPMENT_COMPLETED,razon);
                        Common.putShipment(context,jsonObject,ConstValue.SHIPMENT_ORDER_PUT+shipment.getId()+"/");
                        SqliteClass.getInstance(context).databasehelp.shipmentSql.deleteShipment(items.get(position).getId_Sql());
                        Intent intent = new Intent(context, MainActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                        context.startActivity(intent);
                        Toast.makeText(context,"Esta guia ya ha sido descargada en su totalidad, sera eliminada del equipo,",Toast.LENGTH_LONG).show();
                    }
                } else {
                    /* Si la guia ya tenia una boleta en progreso */
                    if(state.equals(ConstValue.SHIPMENT_ON_PROGRESS)) {
                        ArrayList<CompartmentModel> arrayListCompartments=SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByOrderNumber(String.valueOf(items.get(position).getShipmentNumber()));
                        /* Agregamos a cada compartimento de la guia el numero de boleta creada **/
                        for(int i=0;i<arrayListCompartments.size();i++){
                            SqliteClass.getInstance(context).databasehelp.compartmentSql.updateOnlyOrderCompartiment(items.get(position).getShipmentNumber(),String.valueOf(arrayListCompartments.get(i).getPk()));
                        }
                        editor.putString("numeroGuia",String.valueOf(items.get(position).getShipmentNumber()));
                        editor.putString("numeroCompartimento",String.valueOf(items.get(position).getId())); //se usara en ContometerFragment
                        editor.putString("methodology",(holder.methodology!=null&&!holder.methodology.equals("")&&!holder.methodology.equals("null"))?holder.methodology:"comptometer");

                        editor.putString("operation",String.valueOf(items.get(position).getOperacionName()));
                        editor.apply();
                        Intent i = new Intent(context, ReceptionOrderFormActivity.class);
                        context.startActivity(i);
                    }
                    else if(state.equals("2")){
                        new MaterialAlertDialogBuilder(context)
                                .setTitle(context.getString(R.string.alert_dialog_title))
                                .setMessage("Esta guia ya se trabajo, es enviara automaticamente cuando el equipo este conectado a internet")
                                .setPositiveButton("Ok", null).show();
                    }
                    /* Si la guia no tenia boleta asocida **/
                    else if(state.equals(ConstValue.SHIPMENT_READY)){
                        /* Create new Ballot */
                        new MaterialAlertDialogBuilder(context)
                                .setTitle(context.getString(R.string.alert_dialog_title))
                                .setMessage(context.getString(R.string.alert_dialog_message_1))
                                .setNegativeButton(context.getString(R.string.alert_dialog_cancel), null)
                                .setPositiveButton("Ok", (dialog, which) -> {
                                    ArrayList<CompartmentModel> arrayListCompartments=SqliteClass.getInstance(context).databasehelp.compartmentSql.getAllCompartmentsByOrderNumber(String.valueOf(items.get(position).getShipmentNumber()));
                                    /* Agregamos a cada compartimento de la guia el numero de boleta creada **/
                                    for(int i=0;i<arrayListCompartments.size();i++){
                                        SqliteClass.getInstance(context).databasehelp.compartmentSql.updateOnlyOrderCompartiment(items.get(position).getShipmentNumber(),String.valueOf(arrayListCompartments.get(i).getPk()));
                                    }
                                    //Change state en sql
                                    SqliteClass.getInstance(context).databasehelp.shipmentSql.changeState(String.valueOf(items.get(position).getId_Sql()), ConstValue.SHIPMENT_ON_PROGRESS);
                                    editor.putString("numeroGuia",String.valueOf(items.get(position).getShipmentNumber())); //se usara en CompartimentFragment
                                    editor.putString("numeroCompartimento",String.valueOf(items.get(position).getId())); //se usara en ContometerFragment
                                    editor.putString("methodology",(holder.methodology!=null&&!holder.methodology.equals("")&&!holder.methodology.equals("null"))?holder.methodology:"comptometer");

                                    editor.putString("operation",String.valueOf(items.get(position).getOperacionName()));
                                    editor.apply();
                                    //If internet then change state en server
                                    if(connectionDetector.isConnectingToInternet()){
                                        ShipmentModel shipment=SqliteClass.getInstance(context).databasehelp.shipmentSql.getShipment(String.valueOf(items.get(position).getShipmentNumber()));
                                        JSONObject jsonObject=Util.convertModel(shipment,ConstValue.SHIPMENT_ON_PROGRESS,razon);
                                        Common.putShipment(context,jsonObject,ConstValue.SHIPMENT_ORDER_PUT+shipment.getId()+"/");
                                    }
                                    Intent i = new Intent(context, ReceptionOrderFormActivity.class);
                                    context.startActivity(i);
                                }).show();
                    }
                }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public TextView textShipment,textReceiver,textEnterprise,
                textDate,txtPlaca,textDriver,textProducto,textOperation, textRoute, text_methodologyCharge, volumeType;
        public  ImageView state;
        protected String methodology;

        public ViewHolder(View itemView) {
            super(itemView);
            textShipment = itemView.findViewById(R.id.text_shipment);
            textReceiver =  itemView.findViewById(R.id.text_receiver);
            textOperation =  itemView.findViewById(R.id.text_operations);
            textEnterprise =  itemView.findViewById(R.id.text_enterprise);
            textDriver =  itemView.findViewById(R.id.text_driver);
            textProducto =  itemView.findViewById(R.id.text_product);
            textDate =  itemView.findViewById(R.id.text_date);
            txtPlaca =  itemView.findViewById(R.id.text_placa);
            textRoute =  itemView.findViewById(R.id.text_route_operations);
            volumeType =  itemView.findViewById(R.id.volumeType);
            text_methodologyCharge = itemView.findViewById(R.id.text_methodologyCharge);
            state =  itemView.findViewById(R.id.img_state);
        }

        public void bind(ShipmentModel model){
            textShipment.setText( model.getShipmentNumber());
            textOperation.setText(model.getOperacionName());
            textEnterprise.setText(model.getShipment_company());
            methodology = model.getMethodology();
            if(model.getMethodology().equals("weight")){
                textReceiver.setText(model.getCharged_volume_60().equals("null")? "0":model.getCharged_volume_60());
                text_methodologyCharge.setText("RESIDUALES X PESO");
                volumeType.setText("GALONES (VOLUMEN A 60°):");
            } else {
                textReceiver.setText(model.getQuantityGalons().equals("null")? "0":model.getQuantityGalons());
                text_methodologyCharge.setText("CONTOMETRO");
                volumeType.setText("GALONES (VOLUMEN A OBS):");
            }
            textProducto.setText(model.getProducts());
            textDate.setText(model.getShipment_document_date());
            txtPlaca.setText(model.getPlateTracto());
            textDriver.setText(model.getDriver());
            textRoute.setText(model.getRoute());
        }
    }
}