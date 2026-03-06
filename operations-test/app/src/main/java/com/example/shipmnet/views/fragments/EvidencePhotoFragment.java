package com.example.shipmnet.views.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.Glide;
import com.example.shipmnet.R;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.views.activities.PhotoActivity;

public class EvidencePhotoFragment extends Fragment {

    EditText ubi_unidad;
    Button takePhotoUnity, takePhotoContometer;
    Context context;
    ImageView  photoFrameUnity, photoFrameContometer;
    boolean hasPhotoUnity = false;
    boolean hasPhotoContometer = false;
    LinearLayout layout_photo_contometer;

    public EvidencePhotoFragment() {}


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_part_three, container, false);
        context = getContext();

        SharedPreferences sharedPref = getActivity().getSharedPreferences("values",Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();

        hasPhotoUnity = SqliteClass.getInstance(context).databasehelp.imageSql.checkIfExistsPhoto(sharedPref.getString("numeroGuia",""),"PU");
        photoFrameUnity = rootView.findViewById(R.id.ic_photo_unity);
        takePhotoUnity =  rootView.findViewById(R.id.bt_take_photo_unity);
        layout_photo_contometer = rootView.findViewById(R.id.layout_photo_contometer);

        hasPhotoContometer = SqliteClass.getInstance(context).databasehelp.imageSql.checkIfExistsPhoto(sharedPref.getString("numeroGuia",""),"PC");
        photoFrameContometer = rootView.findViewById(R.id.ic_photo_contometer);
        takePhotoContometer =  rootView.findViewById(R.id.bt_take_contometer);

        ubi_unidad= rootView.findViewById(R.id.ubi_actual_unidad);
        String latloc ="Ubicación actual: " + sharedPref.getString("lastLatitud", "") + ", " + sharedPref.getString("lastLongitud", "");
        ubi_unidad.setText(latloc);

        if(hasPhotoUnity){
            String pathU = SqliteClass.getInstance(context).databasehelp.imageSql.getImagePath(sharedPref.getString("numeroGuia",""),"PU");
            takePhotoUnity.setVisibility(View.GONE);
            Glide.with(context)
                    .load("file:///"+ pathU)
                    .into(photoFrameUnity);
        }

        takePhotoUnity.setOnClickListener(v -> {
            Intent i = new Intent(getContext(), PhotoActivity.class);
            editor.putString("type_photo","PU");
            editor.apply();
            getContext().startActivity(i);
        });

        if(hasPhotoContometer){
            String pathC = SqliteClass.getInstance(context).databasehelp.imageSql.getImagePath(sharedPref.getString("numeroGuia",""),"PC");
            takePhotoContometer.setVisibility(View.GONE);
            Glide.with(context)
                    .load("file:///"+ pathC)
                    .into(photoFrameContometer);
        }

        takePhotoContometer.setOnClickListener(v -> {
            Intent i = new Intent(getContext(), PhotoActivity.class);
            editor.putString("type_photo","PC");
            editor.apply();
            getContext().startActivity(i);
        });
        if(sharedPref.getString("methodology","comptometer").equals("weight")){
            layout_photo_contometer.setVisibility(View.GONE);
        }

        return rootView;
    }


}
