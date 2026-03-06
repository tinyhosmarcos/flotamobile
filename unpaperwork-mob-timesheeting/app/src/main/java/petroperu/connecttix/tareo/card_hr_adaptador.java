package petroperu.connecttix.tareo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class card_hr_adaptador extends RecyclerView.Adapter<card_hr_adaptador.ViewHolder> {
    private List<card_hr_elementos> nData;
    private LayoutInflater nInflater;
    private Context context;
    //==============================================================Detectar click
    final card_hr_adaptador.OnItemClickListener listener;

    public interface  OnItemClickListener{
        void onItemClick(card_hr_elementos item);
        void onRelevoClick(card_hr_elementos item);
        void onAccionCLick(card_hr_elementos item);
        void onRetirarClick(card_hr_elementos item);
    }

    public card_hr_adaptador(List<card_hr_elementos> itemList, Context context, OnItemClickListener listener){
        this.nInflater = LayoutInflater.from(context);
        this.context = context;
        this.nData = itemList;
        this.listener = listener;
    }

    @Override
    public int getItemCount() { return nData.size(); }

    @Override
    public card_hr_adaptador.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = nInflater.from(parent.getContext()).inflate(R.layout.card_hr, parent, false); // CAMBIO
        return new card_hr_adaptador.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final card_hr_adaptador.ViewHolder holder, final int position){
        holder.cv.setAnimation(AnimationUtils.loadAnimation(context, R.anim.animacion_escala)); //<==== cambio
        holder.binData(nData.get(position));
    }

    public void  setItems(List<card_hr_elementos> items) {nData = items;}

    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView id, party_name, company_party, regime, position, start_date, end_date, regime_conunter;
        Button relevo, accion, retirar;
        CardView cv;
        ViewHolder(View itemView){
            super(itemView);
            id = itemView.findViewById(R.id.txt_numero);
            party_name = itemView.findViewById(R.id.txt_nombre);
            company_party = itemView.findViewById(R.id.txt_empresa);
            position = itemView.findViewById(R.id.txt_puesto);
            regime = itemView.findViewById(R.id.txt_regimen);
            start_date = itemView.findViewById(R.id.txt_Inicio);
            end_date = itemView.findViewById(R.id.txt_Final);
            regime_conunter = itemView.findViewById(R.id.txt_Regimenes);

            relevo = itemView.findViewById(R.id.btn_relevo);
            accion = itemView.findViewById(R.id.btn_accion);
            retirar = itemView.findViewById(R.id.btn_retirar);

            cv = itemView.findViewById(R.id.card_hr);
        }

        void binData(final card_hr_elementos item){
            id.setText(item.getId());
            party_name.setText(item.getParty_name());
            company_party.setText(item.getCompany_party());
            position.setText(item.getPosition());
            regime.setText(item.getRegime());
            start_date.setText(item.getStart_date());
            end_date.setText(item.getEnd_date());
            regime_conunter.setText(item.getRegime_conunter());

            //============================================================== HACER CLICK EN LA TARGETA
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(item);
                }
            });
            //============================================================== CLICK EN EL BOTON RELEVO
            relevo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onRelevoClick(item);
                }
            });
            //============================================================== CLICK EN EL BOTON ACCION
            accion.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onAccionCLick(item);
                }
            });
            //============================================================== CLICK EN EL BOTON RETIRAR
            retirar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onRetirarClick(item);
                }
            });
        }
    }
}
