package petroperu.connecttix.tareo;

import android.content.Context;
import android.graphics.Color;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class card_incidencia_adaptador extends RecyclerView.Adapter<card_incidencia_adaptador.ViewHolder> {
    private List<card_incidencia_elementos> nData;
    private LayoutInflater nInflater;
    private Context context;
    //==============================================================Detectar click
    final card_incidencia_adaptador.OnItemClickListener listener;

    public interface  OnItemClickListener{
        void onItemClick(card_incidencia_elementos item);
        void onDocumentoClick(card_incidencia_elementos item);
    }

    public card_incidencia_adaptador(List<card_incidencia_elementos> itemList, Context context, OnItemClickListener listener){
        this.nInflater = LayoutInflater.from(context);
        this.context = context;
        this.nData = itemList;
        this.listener = listener;
    }

    @Override
    public int getItemCount() { return nData.size(); }

    @Override
    public card_incidencia_adaptador.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = nInflater.from(parent.getContext()).inflate(R.layout.card_hr_incidencia, parent, false);
        return new card_incidencia_adaptador.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final card_incidencia_adaptador.ViewHolder holder, final int position){
        holder.cv.setAnimation(AnimationUtils.loadAnimation(context, R.anim.animacion_escala));
        holder.binData(nData.get(position));
    }

    public void  setItems(List<card_incidencia_elementos> items) {nData = items;}

    public class ViewHolder extends RecyclerView.ViewHolder{

        TextView incidencia, start_date, end_date, comentario;
        Button documento;
        CardView cv;
        ViewHolder(View itemView){
            super(itemView);

            incidencia = itemView.findViewById(R.id.txt_incidencia);
            start_date = itemView.findViewById(R.id.txt_fecha_inicio);
            end_date = itemView.findViewById(R.id.txt_fecha_fin);
            comentario = itemView.findViewById(R.id.txt_comentario);
            documento = itemView.findViewById(R.id.btn_documento);
            cv = itemView.findViewById(R.id.card_hr_incidencia);
        }

        void binData(final card_incidencia_elementos item){

            switch (item.getIncidence()){
                case "T":   incidencia.setBackgroundColor(Color.parseColor("#dce6f1")); incidencia.setText("TRABAJO"); break;
                case "D":   incidencia.setBackgroundColor(Color.parseColor("#92d070")); incidencia.setText("DESCANSO"); break;
                case "L":   incidencia.setBackgroundColor(Color.parseColor("#366092")); incidencia.setText("LICENCIA"); break;
                case "V":   incidencia.setBackgroundColor(Color.parseColor("#ffff00")); incidencia.setText("VACACIONES"); break;
                case "I":   incidencia.setBackgroundColor(Color.parseColor("#e26b0a")); incidencia.setText("INDUCCIÓN-CAPACITACION"); break;
                case "DM":  incidencia.setBackgroundColor(Color.parseColor("#ffc000")); incidencia.setText("DESCANSO MÉDICO"); break;
                case "R":   incidencia.setBackgroundColor(Color.parseColor("#ff0000")); incidencia.setText("RETIRADO"); break;
            }


            start_date.setText(item.getStartDate());
            end_date.setText(item.getEndDate());
            comentario.setText(item.getComment());
            //============================================================== HACER CLICK EN LA TARGETA
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(item);
                }
            });
            documento.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(item);
                }
            });

        }
    }
}
