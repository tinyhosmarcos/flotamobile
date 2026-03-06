package global;

import android.app.Application;

public class data_global extends Application {
    public static String CADENA = "";// <=========== CADENA DE CONECCION
    public static String TOKEN = "";//  <=========== TOCKEN QUE RETORNA LA API
    public static String ENTORNO = "";//<=========== ENTORNO - STG, DEV O PRODUCCION
    public static String USUARIO = "";//<=========== NOMBRE DEL USUARIO
    public static String TIPO = "";//<============== TIPO DE USUARIO

    public static String COMPAÑIA = "";//<========== COMPAÑIA
    public static String OPERACION ="";//<========== EMPRESA

    /* ------------------------------------ ASIGNA LA CADENA DE CONECCIÓN -------------------------------------- */

    public static String getCADENA() { return CADENA; }
    public static void setCADENA(String CADENA){
        switch (CADENA)
        {
            case "dev_":  data_global.CADENA = "https://dev.unpaperwork.connecttix.net.pe/api/"; break;
            case "stg_":  data_global.CADENA = "https://stg.unpaperwork.connecttix.net.pe/api/"; break;
            default:  data_global.CADENA = "https://unpaperwork.connecttix.net.pe/api/"; break;
        }
    }

    /* ------------------------------- COLECCIÓN DE GET Y SET PARA LAS VARIABLES ------------------------------- */

    public static String getTOKEN() { return TOKEN; }
    public static void setTOKEN(String TOKEN) { data_global.TOKEN = TOKEN; }

    public static String getENTORNO() { return ENTORNO; }
    public static void setENTORNO(String ENTORNO) { data_global.ENTORNO = ENTORNO; }

    public static String getUSUARIO() { return USUARIO; }
    public static void setUSUARIO(String USUARIO) { data_global.USUARIO = USUARIO; }

    public static String getTIPO() { return TIPO; }
    public static void setTIPO(String TIPO){ data_global.TIPO = TIPO; }

    public static String getCOMPAÑIA() { return COMPAÑIA; }
    public static void setCOMPAÑIA(String COMPAÑIA) { data_global.COMPAÑIA = COMPAÑIA; }

    public static String getOPERACION() { return OPERACION; }
    public static void setOPERACION(String OPERACION) { data_global.OPERACION = OPERACION; }

}
