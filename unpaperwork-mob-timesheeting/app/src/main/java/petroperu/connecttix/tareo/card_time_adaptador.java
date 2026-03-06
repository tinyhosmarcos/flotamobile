package petroperu.connecttix.tareo;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class card_time_adaptador extends RecyclerView.Adapter<card_time_adaptador.ViewHolder> {
    private List<card_time_elementos> nData;
    private LayoutInflater nInflater;
    private Context context;

    public card_time_adaptador(List<card_time_elementos> itemList, Context context){
        this.nInflater = LayoutInflater.from(context);
        this.context = context;
        this.nData = itemList;
    }

    @Override
    public int getItemCount() { return nData.size(); }

    @Override
    public card_time_adaptador.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = nInflater.from(parent.getContext()).inflate(R.layout.card_hr_time, parent, false);
        return new card_time_adaptador.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final card_time_adaptador.ViewHolder holder, final int position){
        holder.cv.setAnimation(AnimationUtils.loadAnimation(context, R.anim.animacion_escala));
        holder.binData(nData.get(position));
    }

    public void  setItems(List<card_time_elementos> items) {nData = items;}

    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView fecha, incidencia;
        CardView cv;
        ViewHolder(View itemView){
            super(itemView);
            fecha = itemView.findViewById(R.id.txt_fecha);
            incidencia = itemView.findViewById(R.id.txt_incidencia);
            cv = itemView.findViewById(R.id.card_time);

        }

        void binData(final card_time_elementos item){
            fecha.setText(item.getDate());

            switch (item.getIncidence()){
                case "T":   incidencia.setBackgroundColor(Color.parseColor("#dce6f1")); incidencia.setText("TRABAJO"); break;
                case "D":   incidencia.setBackgroundColor(Color.parseColor("#92d070")); incidencia.setText("DESCANSO"); break;
                case "L":   incidencia.setBackgroundColor(Color.parseColor("#366092")); incidencia.setText("LICENCIA"); break;
                case "V":   incidencia.setBackgroundColor(Color.parseColor("#ffff00")); incidencia.setText("VACACIONES"); break;
                case "I":   incidencia.setBackgroundColor(Color.parseColor("#e26b0a")); incidencia.setText("INDUCCIÓN\nCAPACITACION"); break;
                case "DM":  incidencia.setBackgroundColor(Color.parseColor("#ffc000")); incidencia.setText("DESCANSO MÉDICO"); break;
                case "R":   incidencia.setBackgroundColor(Color.parseColor("#ff0000")); incidencia.setText("RETIRADO"); break;
            }

        }
    }
}
