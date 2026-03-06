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

public class card_pr_adaptador extends RecyclerView.Adapter<card_pr_adaptador.ViewHolder> {
    private List<card_pr_elementos> nData;
    private LayoutInflater nInflater;
    private Context context;

    public card_pr_adaptador(List<card_pr_elementos> itemList, Context context){
        this.nInflater = LayoutInflater.from(context);
        this.context = context;
        this.nData = itemList;
    }

    @Override
    public int getItemCount() { return nData.size(); }

    @Override
    public card_pr_adaptador.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = nInflater.from(parent.getContext()).inflate(R.layout.card_pr, parent, false);
        return new card_pr_adaptador.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final card_pr_adaptador.ViewHolder holder, final int position){
        holder.cv.setAnimation(AnimationUtils.loadAnimation(context, R.anim.animacion_escala));
        holder.binData(nData.get(position));
    }

    public void  setItems(List<card_pr_elementos> items) {nData = items;}

    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView numero, nombre, empresa, puesto, regimen, horas;
        CardView cv;
        ViewHolder(View itemView){
            super(itemView);
            nombre = itemView.findViewById(R.id.txt_nombre);
            empresa = itemView.findViewById(R.id.txt_empresa);
            puesto = itemView.findViewById(R.id.txt_puesto);
            regimen = itemView.findViewById(R.id.txt_regimen);
            cv = itemView.findViewById(R.id.card_pr);

        }

        void binData(final card_pr_elementos item){
            nombre.setText(item.getNombre());
            empresa.setText(item.getEmpresa());
            puesto.setText(item.getPuesto());
            regimen.setText(item.getRegimen());
        }
    }
}
