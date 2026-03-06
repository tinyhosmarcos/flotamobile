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
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.network.ConnectionDetector;
import com.example.shipmnet.utils.Protocol;
import com.example.shipmnet.views.activities.FormGuidesSlope;
import java.util.ArrayList;
import java.util.List;

public class SlopeAdapter extends RecyclerView.Adapter<SlopeAdapter.ViewHolder> {

    Context context;
    List<ShipmentModel> items;
    ConnectionDetector connectionDetector;
    Protocol protocol;

    public SlopeAdapter(Context context, ArrayList<ShipmentModel> items){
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
        SharedPreferences sharedPrefLogin = context.getSharedPreferences("login_preferences",Context.MODE_PRIVATE);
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
        // Completa los datos pendientes
        holder.itemView.setOnClickListener(v -> {
            // optener id de guia - para consultar si faltan datos
            if (holder.sendServer.equals("no")){
                Toast.makeText(context,"LA GUIA HA SIDO GUARDADA PREVIAMENTE PARA ENVIARSE AL SERVIDOR",Toast.LENGTH_LONG).show();
                return;
            }
            Intent i = new Intent(context, FormGuidesSlope.class);
            i.putExtra("methodology",holder.methodology);
            i.putExtra("idSQL",holder.idSQL);
            i.putExtra("idAPI",holder.idApi);
            i.putExtra("isPetro",sharedPrefLogin.getString("companyName",
                    "PETROLEOS DEL PERU PETROPERU SA").equals("PETROLEOS DEL PERU PETROPERU SA"));
            context.startActivity(i);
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
        protected int idSQL, idApi;
        protected String methodology;
        protected String sendServer;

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
            volumeType =  itemView.findViewById(R.id.volumeType);
            textRoute =  itemView.findViewById(R.id.text_route_operations);
            text_methodologyCharge = itemView.findViewById(R.id.text_methodologyCharge);
            state =  itemView.findViewById(R.id.img_state);
        }

        @SuppressLint("SetTextI18n")
        public void bind(ShipmentModel model){
            idSQL = model.getId_Sql();
            idApi = model.getId();
            textShipment.setText( model.getShipmentNumber());
            textOperation.setText(model.getOperacionName());
            textEnterprise.setText(model.getShipment_company());
            methodology = model.getMethodology();
            sendServer = model.getSend_server()==null?"":model.getSend_server();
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