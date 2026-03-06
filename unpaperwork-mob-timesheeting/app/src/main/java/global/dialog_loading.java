package global;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.Window;

import petroperu.connecttix.tareo.R;

public class dialog_loading {
    Activity activity;
    AlertDialog dialog;

    public dialog_loading(Activity myActivity){ activity = myActivity; }

    public void iniciar(){
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);

        LayoutInflater inflater = activity.getLayoutInflater();
        builder.setView(inflater.inflate(R.layout.dialog_cargando,null));
        builder.setIcon(R.drawable.ic_logo_short);
        builder.setInverseBackgroundForced(true);
        builder.setCancelable(false);

        dialog = builder.create();
        dialog.show();
        Window window = dialog.getWindow();
        window.setLayout(550,550);
    }

    public void terminar(){
        dialog.hide();
    }
}
