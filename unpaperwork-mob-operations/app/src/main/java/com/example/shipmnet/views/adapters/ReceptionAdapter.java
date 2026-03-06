package com.example.shipmnet.views.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shipmnet.R;
import com.example.shipmnet.models.ReceptionOrderModel;
import java.util.ArrayList;
import java.util.List;

public class ReceptionAdapter extends RecyclerView.Adapter<ReceptionAdapter.ViewHolder> {

    Context context;
    List<ReceptionOrderModel> items;

    public ReceptionAdapter(Context context, ArrayList<ReceptionOrderModel> items){
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View contactView = inflater.inflate(R.layout.row_item_receipment, parent, false);
        return new ViewHolder(contactView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public TextView textNumberOrder,textShipment,textReceiver, textCompany,textDriver,textPlateCistern,textPlateTracto,textProduct,textGalones,textDate,textScop,textReOperacion;
        public ImageView img_detail;
        public LinearLayout lnt_detail;
        public CardView menu_desplegable;

        @SuppressLint("CutPasteId")
        public ViewHolder(View itemView) {
            super(itemView);
            textNumberOrder =  itemView.findViewById(R.id.text_number_order);
            textShipment =  itemView.findViewById(R.id.text_guia);
            textReceiver =  itemView.findViewById(R.id.text_date);
            textCompany =  itemView.findViewById(R.id.text_company);
            textDriver = itemView.findViewById(R.id.text_driver);
            textPlateCistern = itemView.findViewById(R.id.text_plate_cistern);
            textPlateTracto =  itemView.findViewById(R.id.text_plate_tracto);
            textProduct = itemView.findViewById(R.id.text_product);
            textDate =  itemView.findViewById(R.id.text_date);
            textScop =  itemView.findViewById(R.id.text_scop);
            textGalones = itemView.findViewById(R.id.text_receiver);
            img_detail = itemView.findViewById(R.id.img_detail);
            textReOperacion = itemView.findViewById(R.id.text_reoperaci);
            menu_desplegable = itemView.findViewById(R.id.menu_desplegable);
            lnt_detail = itemView.findViewById(R.id.lnt_detail);
            menu_desplegable.setOnClickListener(v -> {
                if(lnt_detail.getVisibility()==View.VISIBLE){
                    lnt_detail.setVisibility(View.GONE);
                    img_detail.setImageResource(R.drawable.ic_show);
                } else {
                    lnt_detail.setVisibility(View.VISIBLE);
                    img_detail.setImageResource(R.drawable.ic_not_show);
                }
            });
        }

        public void bind(ReceptionOrderModel model){
            SharedPreferences sharedPref = context.getSharedPreferences("values",Context.MODE_PRIVATE);
            SharedPreferences sharedPrefOrder = context.getSharedPreferences(sharedPref.getString("numeroBoleta","000001"),Context.MODE_PRIVATE);
            textNumberOrder.setText(model.getOrderNumber());
            textShipment.setText(model.getShipmentNumber());
            textReceiver.setText(model.getReceptionDate());
            textCompany.setText(model.getTransportCompany());
            textDriver.setText(model.getDriver());
            textPlateCistern.setText(model.getCisternPlate());
            textPlateTracto.setText(model.getTractPlate());
            textProduct.setText(model.getProducto());
            textDate.setText(model.getReceptionDate());
            textScop.setText(model.getScop());
            textGalones.setText(sharedPrefOrder.getString("galones",""));
            textReOperacion.setText(model.getReoperaciName());
        }
    }
}