package com.example.shipmnet.views.activities;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.Toast;
import com.example.shipmnet.R;
import com.example.shipmnet.database.SqliteClass;
import com.example.shipmnet.models.ImageModel;
import com.otaliastudios.cameraview.CameraUtils;
import com.otaliastudios.cameraview.PictureResult;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

public class PicturePreviewActivity extends AppCompatActivity {

    private static PictureResult picture;
    String imageFileName = "";
    String mCurrentPhotoPath = "";
    ImageModel imageModel;

    public static void setPictureResult(@Nullable PictureResult pictureResult) {
        picture = pictureResult;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_picture_preview);
        Objects.requireNonNull(getSupportActionBar()).setTitle("Vista Previa");
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        final PictureResult result = picture;
        if (result == null) {
            finish();
            return;
        }
        final ImageView imageView = findViewById(R.id.image);
        try {
            result.toBitmap(1000, 1000, imageView::setImageBitmap);
        } catch (UnsupportedOperationException e) {
            imageView.setImageDrawable(new ColorDrawable(Color.GREEN));
            Toast.makeText(this, "Can't preview this format: " + picture.getFormat(),
                    Toast.LENGTH_LONG).show();
        }
        if (result.isSnapshot()) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(result.getData(), 0, result.getData().length, options);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (!isChangingConfigurations()) {
            setPictureResult(null);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.save_image, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId() == android.R.id.home){
            finish();
        }
        else if (item.getItemId() == R.id.action_save) {
            Toast.makeText(this, "Guardando imagen ...", Toast.LENGTH_SHORT).show();
            switch (picture.getFormat()) {
                case JPEG:
                case DNG:
                    break;
                default: throw new RuntimeException("Unknown format.");
            }
            File file = null;
            try { file = createImageFile(); } catch (IOException e) { e.printStackTrace(); }
            assert file != null;
            CameraUtils.writeToFile(picture.getData(), file, file1 -> {
                if (file1 != null) {
                    Context context = PicturePreviewActivity.this;
                    Intent intent = new Intent(PicturePreviewActivity.this, ReceptionOrderFormActivity.class);
                    Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file1);
                    intent.putExtra(MediaStore.EXTRA_OUTPUT, uri); /* Meant to save image on device*/
                    intent.putExtra(Intent.EXTRA_STREAM, uri);
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    SharedPreferences sharedPref = getSharedPreferences("values",Context.MODE_PRIVATE);
                    imageModel = new ImageModel(0,
                            mCurrentPhotoPath,
                            sharedPref.getString("numeroGuia",""),
                            sharedPref.getString("numeroGuia",""),
                            "0",
                            sharedPref.getString("type_photo","PU"),
                            "No","","","","","","");
                    SqliteClass.getInstance(context).databasehelp.imageSql.addImage(imageModel);
                    intent.putExtra("response", "photoSaved");
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(PicturePreviewActivity.this, "Error while writing file.", Toast.LENGTH_SHORT).show();
                }
            });
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private File createImageFile() throws IOException {
        @SuppressLint("SimpleDateFormat") String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(imageFileName, ".jpg", storageDir );
        mCurrentPhotoPath = image.getAbsolutePath();
        return image;
    }
}
