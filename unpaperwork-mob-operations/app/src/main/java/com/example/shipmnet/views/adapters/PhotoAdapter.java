package com.example.shipmnet.views.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shipmnet.R;
import com.example.shipmnet.models.PhotoEvidence;

import java.util.List;

public class PhotoAdapter extends RecyclerView.Adapter<PhotoAdapter.ProjectViewHolder>{
    private List<PhotoEvidence> items;
    private Context context;
    private TextView header;
    public static class ProjectViewHolder extends RecyclerView.ViewHolder{
        public ImageView imageEvidence;
        public ImageView deleteImage;
        public TextView typePhoto;
        public LinearLayout boxImage;
        public ProjectViewHolder(View v){
            super(v);
            boxImage = v.findViewById(R.id.boxImage);
            imageEvidence = v.findViewById(R.id.imageEvidence);
            deleteImage = v.findViewById(R.id.deleteImage);
            typePhoto = v.findViewById(R.id.typePhoto);
        }
    }
    public PhotoAdapter(List<PhotoEvidence> items, Context context, TextView header){
        this.context = context;
        this.items = items;
        this.header = header;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void addElement(PhotoEvidence project){
        items.add(project);
        notifyDataSetChanged();
        header.setVisibility(View.VISIBLE);
    }

    @SuppressLint("NotifyDataSetChanged")
    public void deleteElement(int position){
        items.remove(position);
        notifyDataSetChanged();
        if(items.size()==0) {
            header.setVisibility(View.INVISIBLE);
        }
    }
    @Override
    public int getItemCount(){
        return items.size();
    }
    @Override
    public ProjectViewHolder onCreateViewHolder(ViewGroup viewGroup, int i){
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.grid_layout_item_photo_evidence,viewGroup,false);
        return new ProjectViewHolder(v);
    }
    @Override
    public void onBindViewHolder(final ProjectViewHolder projectViewHolder, @SuppressLint("RecyclerView") final int i){
        projectViewHolder.imageEvidence.setImageBitmap(items.get(i).getImage());
        try {
            projectViewHolder.typePhoto.setText(items.get(i).getLabel());
        } catch (Exception ignored) { }
        projectViewHolder.deleteImage.setOnClickListener(v -> showAlertDialogDelete(i));
    }

    private void showAlertDialogDelete(final int position){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Eliminar Foto");
        builder.setMessage("Esta seguro que desea eliminar esta foto ?" );
        builder.setCancelable(false);
        final LayoutInflater inflater = LayoutInflater.from(context);
        builder.setPositiveButton("Eliminar", (dialog, which) -> deleteElement(position));
        builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss());
        AlertDialog dialog= builder.create();
        dialog.show();
    }
}
