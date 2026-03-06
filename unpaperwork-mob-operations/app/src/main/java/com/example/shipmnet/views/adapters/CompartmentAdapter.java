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
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.utils.Util;
import com.example.shipmnet.views.activities.CompartmentsFormActivity;
import com.example.shipmnet.views.activities.ReceptionOrderFormActivity;
import java.util.ArrayList;
import java.util.List;

public class CompartmentAdapter extends RecyclerView.Adapter<CompartmentAdapter.ViewHolder> {

    Context context;
    List<CompartmentModel> items;

    public CompartmentAdapter(Context context, ArrayList<CompartmentModel> items){
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View contactView = inflater.inflate(R.layout.row_item_compartment, parent, false);
        ViewHolder viewHolder = new ViewHolder(contactView);
        return viewHolder;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        // Set item views based on your views and data model
        holder.textShipment.setText("Compartimento " + items.get(position).getName());
        CompartmentModel model = SqliteClass.getInstance(context).databasehelp.compartmentSql.getCompartmentByPk(String.valueOf(items.get(position).getPk()));
        if(Util.checkValidCompartmentComptometer(model)){
            holder.state.setImageResource(R.drawable.ic_check);
        }
        holder.itemView.setOnClickListener(v -> {
            SharedPreferences sharedPref = context.getSharedPreferences("values", Context.MODE_PRIVATE);
            SharedPreferences.Editor editorOrder = sharedPref.edit();
            if(Util.checkValidCompartmentComptometer(model)){
                Toast.makeText(context, "Este Compartimento ya se descargo", Toast.LENGTH_SHORT).show();
            }else{
                editorOrder.putString("pkCompartimento",String.valueOf(items.get(position).getPk()));// se usa en contometerFragment
                editorOrder.apply();
                Intent intent = new Intent(context, CompartmentsFormActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                context.startActivity(intent);
                ((ReceptionOrderFormActivity) context).finish();
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            SharedPreferences sharedPref = context.getSharedPreferences("values", Context.MODE_PRIVATE);
            SharedPreferences sharedPrefOrder = context.getSharedPreferences(sharedPref.getString("numeroGuia","000001"), Context.MODE_PRIVATE);
            SharedPreferences.Editor editorOrder = sharedPrefOrder.edit();
            editorOrder.putString("pkCompartimento",String.valueOf(items.get(position).getPk()));
            editorOrder.apply();
            Intent intent = new Intent(context, CompartmentsFormActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            context.startActivity(intent);
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    //Data model for every instance
    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView textShipment;
        public ImageView state;
        public ViewHolder(View itemView) {
            super(itemView);
            textShipment = itemView.findViewById(R.id.text_shipment);
            state = itemView.findViewById(R.id.ic_state_compartiment);
        }

    }
}