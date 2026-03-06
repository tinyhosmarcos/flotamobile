package com.example.shipmnet.utils;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.ShipmentModel;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Util {

    /** Metodo para convertir imagen a base 64
     * @filtepath ruta de la imagen en bd guardada **/
    public static String getFileToByte(String filePath){
        Bitmap bmInitial = BitmapFactory.decodeFile(filePath);
        Bitmap bm = Bitmap.createScaledBitmap(bmInitial, 650, 400, false);
        ByteArrayOutputStream bao = new ByteArrayOutputStream();
        bm.compress(Bitmap.CompressFormat.JPEG, 90, bao);
        byte[] ba = bao.toByteArray();
        return Base64.encodeToString(ba, Base64.DEFAULT);
    }

    public static boolean checkValidCompartmentWeight(CompartmentModel model){
        if(model.getInitialHourVerification()==null ||model.getInitialHourVerification().equals(" ") || model.getInitialHourVerification().equals("")) return false;
        else if(model.getReceptionPoint().equals(" ")  || model.getReceptionPoint() == null) return false;
        else if(model.getTotalVolume60().equals(" ") || model.getTotalVolume60().equals("-")) return false;
        else return !model.getFinalReceptionHour().equals(" ") && !model.getFinalReceptionHour().equals("") && !model.getFinalReceptionHour().equals("-");
    }
    public static boolean checkSimpleValidCompartmentComptometer(CompartmentModel model){
        if(model.getInitialHourVerification()==null ||model.getInitialHourVerification().equals(" ") || model.getInitialHourVerification().equals("")) return false;
        else if(model.getReceptionPoint().equals(" ")  || model.getReceptionPoint() == null) return false;
        else if(model.getContometerIdent().equals(" ") || model.getContometerIdent().equals("") || model.getContometerIdent().equals("-")) return false;
        else if(model.getInitialLecture().equals(" ")  || model.getInitialLecture() == null) return false;
        else if(model.getFinalLecture().equals(" ")  || model.getFinalLecture() == null) return false;
        else if(model.getPartialVolume().equals(" ") || model.getPartialVolume() == null) return false;
        else if(model.getInitialLectureRemaining().equals(" ") || model.getInitialLectureRemaining().equals("") || model.getInitialLectureRemaining() == null) return false;
        else if(model.getFinalLectureRemaining().equals(" ") ||model.getFinalLectureRemaining().equals("-")) return false;
        else if(model.getPartialVolumenRemaining().equals(" ") || model.getPartialVolumenRemaining().equals("-")) return false;
        else if(model.getTotalVolume().equals(" ") || model.getTotalVolume().equals("-")) return false;
        else return !model.getFinalReceptionHour().equals(" ") && !model.getFinalReceptionHour().equals("") && !model.getFinalReceptionHour().equals("-");
    }
    public static boolean checkValidCompartmentComptometer(CompartmentModel model){
        if(model.getInitialHourVerification()==null ||model.getInitialHourVerification().equals(" ") || model.getInitialHourVerification().equals("")) return false;
        else if(model.getValvBox().equals(" ") || model.getValvBox().equals("")|| model.getValvBox() == null) return false;                                  //Caja Valvula permite enviar guion
        else if(model.getValvCharge().equals(" ") || model.getValvCharge().equals("")|| model.getValvCharge() == null) return false;
        else if(model.getValvCharge_2().equals(" ") || model.getValvCharge_2().equals("")|| model.getValvCharge_2() == null) return false;                        //Valvula Descarga 2 permite enviar guion
        else if(model.getManhole().equals(" ") || model.getManhole().equals("") || model.getManhole() == null) return false;
        else if(model.getManhole_2().equals(" ") || model.getManhole_2().equals("") || model.getManhole_2() == null) return false;                              //Manhole 2 permite enviar guion

        else if(model.getManholeCoverState().equals(" ") || model.getManholeCoverState().equals("") || model.getManholeCoverState() == null) return false;
        else if(model.getNoSpotManhole().equals(" ") || model.getNoSpotManhole().equals("") || model.getNoSpotManhole() == null) return false;
        else if(model.getNoSpotPlatform().equals(" ")  || model.getNoSpotPlatform().equals("") || model.getNoSpotPlatform() == null) return false;
        else if(model.getValvChargeState().equals(" ") || model.getValvChargeState().equals("") || model.getValvChargeState() == null) return false;
        else if(model.getRecupValueVapeState().equals(" ") || model.getRecupValueVapeState().equals("") || model.getRecupValueVapeState() == null) return false;

        else if(model.getReceptionPoint().equals(" ")  || model.getReceptionPoint() == null) return false;
        else if(model.getContometerIdent().equals(" ") || model.getContometerIdent().equals("") || model.getContometerIdent().equals("-")) return false;
        else if(model.getInitialLecture().equals(" ")  || model.getInitialLecture() == null) return false;
        else if(model.getFinalLecture().equals(" ")  || model.getFinalLecture() == null) return false;
        else if(model.getPartialVolume().equals(" ") || model.getPartialVolume() == null) return false;
        else if(model.getInitialLectureRemaining().equals(" ") || model.getInitialLectureRemaining().equals("") || model.getInitialLectureRemaining() == null) return false;
        else if(model.getFinalLectureRemaining().equals(" ") ||model.getFinalLectureRemaining().equals("-")) return false;
        else if(model.getPartialVolumenRemaining().equals(" ") || model.getPartialVolumenRemaining().equals("-")) return false;
        else if(model.getTotalVolume().equals(" ") || model.getTotalVolume().equals("-")) return false;
        else return !model.getFinalReceptionHour().equals(" ") && !model.getFinalReceptionHour().equals("") && !model.getFinalReceptionHour().equals("-");
    }

    public static JSONObject convertModel(ShipmentModel shipmentModel,String state,String razon){
        JSONObject jsonObject = null;
        try {
            jsonObject= new JSONObject();
            jsonObject.put("id",shipmentModel.getId());
            jsonObject.put("number",shipmentModel.getShipmentNumber());
            if(razon.equals("")){
                razon="Sin Observaciones";
            }
            jsonObject.put("razon_reject",razon);
            jsonObject.put("state",state);
            return jsonObject;
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jsonObject;
    }

    public static JSONObject convertModel1(ShipmentModel shipmentModel,String state){
        JSONObject jsonObject = null;
        try {
            jsonObject= new JSONObject();
            jsonObject.put("id",shipmentModel.getId());
            jsonObject.put("number",shipmentModel.getShipmentNumber());
            jsonObject.put("state",state);
            return jsonObject;
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jsonObject;
    }

    public static String getLast30Date(){
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DATE, -30);
        Date nowMinus15 = c.getTime();
        String pattern = "yyyy-MM-dd";
        @SuppressLint("SimpleDateFormat") SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        return simpleDateFormat.format(nowMinus15) + "T00:00:00";
    }

    public static String getCurrentDate(){
        Calendar c = Calendar.getInstance();
        Date nowMinus15 = c.getTime();
        String pattern = "yyyy-MM-dd";
        @SuppressLint("SimpleDateFormat") SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        return simpleDateFormat.format(nowMinus15) + "T00:00:00";
    }

    public static String getFecha(){
        final Calendar calendario = Calendar.getInstance();
        int yy = calendario.get(Calendar.YEAR);
        int mm = calendario.get(Calendar.MONTH);
        int dd = calendario.get(Calendar.DAY_OF_MONTH);
        mm++;
        return  yy+"-"+mm+"-"+dd;
    }

    public static String getHora(){
        final Calendar calendario = Calendar.getInstance();
        int hora, minutos, segundos;
        hora = calendario.get(Calendar.HOUR_OF_DAY);
        minutos = calendario.get(Calendar.MINUTE);
        segundos = calendario.get(Calendar.SECOND);
        return  hora+":"+minutos+":"+segundos;
    }

    public static String transformNull2Number(String object){
        try {
            if(object.equals("null")){
                return "0";
            }
            return object;
        } catch (Exception e){
            return "0";
        }
    }
    public static boolean isNotOperationSMCV(String operationName){
        return !operationName.replace(" ", "").equalsIgnoreCase("CERROVERDE");
    }
}
