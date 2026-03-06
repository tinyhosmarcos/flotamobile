package com.example.shipmnet.views.fragments;

import static android.app.Activity.RESULT_CANCELED;
import static android.app.Activity.RESULT_OK;

import static com.example.shipmnet.database.SqliteClass.KEY_IMAORDNUM;
import static com.example.shipmnet.resource.HorizontalValues.galleryEvidencePhotoFragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.shipmnet.R;
import com.example.shipmnet.adapters.PhotoAdapter;
import com.example.shipmnet.config.ConstValue;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.ImageModel;
import com.example.shipmnet.models.PhotoEvidence;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.network.Common;
import com.example.shipmnet.resource.HorizontalValues;
import com.example.shipmnet.resource.OnIntentReceived;
import com.example.shipmnet.utils.Position;
import com.example.shipmnet.utils.Protocol;
import com.example.shipmnet.views.activities.FormGuidesSlope;
import com.example.shipmnet.views.activities.PhotoActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class GalleryEvidencePhotoFragment extends Fragment implements OnIntentReceived {
    Context context;
    TextView header_photo;
    private RecyclerView gallery_recycler_photos;
    private static final int REQUEST = 115;
    private PhotoAdapter adapter;
    private RecyclerView.LayoutManager layoutManager;
    private List<PhotoEvidence> list;
    FloatingActionButton take_photo_evidence;
    TextInputEditText comment;
    String label_select_type_photo;
    ReceptionOrderModel receptionOrder;
    SharedPreferences sharedPref;

    public GalleryEvidencePhotoFragment() {}

    @Override
    public void onIntent(Intent i, int resultCode) {

        if (resultCode == RESULT_OK) {
            Bitmap imageBitmap = null;
            ImageModel imageModel = null;
            try {
                imageBitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), Uri.parse(HorizontalValues.photoCompliance));
            } catch (IOException e) {
                e.printStackTrace();
            }
            int origWidth = Objects.requireNonNull(imageBitmap).getWidth();
            int origHeight = imageBitmap.getHeight();
            int targetWidth = 400;
            int targetHeight = 600;
            Location location = Position.getLastBestLocation(context);
            if (origWidth<=origHeight) {
                if (origWidth > targetWidth) {
                    int destHeight = origHeight / (origWidth / targetWidth);
                    Bitmap b2 = Bitmap.createScaledBitmap(imageBitmap, targetWidth, destHeight, false);
                    ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                    b2.compress(Bitmap.CompressFormat.JPEG, 80, outStream);
                    PhotoEvidence photoEvidence = new PhotoEvidence(
                            b2,
                            label_select_type_photo,
                            "",
                            comment.getText().toString(),
                            ""+receptionOrder.getId(),
                            location.getLongitude()+"",
                            location.getLatitude()+"",
                            new Date() + ""
                    );
                    adapter.addElement(photoEvidence);
                } else {
                    PhotoEvidence photoEvidence = new PhotoEvidence(
                            imageBitmap,
                            label_select_type_photo,
                            "",
                            comment.getText().toString(),
                            ""+receptionOrder.getId(),
                            location.getLongitude()+"",
                            location.getLatitude()+"",
                            new Date() + "");
                    adapter.addElement(photoEvidence);
                }
            } else {
                if (origHeight > targetHeight) {
                    int destWidth = origWidth / (origHeight / targetHeight);
                    Bitmap b2 = Bitmap.createScaledBitmap(imageBitmap, destWidth, targetHeight, false);
                    ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                    b2.compress(Bitmap.CompressFormat.JPEG, 80, outStream);
                    PhotoEvidence photoEvidence = new PhotoEvidence(
                            b2,
                            label_select_type_photo,
                            "",
                            comment.getText().toString(),
                            ""+receptionOrder.getId(),
                            location.getLongitude()+"",
                            location.getLatitude()+"",
                            new Date() + "");
                    adapter.addElement(photoEvidence);
                } else {
                    PhotoEvidence photoEvidence = new PhotoEvidence(
                            imageBitmap,
                            label_select_type_photo,
                            "",
                            comment.getText().toString(),
                            ""+receptionOrder.getId(),
                            location.getLongitude()+"",
                            location.getLatitude()+"",
                            new Date() + "");
                    adapter.addElement(photoEvidence);
                }
            }
            imageModel = new ImageModel(0,
                    HorizontalValues.photoCompliance,
                    receptionOrder.getOrdernNumberApi(),
                    sharedPref.getString("numeroGuia",""),
                    "0",
                    sharedPref.getString("type_photo","PU"),
                    "No",
                    location.getLongitude()+"",
                    location.getLatitude()+"",
                    new Date() + "",
                    label_select_type_photo,
                    "",
                    comment.getText().toString()
            );
            SqliteClass.getInstance(context).databasehelp.imageSql.addImage(imageModel);
        } else if (resultCode == RESULT_CANCELED) {
            Toast.makeText(getActivity(), "No hay seleccion de foto", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(getActivity(), "Ocurrio un error ...", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_gallery_evidence, container, false);
        context = getContext();

        sharedPref = getActivity().getSharedPreferences("values", Context.MODE_PRIVATE);
        receptionOrder = SqliteClass.getInstance(getActivity()).databasehelp.receptionOrderSql.getReceptionOrder(sharedPref.getString("numeroGuia",""));
        ArrayList<ImageModel> imageModels = SqliteClass.getInstance(context).databasehelp.imageSql.getImagesByField(receptionOrder.getOrdernNumberApi(),KEY_IMAORDNUM);
        take_photo_evidence = rootView.findViewById(R.id.take_photo_evidence);
        header_photo = rootView.findViewById(R.id.header_photo);
        take_photo_evidence.setOnClickListener(v -> checkOpenCamera());
        gallery_recycler_photos = rootView.findViewById(R.id.gallery_recycler_photos);
        gallery_recycler_photos.setHasFixedSize(true);
        layoutManager = new GridLayoutManager(context, 3);
        gallery_recycler_photos.setLayoutManager(layoutManager);
        list = new ArrayList();
        adapter = new PhotoAdapter(list, context, header_photo);
        gallery_recycler_photos.setAdapter(adapter);
        createGallery(imageModels);
        return rootView;
    }

    private void createGallery(ArrayList<ImageModel> gallery){
        for (int i = 0; i < gallery.size();i++){
            Bitmap imageBitmap;
            try {
                imageBitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), Uri.parse(gallery.get(i).getName()));
                int origWidth = Objects.requireNonNull(imageBitmap).getWidth();
                int origHeight = imageBitmap.getHeight();
                int targetWidth = 400;
                int targetHeight = 600;
                if (origWidth<=origHeight) {
                    if (origWidth > targetWidth) {
                        int destHeight = origHeight / (origWidth / targetWidth);
                        Bitmap b2 = Bitmap.createScaledBitmap(imageBitmap, targetWidth, destHeight, false);
                        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                        b2.compress(Bitmap.CompressFormat.JPEG, 80, outStream);
                        PhotoEvidence photoEvidence = new PhotoEvidence(
                                b2,
                                gallery.get(i).getLabel(),
                                "",
                                gallery.get(i).getComment(),
                                ""+receptionOrder.getId(),
                                gallery.get(i).getGps_longitude(),
                                gallery.get(i).getGps_latitude(),
                                gallery.get(i).getDatetime()
                        );
                        adapter.addElement(photoEvidence);
                    } else {
                        PhotoEvidence photoEvidence = new PhotoEvidence(
                                imageBitmap,
                                gallery.get(i).getLabel(),
                                "",
                                gallery.get(i).getComment(),
                                ""+receptionOrder.getId(),
                                gallery.get(i).getGps_longitude(),
                                gallery.get(i).getGps_latitude(),
                                gallery.get(i).getDatetime()
                        );
                        adapter.addElement(photoEvidence);
                    }
                } else {
                    if (origHeight > targetHeight) {
                        int destWidth = origWidth / (origHeight / targetHeight);
                        Bitmap b2 = Bitmap.createScaledBitmap(imageBitmap, destWidth, targetHeight, false);
                        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                        b2.compress(Bitmap.CompressFormat.JPEG, 80, outStream);
                        PhotoEvidence photoEvidence = new PhotoEvidence(
                                b2,
                                gallery.get(i).getLabel(),
                                "",
                                gallery.get(i).getComment(),
                                ""+receptionOrder.getId(),
                                gallery.get(i).getGps_longitude(),
                                gallery.get(i).getGps_latitude(),
                                gallery.get(i).getDatetime()
                        );
                        adapter.addElement(photoEvidence);
                    } else {
                        PhotoEvidence photoEvidence = new PhotoEvidence(
                                imageBitmap,
                                gallery.get(i).getLabel(),
                                "",
                                gallery.get(i).getComment(),
                                ""+receptionOrder.getId(),
                                gallery.get(i).getGps_longitude(),
                                gallery.get(i).getGps_latitude(),
                                gallery.get(i).getDatetime()
                        );
                        adapter.addElement(photoEvidence);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static boolean hasPermissions(Context context, String... permissions) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && context != null && permissions != null) {
            for (String permission : permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isLocationEnabled(Context context) {
        int locationMode = 0;
        String locationProviders;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT){
            try {
                locationMode = Settings.Secure.getInt(context.getContentResolver(), Settings.Secure.LOCATION_MODE);

            } catch (Settings.SettingNotFoundException e) {
                e.printStackTrace();
                return false;
            }

            return locationMode != Settings.Secure.LOCATION_MODE_OFF;

        }else{
            locationProviders = Settings.Secure.getString(context.getContentResolver(), Settings.Secure.LOCATION_PROVIDERS_ALLOWED);
            return !TextUtils.isEmpty(locationProviders);
        }
    }

    public void checkOpenCamera(){
        if(!isLocationEnabled(getActivity())){
            Toast.makeText(getActivity(), "EL GPS NO ESTA HABILITADO", Toast.LENGTH_LONG).show();
            Location location = Position.getLastBestLocation(context);
            if(location==null){
                Toast.makeText(getActivity(), "EL GPS NO ESTA HABILITADO", Toast.LENGTH_LONG).show();
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            String[] PERMISSIONS = {android.Manifest.permission.READ_EXTERNAL_STORAGE,android.Manifest.permission.WRITE_EXTERNAL_STORAGE};
            if (!hasPermissions(getActivity(), PERMISSIONS)) {
                ActivityCompat.requestPermissions(getActivity(), PERMISSIONS, REQUEST );
            } else {
                openCamera();
            }
        } else {
            openCamera();
        }
    }

    public void openCamera() {
        AlertDialog alertDialog;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view_modal = inflater.inflate(R.layout.dialog_settings, null);
        Button btnFire = view_modal.findViewById(R.id.btn_ok);
        Button btnCancel = view_modal.findViewById(R.id.btn_cancel);
        Spinner spinner = view_modal.findViewById(R.id.spnr_type_photo);
        comment = view_modal.findViewById(R.id.comment_photo);
        ArrayList<String> type_photos = new ArrayList<>();
        if(sharedPref.getString("methodology","comptometer").equals("weight")){
            type_photos.add("-");
            type_photos.add("UNIDAD DE TRANSPORTE");
            type_photos.add("TICKET DE PESOS");
            type_photos.add("DOCUMENTO");
        } else {
            type_photos.add("-");
            type_photos.add("UNIDAD DE TRANSPORTE");
            type_photos.add("CONTOMETRO");
            type_photos.add("DOCUMENTO");
        }
        spinner.setAdapter(new ArrayAdapter<>(context, android.R.layout.simple_list_item_1,type_photos));
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                label_select_type_photo = type_photos.get(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        builder.setView(view_modal);
        alertDialog = builder.create();
        btnFire.setOnClickListener(view1 -> {
            if(label_select_type_photo.equals("")||label_select_type_photo.equals("-")){
                Toast.makeText(context, "Seleccione un tipo",Toast.LENGTH_SHORT).show();
                return;
            }
            Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            try {
                File photoFile = null;
                try {
                    photoFile = createImageFile();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
                if (photoFile != null) {
                    i.putExtra(MediaStore.EXTRA_OUTPUT,
                            FileProvider.getUriForFile(context,
                                    context.getApplicationContext().getPackageName() + ".provider", photoFile));
                }
                galleryEvidencePhotoFragment = this;
                getActivity().startActivityForResult(i, 80);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(context,"NO HAY CÁMARAS DISPONIBLES",Toast.LENGTH_SHORT).show();
            }
            alertDialog.dismiss();
        });
        btnCancel.setOnClickListener(view12 -> alertDialog.dismiss());
        alertDialog.show();
    }

    private File createImageFile() throws IOException {
        @SuppressLint("SimpleDateFormat") String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp;
        File storageDir = Objects.requireNonNull(getActivity()).getExternalFilesDir(
                Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,
                ".jpg",
                storageDir
        );
        HorizontalValues.photoCompliance = "file:" + image.getAbsolutePath();
        return image;
    }
}
