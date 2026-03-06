package com.example.shipmnet.database;

import static android.provider.Settings.System.DATE_FORMAT;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.shipmnet.models.CompartmentModel;
import com.example.shipmnet.models.FreightModel;
import com.example.shipmnet.models.ImageModel;
import com.example.shipmnet.models.LocationTapsModel;
import com.example.shipmnet.models.ReceptionOrderModel;
import com.example.shipmnet.models.ShipmentModel;
import com.example.shipmnet.models.VariationModel;

import java.util.ArrayList;
import java.util.Objects;

public class SqliteClass {

    /*
    @TABLE_APP_OPERATIONS
    public static final String TABLE_APP_OPERATIONS = "app_operations";
    public static final String KEY_OPEID= "operation_id";
    public static final String KEY_OPEPK= "operation_pk";
    public static final String KEY_OPENAM= "operation_name";*/

    /* @TABLE_APP_USER */
    public static final String TABLE_APP_USER = "app_user";
    public static final String KEY_USEID = "au_user_id";
    public static final String KEY_USEFIRNAM = "au_user_fir_nam";
    public static final String KEY_USELASNAM = "au_user_las_nam";
    public static final String KEY_USEEMA = "au_user_ema";
    public static final String KEY_USEPASS = "au_user_pass";
    public static final String KEY_USEPHO = "au_user_pho";
    public static final String KEY_USEDNI = "au_user_dni";
    public static final String KEY_USESTA = "au_user_sta";

    /* @TABLE_APP_SHIPMENT */
    public static final String TABLE_APP_SHIPMENT = "app_shipment";
    public static final String KEY_SHIPIDID = "id";                 //este sera el idea autoinrementado
    public static final String KEY_SHIPID = "as_id";                // solo ser apara el id que vienne del sevidor. hay repiicione
    public static final String KEY_SHIPORI = "as_ori";              //company
    public static final String KEY_SHIPORIID = "as_ori_id";            //companyId
    public static final String KEY_SHIPCUSTCOMP = "as_custm_comp"; //CUSTOMER company
    public static final String KEY_SHIPCUSTCOMPID = "as_custm_comp_id"; //CUSTOMER company
    public static final String KEY_SHIPSHIPCOMP = "as_ship_comp";   //SHIPMENTcompany
    public static final String KEY_SHIPSHIPCOMPID = "as_ship_comp_id"; //SHIPMENTcompany
    public static final String KEY_SHIPDRI = "as_dri";              //driver
    public static final String KEY_SHIPDRIID = "as_dri_id";         //driver ID
    public static final String KEY_SHIPTRANSUNIT = "as_transp_unit";  //tranporty unity ID
    public static final String KEY_SHIPPLACIS = "as_pla";           //cisterna
    public static final String KEY_SHIPPLATRA = "as_pla_trac";      //tracto
    public static final String KEY_SHIPQUAGAL = "as_soc_rea";       //galones
    public static final String KEY_SHIPTOTGAL = "as_tot_rea";       //total_galones
    public static final String KEY_SHIPNUMCIS = "as_num_cistr";     //numero de cisternas
    public static final String KEY_SHIPDOCPRODID = "as_doc_prod_id"; // el id de produco, pueden venir mas de 2 pero se
    public static final String KEY_SHIPPROD = "as_arr";             // producto
    public static final String KEY_SHIPNUM = "as_num";              //numero guia
    public static final String KEY_SHIPEMIDAT = "as_emi_dat";       //fecha
    public static final String KEY_SHIPCHARDAT = "as_char_dat";       //fecha de descarga
    public static final String KEY_SHIPSCO = "as_sco";              //scop
    public static final String KEY_SHIPSTA = "as_sta";              //estado
    public static final String KEY_SHIPCAPACT = "as_capacidad_actualizada";
    public static final String KEY_COMCISTCOMP  = "cisternCompartiment";
    public static final String KEY_OPERACINAME  = "as_operaciname";
    public static final String KEY_OPERACIPK  = "as_operacipk";
    public static final String KEY_OPER_ROUTE_NAME  = "as_route_operaciname";
    public static final String KEY_OPER_ROUTE_PK  = "as_route_operacipk";
    public static final String KEY_SHIP_METHODOLOGY  = "as_methodology";
    public static final String KEY_SHIP_API  = "as_api_number";
    public static final String KEY_SHIP_TARA = "as_tara_number";
    public static final String KEY_SHIP_GROSS = "as_gross_weight_number";
    public static final String KEY_SHIP_NET = "as_net_weight_number";
    public static final String KEY_SHIP_DIFF_NET = "as_diff_net_weight_number";
    public static final String KEY_SHIP_CHARGE_VOLUME_60 = "as_volume_charge_60";
    public static final String KEY_SEND_SERVER = "as_send_server";
    /* @TABLE_APP_RECEPTION_ORDER */
    public static final String TABLE_APP_RECEPTION_ORDER = "app_reception_order";
    public static final String KEY_RECORDID = "aro_id";
    public static final String KEY_RECORDIDSHIPSQL = "aro_id_ship_sql";
    public static final String KEY_RECORDORDNUM = "aro_ord_num";
    public static final String KEY_RECORDORDNUMAPI = "aro_ord_num_api";
    public static final String KEY_RECORDRECDAT = "aro_rec_dat";
    public static final String KEY_RECORDTRACOM = "aro_tra_com";
    public static final String KEY_RECORDSHIPNUM = "aro_ship_num";
    public static final String KEY_RECORDDRI = "aro_dri";
    public static final String KEY_RECORDSCO = "aro_sco";
    public static final String KEY_RECORDTRAPLA = "aro_tra_pla";
    public static final String KEY_RECORDCISPLA = "aro_cis_pla";
    public static final String KEY_RECORDPROD = "aro_cis_prod";
    public static final String KEY_RECORDPRODID = "aro_cis_prod_id";

    public static final String KEY_RECORDLOCID = "aro_location_id";
    public static final String KEY_RECORDLOC = "aro_location";
    public static final String KEY_RECORDCOM = "aro_comment";
    public static final String KEY_RECORDSTA = "aro_state";
    public static final String KEY_RECORDTRAUNIIMA = "aro_transport_unit_image";
    public static final String KEY_RECORDTRAUNIIMADAT = "aro_transport_unit_image_datetime";
    public static final String KEY_RECORDCOMIMA = "aro_comptometer_image";
    public static final String KEY_RECORDCOMIMADAT = "aro_comptometer_image_datetime";
    public static final String KEY_RECORDRECBALDAT = "aro_receipt_ballot_date";
    public static final String KEY_RECORDRECBALRESSIG = "aro_receipt_ballot_responsible_signature";
    public static final String KEY_RECORDRESSIGDAT = "aro_responsible_signature_datetime";
    public static final String KEY_RECORDOBSAPP = "aro_observation_approbation";
    public static final String KEY_RECORDLATI = "aro_latitude"; // solo es de la foto de la unidad tiene que estar cerca a un punto de recepción
    public static final String KEY_RECORDLONG = "aro_longitude";// solo es de la foto de la unidad tiene que estar cerca a un punto de recepción
    public static final String KEY_RECORDCISWAISHI = "aro_cistern_waiting_shift";
    public static final String KEY_RECORDPROCIS = "aro_programming_cistern";
    public static final String KEY_RECORDWATTES = "aro_water_test";
    public static final String KEY_RECORDMUL = "aro_multiload";
    public static final String KEY_RECORDPHY = "aro_physical";
    public static final String KEY_RECORDTRANUM = "aro_transaction_number";
    public static final String KEY_RECORDCAPRES = "aro_capacidad_restante";
    public static final String KEY_RECORDFINFLA = "aro_final_flag";

    public static final String KEY_RECORD_METHODOLOGY = "aro_record_methodology";
    public static final String KEY_RECORD_TARE_WEIGHT = "aro_record_tare_weight";
    public static final String KEY_RECORD_GROSS_WEIGHT = "aro_record_gross_weight";
    public static final String KEY_RECORD_NET_WEIGHT = "aro_record_net_weight";
    public static final String KEY_RECORD_DISCHARGE_VOLUME = "aro_record_discharge_volume";
    public static final String KEY_RECORD_DISCHARGE_VOLUME_60 = "aro_record_discharge_volume_60";

    public static final String KEY_REOPERACINAME  = "as_reoperaciname";
    public static final String KEY_REOPERACIPK  = "as_reoperacipk";

    /* @TABLE_APP_COMPARTMENT */
    public static final String TABLE_APP_COMPARTMENT = "app_compartment";
    public static final String KEY_COMID  = "id";
    public static final String KEY_COMPK  = "pk";
    public static final String KEY_COMPRO  = "product";
    public static final String KEY_COMCAP  = "capacidad";
    public static final String KEY_COMORDNUM  = "orderNumber";
    public static final String KEY_COMPKSHIP  = "pkshipment";
    public static final String KEY_COMPKCOMP  = "pkcompartiment";
    public static final String KEY_COMNAM  = "name_compartiment";
    //Contometer
    public static final String KEY_COMRECPOI  = "receptionPoint";
    public static final String KEY_COMCONTIDE  = "contometerIdent";
    public static final String KEY_COMINILEC  = "initialLecture";
    public static final String KEY_COMFINLEC  = "finalLecture";
    public static final String KEY_COMPARVOL  = "partialVolume";
    public static final String KEY_COMINILECREM  = "initialLectureRemaining";
    public static final String KEY_COMFINLECREM  = "finalLectureRemaining";
    public static final String KEY_COMPARVOLREM  = "partialVolumenRemaining";
    public static final String KEY_COMTOTVOL  = "totalVolume";
    public static final String KEY_COM_TOTAL_VOL_60  = "totalVolume60";
    public static final String KEY_COMFINRECHOU  = "finalReceptionHour";
    public static final String KEY_COMRES  = "restante";
    //Precint
    public static final String KEY_COMINIHOUVER  = "initialHourVerification";
    public static final String KEY_COMVALBOX  = "valvBox";
    public static final String KEY_COMVALCHA  = "valvCharge";
    public static final String KEY_COMVALCHA2  = "valvCharge_2";
    public static final String KEY_COMMANHOLE  = "manhole";
    public static final String KEY_COMMANHOLE2  = "manhole_2";
    //Security Inspection
    public static final String KEY_COMMANCOVSTA  = "manholeCoverState";
    public static final String KEY_COMNOSPOMAN  = "noSpotManhole";
    public static final String KEY_COMNOSPOPLAT  = "noSpotPlatform";
    public static final String KEY_COMVALCHASTA  = "valvChargeState";
    public static final String KEY_COMRECVALVAPSTA  = "recupValueVapeState";


    /* @TABLE_APP_IMAGE*/
    public static final String TABLE_APP_IMAGE= "app_image";
    public static final String KEY_IMAID = "id";
    public static final String KEY_IMANAM = "name";
    public static final String KEY_IMAORDNUM = "orderNumber";
    public static final String KEY_IMASHIPNUM = "shipmentNumber";
    public static final String KEY_IMASTA = "state";
    public static final String KEY_IMATYP = "type";
    public static final String KEY_IMAOWN = "owner";

    public static final String KEY_IMA_LATITUDE = "img_latitude";
    public static final String KEY_IMA_LONGITUDE = "img_longitude";
    public static final String KEY_IMA_DATETIME = "img_datetime";
    public static final String KEY_IMA_LABEL = "img_label";
    public static final String KEY_IMA_URL = "img_url";
    public static final String KEY_IMA_COMMENT = "img_comment";

    /* @TABLE_APP_IMAGE*/
    public static final String TABLE_APP_LOCATION= "app_location";
    public static final String KEY_LOCID = "loc_id";
    public static final String KEY_LOCNAME = "loc_name";
    public static final String KEY_LOCLATI = "loc_lati";
    public static final String KEY_LOCLONGI = "loc_long";
    public static final String KEY_LOC_OPERATION = "loc_operation";
    public static final String KEY_LOC_ACTIVE = "loc_is_active";

    /* @TABLE_APP_FREIGHT*/
    public static final String TABLE_APP_FREIGHT = "app_freight";
    public static final String KEY_FREIGHT_ID = "freight_pk";
    public static final String KEY_FREIGHT_ID_API = "freight_id_api";
    public static final String KEY_FREIGHT_PRODUCT = "freight_product";
    public static final String KEY_FREIGHT_PRICE = "freight_price";
    public static final String KEY_FREIGHT_ROUTE = "freight_route";
    public static final String KEY_FREIGHT_OPERATION = "freight_operation";
    public static final String KEY_FREIGHT_CARRIER = "freight_carrier";
    public static final String KEY_FREIGHT_DATE_START = "freight_date_start";
    public static final String KEY_FREIGHT_DATE_END = "freight_date_end";

    /* @TABLE_APP_FREIGHT*/
    public static final String TABLE_APP_VARIATION = "app_variation";
    public static final String KEY_VARIATION_ID = "variation_pk";
    public static final String KEY_VARIATION_ID_API = "variation_id_api";
    public static final String KEY_VARIATION_PRODUCT = "variation_product";
    public static final String KEY_VARIATION_OPERATION = "variation_operation";
    public static final String KEY_VARIATION_PERMISSIBLE = "permissible_variation";
    public static final String KEY_VARIATION_DATE_START = "variation_date_start";
    public static final String KEY_VARIATION_DATE_END = "variation_date_end";

    public DatabaseHelper databasehelp;
    private static SqliteClass SqliteInstance = null;

    private SqliteClass(Context context) {
        databasehelp = new DatabaseHelper(context);
    }

    public static SqliteClass getInstance(Context context) {
        if (SqliteInstance == null) {
            SqliteInstance = new SqliteClass(context);
        }
        return SqliteInstance;
    }

    public class DatabaseHelper extends SQLiteOpenHelper {

        public Context context;
        private static final int DATABASE_VERSION = 1;
        private static final String DATABASE_NAME = "app_shipment.db";

        /* @SQL */
        public AppUserSql usersql;
        public AppShipmentSql shipmentSql;
        public AppReceptionOrder receptionOrderSql;
        public AppCompartmentSql compartmentSql;
        public AppImageSql imageSql;
        public AppLocationSql locationSql;
        public AppFreightSql freightSql;
        public AppVariationSql variationSql;

        public DatabaseHelper(Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
            this.context = context;
            usersql = new AppUserSql();
            shipmentSql = new AppShipmentSql();
            receptionOrderSql = new AppReceptionOrder();
            compartmentSql = new AppCompartmentSql();
            imageSql = new AppImageSql();
            locationSql = new AppLocationSql();
            freightSql = new AppFreightSql();
            variationSql = new AppVariationSql();
        }

        public void onCreate(SQLiteDatabase db) {

            /* @TABLE_USER */
            String CREATE_TABLE_USER = "CREATE TABLE " + TABLE_APP_USER + "("
                    + KEY_USEID + " INTEGER PRIMARY KEY AUTOINCREMENT," + KEY_USEFIRNAM + " TEXT,"
                    + KEY_USELASNAM + " TEXT,"  + KEY_USEEMA + " TEXT," +KEY_USEPASS + " TEXT,"
                    + KEY_USEPHO + " TEXT," + KEY_USEDNI + " TEXT,"  + KEY_USESTA+  " TEXT )";

            /* @TABLE_SHIPMENT */
            String CREATE_TABLE_SHIPMENT = "CREATE TABLE " + TABLE_APP_SHIPMENT + "("
                    + KEY_SHIPIDID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + KEY_SHIPID + " TEXT,"
                    + KEY_SHIPNUM + " TEXT,"
                    + KEY_SHIPQUAGAL + " TEXT,"
                    + KEY_SHIP_CHARGE_VOLUME_60 + " TEXT,"
                    + KEY_SHIPEMIDAT + " TEXT,"
                    + KEY_SHIPDRI + " TEXT,"
                    + KEY_SHIP_API + " NUMBER,"
                    + KEY_SHIP_TARA + " NUMBER,"
                    + KEY_SHIP_GROSS + " NUMBER,"
                    + KEY_SHIP_NET + " NUMBER,"
                    + KEY_SHIP_DIFF_NET + " NUMBER,"
                    + KEY_SHIP_METHODOLOGY + " TEXT,"
                    + KEY_OPER_ROUTE_NAME + " TEXT,"
                    + KEY_SEND_SERVER + " TEXT,"
                    + KEY_OPER_ROUTE_PK + " TEXT,"
                    + KEY_SHIPCUSTCOMP + " TEXT,"
                    + KEY_SHIPCUSTCOMPID + " TEXT,"
                    + KEY_SHIPSHIPCOMP + " TEXT,"
                    + KEY_SHIPSHIPCOMPID + " TEXT," + KEY_SHIPCHARDAT + " TEXT,"
                    + KEY_SHIPDRIID + " TEXT," + KEY_SHIPTRANSUNIT + " TEXT," + KEY_SHIPNUMCIS + " TEXT," + KEY_SHIPDOCPRODID + " TEXT,"
                    + KEY_SHIPPLACIS + " TEXT," + KEY_SHIPPLATRA + " TEXT," + KEY_SHIPORI + " TEXT," + KEY_SHIPORIID + " TEXT," + KEY_SHIPTOTGAL + " TEXT,"
                    + KEY_SHIPPROD + " TEXT,"+ KEY_SHIPSCO + " TEXT," + KEY_SHIPSTA + " TEXT," + KEY_SHIPCAPACT + " TEXT," + KEY_COMCISTCOMP + " TEXT,"
                    + KEY_OPERACINAME + " TEXT, " + KEY_OPERACIPK + " TEXT )";

            String CREATE_TABLE_RECEPTION_ORDER = "CREATE TABLE " + TABLE_APP_RECEPTION_ORDER + "("
                    + KEY_RECORDID + " INTEGER PRIMARY KEY AUTOINCREMENT," + KEY_RECORDIDSHIPSQL + " TEXT," + KEY_RECORDORDNUM + " TEXT," + KEY_RECORDORDNUMAPI + " TEXT,"
                    + KEY_RECORDRECDAT + " TEXT,"  + KEY_RECORDTRACOM + " TEXT," +KEY_RECORDSHIPNUM + " TEXT," + KEY_RECORDLOC + " TEXT,"
                    + KEY_RECORDDRI + " TEXT," + KEY_RECORDSCO + " TEXT," + KEY_RECORDTRAPLA + " TEXT,"
                    + KEY_RECORDLOCID + " TEXT," + KEY_RECORDCOM + " TEXT," + KEY_RECORDSTA + " TEXT," + KEY_RECORDTRAUNIIMA + " TEXT,"
                    + KEY_RECORDTRAUNIIMADAT + " TEXT," + KEY_RECORDCOMIMA + " TEXT," + KEY_RECORDCOMIMADAT + " TEXT,"
                    + KEY_RECORDRECBALDAT + " TEXT," + KEY_RECORDRECBALRESSIG + " TEXT," + KEY_RECORDRESSIGDAT + " TEXT,"
                    + KEY_RECORDOBSAPP + " TEXT," + KEY_RECORDLATI + " TEXT," + KEY_RECORDLONG + " TEXT,"
                    + KEY_RECORDCISWAISHI + " TEXT," + KEY_RECORDPROCIS + " TEXT," + KEY_RECORDWATTES + " TEXT,"
                    + KEY_RECORDMUL + " TEXT," +
                    KEY_RECORDPHY + " TEXT," +
                    KEY_RECORD_METHODOLOGY + " TEXT," +
                    KEY_RECORD_TARE_WEIGHT + " NUMBER," +
                    KEY_RECORD_GROSS_WEIGHT + " NUMBER," +
                    KEY_RECORD_NET_WEIGHT + " NUMBER," +
                    KEY_RECORD_DISCHARGE_VOLUME + " NUMBER," +
                    KEY_RECORD_DISCHARGE_VOLUME_60 + " NUMBER," +
                    KEY_RECORDTRANUM + " TEXT," + KEY_RECORDFINFLA + " TEXT,"
                    + KEY_RECORDCISPLA  + " TEXT," + KEY_RECORDPROD + " TEXT," + KEY_RECORDCAPRES + " TEXT," + KEY_RECORDPRODID+ " TEXT,"
                    + KEY_REOPERACINAME + " TEXT," + KEY_REOPERACIPK + " TEXT )";

            String CREATE_TABLE_COMPARTMENT = "CREATE TABLE " + TABLE_APP_COMPARTMENT + "("
                    + KEY_COMID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + KEY_COMPRO + " TEXT," + KEY_COMCAP + " TEXT," + KEY_COMORDNUM + " TEXT," + KEY_COMPK + " TEXT," + KEY_COMNAM + " TEXT," + KEY_COMRECPOI + " TEXT,"
                    + KEY_COMCONTIDE + " TEXT," +KEY_COMPKSHIP + " TEXT," + KEY_COMPKCOMP + " TEXT," + KEY_COMRES + " TEXT,"
                    + KEY_COMINILEC + " TEXT," + KEY_COMFINLEC + " TEXT," + KEY_COMPARVOL + " TEXT," + KEY_COMINILECREM + " TEXT,"
                    + KEY_COMFINLECREM + " TEXT," +
                    KEY_COMPARVOLREM + " TEXT," +
                    KEY_COM_TOTAL_VOL_60 + " TEXT," +
                    KEY_COMTOTVOL + " TEXT," + KEY_COMFINRECHOU + " TEXT,"
                    + KEY_COMINIHOUVER + " TEXT," + KEY_COMVALBOX + " TEXT," + KEY_COMVALCHA + " TEXT," + KEY_COMVALCHA2 + " TEXT,"
                    + KEY_COMMANHOLE + " TEXT," + KEY_COMMANHOLE2 + " TEXT," + KEY_COMMANCOVSTA + " TEXT," + KEY_COMNOSPOMAN + " TEXT,"
                    + KEY_COMNOSPOPLAT + " TEXT," + KEY_COMVALCHASTA + " TEXT," + KEY_COMRECVALVAPSTA + " TEXT )";

            String CREATE_TABLE_IMAGE = "CREATE TABLE " + TABLE_APP_IMAGE + "("
                    + KEY_IMAID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + KEY_IMANAM + " TEXT,"
                    + KEY_IMAORDNUM + " TEXT,"
                    + KEY_IMASHIPNUM + " TEXT,"
                    + KEY_IMASTA + " TEXT,"
                    + KEY_IMA_LATITUDE + " TEXT,"
                    + KEY_IMA_LONGITUDE + " TEXT,"
                    + KEY_IMA_DATETIME + " TEXT,"
                    + KEY_IMA_LABEL + " TEXT,"
                    + KEY_IMA_URL + " TEXT,"
                    + KEY_IMA_COMMENT + " TEXT,"
                    + KEY_IMATYP + " TEXT,"
                    + KEY_IMAOWN + " TEXT )";

            String CREATE_TABLE_LOCATION = "CREATE TABLE " + TABLE_APP_LOCATION + "("
                    + KEY_LOCID + " INTEGER PRIMARY KEY ,"
                    + KEY_LOCNAME + " TEXT,"
                    + KEY_LOCLATI +  " TEXT,"
                    + KEY_LOC_OPERATION +  " TEXT,"
                    + KEY_LOCLONGI + " TEXT )";

            String CREATE_TABLE_FREIGHT = "CREATE TABLE " + TABLE_APP_FREIGHT + "("
                    + KEY_FREIGHT_ID + " INTEGER PRIMARY KEY ,"
                    + KEY_FREIGHT_ID_API + " INTEGER ,"
                    + KEY_FREIGHT_PRICE + " NUMBER,"
                    + KEY_FREIGHT_CARRIER +  " TEXT,"
                    + KEY_FREIGHT_OPERATION +  " TEXT,"
                    + KEY_FREIGHT_ROUTE +  " TEXT,"
                    + KEY_FREIGHT_DATE_START +  " TEXT,"
                    + KEY_FREIGHT_DATE_END +  " TEXT,"
                    + KEY_FREIGHT_PRODUCT + " TEXT )";

            String CREATE_TABLE_VARIATION = "CREATE TABLE " + TABLE_APP_VARIATION + "("
                    + KEY_VARIATION_ID + " INTEGER PRIMARY KEY ,"
                    + KEY_VARIATION_ID_API + " INTEGER,"
                    + KEY_VARIATION_PERMISSIBLE + " NUMBER,"
                    + KEY_VARIATION_OPERATION +  " TEXT,"
                    + KEY_VARIATION_DATE_START +  " TEXT,"
                    + KEY_VARIATION_DATE_END +  " TEXT,"
                    + KEY_VARIATION_PRODUCT + " TEXT )";

            /* @EXECSQL_CREATE */
            db.execSQL(CREATE_TABLE_USER);
            db.execSQL(CREATE_TABLE_SHIPMENT);
            db.execSQL(CREATE_TABLE_RECEPTION_ORDER);
            db.execSQL(CREATE_TABLE_COMPARTMENT);
            db.execSQL(CREATE_TABLE_IMAGE);
            db.execSQL(CREATE_TABLE_LOCATION);
            db.execSQL(CREATE_TABLE_FREIGHT);
            db.execSQL(CREATE_TABLE_VARIATION);

        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            /* @EXECSQL_DROP */
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_USER);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_SHIPMENT);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_RECEPTION_ORDER);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_COMPARTMENT);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_IMAGE);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_LOCATION);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_FREIGHT);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_VARIATION);
            onCreate(db);
        }

        /*
        public boolean checkDataBase(){
            File dbFile = new File(context.getDatabasePath(DATABASE_NAME).toString());
            return dbFile.exists();
        }
        public void deleteDataBase(){
            context.deleteDatabase(DATABASE_NAME);
        }*/

        /* @CLASS_LOCATION_SQL */
        public class AppLocationSql{
            public AppLocationSql(){}

            public void deleteLocationTable(){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_LOCATION,null,null);
                //db.close();
            }

            public void addLocation(LocationTapsModel model){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(KEY_LOCID, model.getId());
                values.put(KEY_LOCNAME, model.getName());
                values.put(KEY_LOCLATI, model.getLatitud());
                values.put(KEY_LOCLONGI, model.getLongitud());
                values.put(KEY_LOC_OPERATION, model.getOperationName());
                db.insert(TABLE_APP_LOCATION, null, values);
                //db.close();
            }

            public ArrayList<LocationTapsModel> getAllLocations() {
                ArrayList<LocationTapsModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_LOCATION;
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        LocationTapsModel model = new LocationTapsModel();
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_LOCID)));
                        model.setName(cursor.getString(cursor.getColumnIndex(KEY_LOCNAME)));
                        model.setLatitud(cursor.getString(cursor.getColumnIndex(KEY_LOCLATI)));
                        model.setLongitud(cursor.getString(cursor.getColumnIndex(KEY_LOCLONGI)));
                        model.setOperationName(cursor.getString(cursor.getColumnIndex(KEY_LOC_OPERATION)));
                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

            public LocationTapsModel getLocation(String name) {
                LocationTapsModel model = new LocationTapsModel();
                String selectQuery = "SELECT * FROM " + TABLE_APP_LOCATION + " WHERE " + KEY_LOCNAME + " ='" + name + "'" ;
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    model.setId(cursor.getInt(cursor.getColumnIndex(KEY_LOCID)));
                    model.setName(cursor.getString(cursor.getColumnIndex(KEY_LOCNAME)));
                    model.setLatitud(cursor.getString(cursor.getColumnIndex(KEY_LOCLATI)));
                    model.setLongitud(cursor.getString(cursor.getColumnIndex(KEY_LOCLONGI)));
                    model.setOperationName(cursor.getString(cursor.getColumnIndex(KEY_LOC_OPERATION)));
                }
                cursor.close();
                //db.close();
                return model;
            }
        }

        /* @CLASS_USERSQL */
        public class AppUserSql {
            public AppUserSql() {	}
            public int getId(String sName, String sPassword) {
                int _id;
                SQLiteDatabase db = databasehelp.getReadableDatabase();
                Cursor cursor = db.query(TABLE_APP_USER, new String[] {KEY_USEID, KEY_USEFIRNAM, KEY_USELASNAM,
                                KEY_USEEMA, KEY_USEPASS, KEY_USEPHO, KEY_USEDNI, KEY_USESTA}, KEY_USEFIRNAM + "=?" + " and "+ KEY_USEPASS + "=?",
                        new String[] {sName, sPassword}, null, null, null, null);
                if (cursor != null){
                    cursor.moveToFirst();
                }
                _id = Objects.requireNonNull(cursor).getInt(0);
                //db.close();
                return _id;
            }
        }

        /* @CLASS_ESTABLISHMENT_SQL */
        public class AppShipmentSql {

            public AppShipmentSql() {}

            public void deleteShipmentTable(){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_SHIPMENT,null,null);
                //db.close();
            }

            public void addShipment(ShipmentModel model) {
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(KEY_SHIPID, model.getId());
                values.put(KEY_SHIPNUM, model.getShipmentNumber());
                values.put(KEY_SHIPQUAGAL, model.getQuantityGalons());
                values.put(KEY_SHIPTOTGAL, model.getTotalGalons());
                values.put(KEY_SHIPEMIDAT, model.getShipment_document_date());
                values.put(KEY_SHIPCHARDAT, model.getCharge_date());
                values.put(KEY_SHIPDRI, model.getDriver());
                values.put(KEY_SHIPPLACIS, model.getPlateCistern());
                values.put(KEY_SHIPPLATRA, model.getPlateTracto());
                values.put(KEY_OPERACINAME, model.getOperacionName());
                values.put(KEY_OPERACIPK, model.getOperacionPk());
                values.put(KEY_SHIPORI, model.getCompany());
                values.put(KEY_SHIPPROD, model.getProducts());
                values.put(KEY_SHIPSCO, model.getScop());
                values.put(KEY_SHIP_CHARGE_VOLUME_60, model.getCharged_volume_60());
                values.put(KEY_SHIP_METHODOLOGY, model.getMethodology());
                values.put(KEY_SHIP_API, model.getApi_weight());
                values.put(KEY_SHIP_TARA, model.getTare_weight());
                values.put(KEY_SHIP_GROSS, model.getGross_weight());
                values.put(KEY_SHIP_NET, model.getNet_weight());
                values.put(KEY_SHIP_DIFF_NET, model.getDiff_net_weight());
                values.put(KEY_SEND_SERVER, model.getSend_server());
                values.put(KEY_OPER_ROUTE_NAME, model.getRoute());
                values.put(KEY_OPER_ROUTE_PK, model.getRouteId());
                values.put(KEY_SHIPORIID, model.getCompanyId());
                values.put(KEY_SHIPCUSTCOMP, model.getCustomer_company());
                values.put(KEY_SHIPCUSTCOMPID, model.getCustomer_companyId());
                values.put(KEY_SHIPSHIPCOMP, model.getShipment_company());
                values.put(KEY_SHIPSHIPCOMPID, model.getShipment_companyId());
                values.put(KEY_SHIPDRIID, model.getDriverId());
                values.put(KEY_SHIPTRANSUNIT, model.getTranport_unitId());
                values.put(KEY_SHIPNUMCIS, model.getNumCompartiments());
                values.put(KEY_SHIPDOCPRODID, model.getShipment_document_shipment_document_productsID());
                values.put(KEY_SHIPSTA, model.getState());
                values.put(KEY_SHIPCAPACT, model.getCapacidadActualizada());
                values.put(KEY_COMCISTCOMP, model.getCistern_compartiment());
                db.insert(TABLE_APP_SHIPMENT, null, values);
            }

            public int getId(String shipmentNumber){
                int result=0;
                String selectQuery = "SELECT "+ KEY_SHIPID + " FROM " + TABLE_APP_SHIPMENT + " WHERE "+ KEY_SHIPNUM + " ='" + shipmentNumber + "'" ;
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    result = cursor.getInt((cursor.getColumnIndex(KEY_SHIPID)));
                }
                cursor.close();
                return result;
            }

            public void deleteShipment(int id){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_SHIPMENT , KEY_SHIPIDID + " = ?",
                        new String[] { String.valueOf(id) });
            }

            public ArrayList<ShipmentModel> getAllShipmentClean() {
                ArrayList<ShipmentModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_SHIPMENT + " WHERE " + KEY_SHIPSTA + "!='" + "draft" + "'"+ " AND "+ KEY_SHIPSTA+ "!='" + "draft_to_complete" + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ShipmentModel model = new ShipmentModel();
                        model.setId_Sql(cursor.getInt(cursor.getColumnIndex(KEY_SHIPIDID)));
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_SHIPID)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_SHIPNUM)));
                        model.setQuantityGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPQUAGAL)));
                        model.setTotalGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPTOTGAL)));
                        model.setShipment_document_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPEMIDAT)));
                        model.setCharge_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPCHARDAT)));
                        model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRI)));
                        model.setPlateCistern(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLACIS)));
                        model.setPlateTracto(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLATRA)));
                        model.setCompany(cursor.getString(cursor.getColumnIndex(KEY_SHIPORI)));
                        model.setProducts(cursor.getString(cursor.getColumnIndex(KEY_SHIPPROD)));
                        model.setScop(cursor.getString(cursor.getColumnIndex(KEY_SHIPSCO)));

                        model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_SHIP_METHODOLOGY)));
                        model.setApi_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_API)));
                        model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_TARA)));
                        model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_GROSS)));
                        model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_NET)));
                        model.setDiff_net_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_DIFF_NET)));
                        model.setCharged_volume_60(cursor.getString(cursor.getColumnIndex(KEY_SHIP_CHARGE_VOLUME_60)));

                        model.setSend_server(cursor.getString(cursor.getColumnIndex(KEY_SEND_SERVER)));

                        model.setRoute(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_NAME)));
                        model.setRouteId(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_PK)));
                        model.setCompanyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPORIID)));
                        model.setCustomer_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMP)));
                        model.setCustomer_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMPID)));
                        model.setShipment_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMP)));
                        model.setShipment_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMPID)));
                        model.setDriverId(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRIID)));
                        model.setTranport_unitId(cursor.getString(cursor.getColumnIndex(KEY_SHIPTRANSUNIT)));
                        model.setNumCompartiments(cursor.getInt(cursor.getColumnIndex(KEY_SHIPNUMCIS)));
                        model.setShipment_document_shipment_document_productsID(cursor.getString(cursor.getColumnIndex(KEY_SHIPDOCPRODID)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_SHIPSTA)));
                        model.setCapacidadActualizada(cursor.getString(cursor.getColumnIndex(KEY_SHIPCAPACT)));
                        model.setCistern_compartiment(cursor.getInt(cursor.getColumnIndex(KEY_COMCISTCOMP)));
                        model.setOperacionName(cursor.getString(cursor.getColumnIndex(KEY_OPERACINAME)));
                        model.setOperacionPk(cursor.getInt(cursor.getColumnIndex(KEY_OPERACIPK)));
                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

            public ArrayList<ShipmentModel> getAllShipmentSlope(){
                ArrayList<ShipmentModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_SHIPMENT + " WHERE " + KEY_SHIPSTA + "='" + "draft" + "' OR " + KEY_SHIPSTA + "= 'draft_to_complete"+ "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ShipmentModel model = new ShipmentModel();
                        model.setId_Sql(cursor.getInt(cursor.getColumnIndex(KEY_SHIPIDID)));
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_SHIPID)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_SHIPNUM)));
                        model.setQuantityGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPQUAGAL)));
                        model.setTotalGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPTOTGAL)));
                        model.setShipment_document_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPEMIDAT)));
                        model.setCharge_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPCHARDAT)));
                        model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRI)));
                        model.setPlateCistern(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLACIS)));
                        model.setPlateTracto(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLATRA)));
                        model.setCompany(cursor.getString(cursor.getColumnIndex(KEY_SHIPORI)));
                        model.setProducts(cursor.getString(cursor.getColumnIndex(KEY_SHIPPROD)));
                        model.setScop(cursor.getString(cursor.getColumnIndex(KEY_SHIPSCO)));

                        model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_SHIP_METHODOLOGY)));
                        model.setApi_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_API)));
                        model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_TARA)));
                        model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_GROSS)));
                        model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_NET)));
                        model.setDiff_net_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_DIFF_NET)));
                        model.setCharged_volume_60(cursor.getString(cursor.getColumnIndex(KEY_SHIP_CHARGE_VOLUME_60)));

                        model.setSend_server(cursor.getString(cursor.getColumnIndex(KEY_SEND_SERVER)));

                        model.setRoute(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_NAME)));
                        model.setRouteId(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_PK)));
                        model.setCompanyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPORIID)));
                        model.setCustomer_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMP)));
                        model.setCustomer_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMPID)));
                        model.setShipment_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMP)));
                        model.setShipment_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMPID)));
                        model.setDriverId(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRIID)));
                        model.setTranport_unitId(cursor.getString(cursor.getColumnIndex(KEY_SHIPTRANSUNIT)));
                        model.setNumCompartiments(cursor.getInt(cursor.getColumnIndex(KEY_SHIPNUMCIS)));
                        model.setShipment_document_shipment_document_productsID(cursor.getString(cursor.getColumnIndex(KEY_SHIPDOCPRODID)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_SHIPSTA)));
                        model.setCapacidadActualizada(cursor.getString(cursor.getColumnIndex(KEY_SHIPCAPACT)));
                        model.setCistern_compartiment(cursor.getInt(cursor.getColumnIndex(KEY_COMCISTCOMP)));
                        model.setOperacionName(cursor.getString(cursor.getColumnIndex(KEY_OPERACINAME)));
                        model.setOperacionPk(cursor.getInt(cursor.getColumnIndex(KEY_OPERACIPK)));
                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

            public ArrayList<ShipmentModel> getAllShipmentByState(String state){
                ArrayList<ShipmentModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_SHIPMENT + " WHERE " + KEY_SHIPSTA + "='" + state + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ShipmentModel model = new ShipmentModel();
                        model.setId_Sql(cursor.getInt(cursor.getColumnIndex(KEY_SHIPIDID)));
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_SHIPID)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_SHIPNUM)));
                        model.setQuantityGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPQUAGAL)));
                        model.setTotalGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPTOTGAL)));
                        model.setShipment_document_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPEMIDAT)));
                        model.setCharge_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPCHARDAT)));
                        model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRI)));
                        model.setPlateCistern(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLACIS)));
                        model.setPlateTracto(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLATRA)));
                        model.setCompany(cursor.getString(cursor.getColumnIndex(KEY_SHIPORI)));
                        model.setProducts(cursor.getString(cursor.getColumnIndex(KEY_SHIPPROD)));
                        model.setScop(cursor.getString(cursor.getColumnIndex(KEY_SHIPSCO)));

                        model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_SHIP_METHODOLOGY)));
                        model.setApi_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_API)));
                        model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_TARA)));
                        model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_GROSS)));
                        model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_NET)));
                        model.setDiff_net_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_DIFF_NET)));

                        model.setSend_server(cursor.getString(cursor.getColumnIndex(KEY_SEND_SERVER)));

                        model.setRoute(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_NAME)));
                        model.setRouteId(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_PK)));
                        model.setCompanyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPORIID)));
                        model.setCustomer_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMP)));
                        model.setCustomer_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMPID)));
                        model.setShipment_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMP)));
                        model.setShipment_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMPID)));
                        model.setDriverId(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRIID)));
                        model.setTranport_unitId(cursor.getString(cursor.getColumnIndex(KEY_SHIPTRANSUNIT)));
                        model.setNumCompartiments(cursor.getInt(cursor.getColumnIndex(KEY_SHIPNUMCIS)));
                        model.setShipment_document_shipment_document_productsID(cursor.getString(cursor.getColumnIndex(KEY_SHIPDOCPRODID)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_SHIPSTA)));
                        model.setCapacidadActualizada(cursor.getString(cursor.getColumnIndex(KEY_SHIPCAPACT)));
                        model.setCistern_compartiment(cursor.getInt(cursor.getColumnIndex(KEY_COMCISTCOMP)));
                        model.setOperacionName(cursor.getString(cursor.getColumnIndex(KEY_OPERACINAME)));
                        model.setOperacionPk(cursor.getInt(cursor.getColumnIndex(KEY_OPERACIPK)));
                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

            public ArrayList<ShipmentModel> getAllShipmentByType(String type){
                ArrayList<ShipmentModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_SHIPMENT + " WHERE " + KEY_SHIPSTA + "='" + type + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ShipmentModel model = new ShipmentModel();
                        model.setId_Sql(cursor.getInt(cursor.getColumnIndex(KEY_SHIPIDID)));
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_SHIPID)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_SHIPNUM)));
                        model.setQuantityGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPQUAGAL)));
                        model.setTotalGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPTOTGAL)));
                        model.setShipment_document_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPEMIDAT)));
                        model.setCharge_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPCHARDAT)));
                        model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRI)));
                        model.setPlateCistern(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLACIS)));
                        model.setPlateTracto(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLATRA)));
                        model.setCompany(cursor.getString(cursor.getColumnIndex(KEY_SHIPORI)));
                        model.setProducts(cursor.getString(cursor.getColumnIndex(KEY_SHIPPROD)));
                        model.setScop(cursor.getString(cursor.getColumnIndex(KEY_SHIPSCO)));

                        model.setSend_server(cursor.getString(cursor.getColumnIndex(KEY_SEND_SERVER)));

                        model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_SHIP_METHODOLOGY)));
                        model.setApi_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_API)));
                        model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_TARA)));
                        model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_GROSS)));
                        model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_NET)));
                        model.setDiff_net_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_DIFF_NET)));
                        model.setCharged_volume_60(cursor.getString(cursor.getColumnIndex(KEY_SHIP_CHARGE_VOLUME_60)));

                        model.setRoute(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_NAME)));
                        model.setRouteId(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_PK)));
                        model.setCompanyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPORIID)));
                        model.setCustomer_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMP)));
                        model.setCustomer_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMPID)));
                        model.setShipment_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMP)));
                        model.setShipment_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMPID)));
                        model.setDriverId(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRIID)));
                        model.setTranport_unitId(cursor.getString(cursor.getColumnIndex(KEY_SHIPTRANSUNIT)));
                        model.setNumCompartiments(cursor.getInt(cursor.getColumnIndex(KEY_SHIPNUMCIS)));
                        model.setShipment_document_shipment_document_productsID(cursor.getString(cursor.getColumnIndex(KEY_SHIPDOCPRODID)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_SHIPSTA)));
                        model.setCapacidadActualizada(cursor.getString(cursor.getColumnIndex(KEY_SHIPCAPACT)));
                        model.setCistern_compartiment(cursor.getInt(cursor.getColumnIndex(KEY_COMCISTCOMP)));
                        model.setOperacionName(cursor.getString(cursor.getColumnIndex(KEY_OPERACINAME)));
                        model.setOperacionPk(cursor.getInt(cursor.getColumnIndex(KEY_OPERACIPK)));
                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

            public String getState(String idsql) {
                String result = "";
                String selectQuery = "SELECT * FROM " + TABLE_APP_SHIPMENT +" WHERE "+ KEY_SHIPIDID + "='" + idsql + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    result = cursor.getString((cursor.getColumnIndex(KEY_SHIPSTA)));
                }
                cursor.close();
                return result;
            }

            public ArrayList<ShipmentModel> getAllShipmentsByParam(String param,String value) {
                ArrayList<ShipmentModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_SHIPMENT + " WHERE " + param + " ='" + value + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ShipmentModel model = new ShipmentModel();
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_SHIPID)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_SHIPNUM)));
                        model.setQuantityGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPQUAGAL)));
                        model.setTotalGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPTOTGAL)));
                        model.setShipment_document_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPEMIDAT)));
                        model.setCharge_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPCHARDAT)));
                        model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRI)));
                        model.setPlateCistern(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLACIS)));
                        model.setPlateTracto(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLATRA)));
                        model.setCompany(cursor.getString(cursor.getColumnIndex(KEY_SHIPORI)));
                        model.setProducts(cursor.getString(cursor.getColumnIndex(KEY_SHIPPROD)));
                        model.setScop(cursor.getString(cursor.getColumnIndex(KEY_SHIPSCO)));

                        model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_SHIP_METHODOLOGY)));
                        model.setApi_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_API)));
                        model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_TARA)));
                        model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_GROSS)));
                        model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_NET)));
                        model.setDiff_net_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_DIFF_NET)));
                        model.setCharged_volume_60(cursor.getString(cursor.getColumnIndex(KEY_SHIP_CHARGE_VOLUME_60)));

                        model.setSend_server(cursor.getString(cursor.getColumnIndex(KEY_SEND_SERVER)));

                        model.setRoute(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_NAME)));
                        model.setRouteId(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_PK)));
                        model.setCompanyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPORIID)));
                        model.setCustomer_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMP)));
                        model.setCustomer_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMPID)));
                        model.setShipment_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMP)));
                        model.setShipment_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMPID)));
                        model.setDriverId(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRIID)));
                        model.setTranport_unitId(cursor.getString(cursor.getColumnIndex(KEY_SHIPTRANSUNIT)));
                        model.setNumCompartiments(cursor.getInt(cursor.getColumnIndex(KEY_SHIPNUMCIS)));
                        model.setShipment_document_shipment_document_productsID(cursor.getString(cursor.getColumnIndex(KEY_SHIPDOCPRODID)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_SHIPSTA)));
                        model.setCapacidadActualizada(cursor.getString(cursor.getColumnIndex(KEY_SHIPCAPACT)));
                        model.setCistern_compartiment(cursor.getInt(cursor.getColumnIndex(KEY_COMCISTCOMP)));
                        model.setOperacionName(cursor.getString(cursor.getColumnIndex(KEY_OPERACINAME)));
                        model.setOperacionPk(cursor.getInt(cursor.getColumnIndex(KEY_OPERACIPK)));
                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

            public ShipmentModel getShipment(String shipmentNumber) {
                ShipmentModel model = new ShipmentModel();
                String selectQuery = "SELECT * FROM " + TABLE_APP_SHIPMENT +" WHERE "+ KEY_SHIPNUM + "='" + shipmentNumber + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    model.setId_Sql(cursor.getInt(cursor.getColumnIndex(KEY_SHIPIDID)));
                    model.setId(cursor.getInt(cursor.getColumnIndex(KEY_SHIPID)));
                    model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_SHIPNUM)));
                    model.setQuantityGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPQUAGAL)));
                    model.setTotalGalons(cursor.getString(cursor.getColumnIndex(KEY_SHIPTOTGAL)));
                    model.setShipment_document_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPEMIDAT)));
                    model.setCharge_date(cursor.getString(cursor.getColumnIndex(KEY_SHIPCHARDAT)));
                    model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRI)));
                    model.setPlateCistern(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLACIS)));
                    model.setPlateTracto(cursor.getString(cursor.getColumnIndex(KEY_SHIPPLATRA)));
                    model.setCompany(cursor.getString(cursor.getColumnIndex(KEY_SHIPORI)));
                    model.setProducts(cursor.getString(cursor.getColumnIndex(KEY_SHIPPROD)));
                    model.setScop(cursor.getString(cursor.getColumnIndex(KEY_SHIPSCO)));

                    model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_SHIP_METHODOLOGY)));
                    model.setApi_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_API)));
                    model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_TARA)));
                    model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_GROSS)));
                    model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_NET)));
                    model.setDiff_net_weight(cursor.getString(cursor.getColumnIndex(KEY_SHIP_DIFF_NET)));
                    model.setCharged_volume_60(cursor.getString(cursor.getColumnIndex(KEY_SHIP_CHARGE_VOLUME_60)));

                    model.setSend_server(cursor.getString(cursor.getColumnIndex(KEY_SEND_SERVER)));

                    model.setRoute(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_NAME)));
                    model.setRouteId(cursor.getString(cursor.getColumnIndex(KEY_OPER_ROUTE_PK)));
                    model.setCompanyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPORIID)));
                    model.setCustomer_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMP)));
                    model.setCustomer_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPCUSTCOMPID)));
                    model.setShipment_company(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMP)));
                    model.setShipment_companyId(cursor.getString(cursor.getColumnIndex(KEY_SHIPSHIPCOMPID)));
                    model.setDriverId(cursor.getString(cursor.getColumnIndex(KEY_SHIPDRIID)));
                    model.setTranport_unitId(cursor.getString(cursor.getColumnIndex(KEY_SHIPTRANSUNIT)));
                    model.setNumCompartiments(cursor.getInt(cursor.getColumnIndex(KEY_SHIPNUMCIS)));
                    model.setShipment_document_shipment_document_productsID(cursor.getString(cursor.getColumnIndex(KEY_SHIPDOCPRODID)));
                    model.setState(cursor.getString(cursor.getColumnIndex(KEY_SHIPSTA)));
                    model.setCapacidadActualizada(cursor.getString(cursor.getColumnIndex(KEY_SHIPCAPACT)));
                    model.setCistern_compartiment(cursor.getInt(cursor.getColumnIndex(KEY_COMCISTCOMP)));
                    model.setOperacionName(cursor.getString(cursor.getColumnIndex(KEY_OPERACINAME)));
                    model.setOperacionPk(cursor.getInt(cursor.getColumnIndex(KEY_OPERACIPK)));
                }
                cursor.close();
                //db.close();
                return model;
            }

            public void changeState(String idSql, String status) {
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(KEY_SHIPSTA, status);
                db.update(TABLE_APP_SHIPMENT, values, KEY_SHIPIDID + " = ?",new String[] { idSql });
            }

            public void updateValueShipment(String param, String value, String idSql){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values =new ContentValues();
                values.put(param,value);
                db.update(TABLE_APP_SHIPMENT, values, KEY_SHIPCAPACT+ " = ?",new String[] { idSql });
            }

            public void updateShipment(String param, String value, String idSql){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values =new ContentValues();
                values.put(param,value);
                db.update(TABLE_APP_SHIPMENT, values, KEY_SHIPIDID+ " = ?",new String[] { idSql });
                //db.close();
            }

            public void updateValueShipment(String param, Double value, String idSql){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values =new ContentValues();
                values.put(param,value);
                db.update(TABLE_APP_SHIPMENT, values, KEY_SHIPIDID + " = ?",new String[] { idSql });
                //db.close();
            }
        }

        /* @CLASS_RECEPTION_ORDER_SQL */
        public class AppReceptionOrder{
            public AppReceptionOrder(){}

            public void deleteReceptionOrderTable(){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_RECEPTION_ORDER,null,null);
                //db.close();
            }

            public void addReceptionOrder(ReceptionOrderModel model) {
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();

                //values.put(KEY_RECORDID, model.getId());
                values.put(KEY_RECORDIDSHIPSQL, model.getIdShipmetSql());
                values.put(KEY_RECORDORDNUM, model.getOrderNumber());
                values.put(KEY_RECORDORDNUMAPI, model.getOrdernNumberApi());
                values.put(KEY_REOPERACINAME, model.getReoperaciName());
                values.put(KEY_REOPERACIPK, model.getReoperaciPk());
                values.put(KEY_RECORDRECDAT, model.getReceptionDate());
                values.put(KEY_RECORDTRACOM, model.getTransportCompany());
                values.put(KEY_RECORDSHIPNUM, model.getShipmentNumber());
                values.put(KEY_RECORDDRI, model.getDriver());

                values.put(KEY_RECORD_METHODOLOGY, model.getMethodology());
                values.put(KEY_RECORD_TARE_WEIGHT, model.getTare_weight());
                values.put(KEY_RECORD_GROSS_WEIGHT, model.getGross_weight());
                values.put(KEY_RECORD_NET_WEIGHT, model.getNet_weight());
                values.put(KEY_RECORD_DISCHARGE_VOLUME, model.getDischarged_volume());
                values.put(KEY_RECORD_DISCHARGE_VOLUME_60, model.getDischarged_volume_60());

                values.put(KEY_RECORDSCO, model.getScop());
                values.put(KEY_RECORDTRAPLA, model.getTractPlate());
                values.put(KEY_RECORDCISPLA, model.getCisternPlate());
                values.put(KEY_RECORDPROD, model.getProducto());
                values.put(KEY_RECORDPRODID, model.getProductoId());
                values.put(KEY_RECORDLOCID, model.getId_location_tap());
                values.put(KEY_RECORDLOC, model.getLocation_tap());
                values.put(KEY_RECORDCOM, model.getComment());
                values.put(KEY_RECORDSTA, model.getState());
                values.put(KEY_RECORDTRAUNIIMA, model.getTransport_unit_image());
                values.put(KEY_RECORDTRAUNIIMADAT, model.getTransport_unit_image_datetime());
                values.put(KEY_RECORDCOMIMA, model.getComptometer_image());
                values.put(KEY_RECORDCOMIMADAT, model.getComptometer_image_datetime());
                values.put(KEY_RECORDRECBALDAT, model.getReceipt_ballot_date());
                values.put(KEY_RECORDRECBALRESSIG, model.getReceipt_ballot_responsible_signature());
                values.put(KEY_RECORDRESSIGDAT, model.getResponsible_signature_datetime());
                values.put(KEY_RECORDOBSAPP, model.getObservation_approbation());
                values.put(KEY_RECORDLATI, model.getLatitude());
                values.put(KEY_RECORDLONG, model.getLongitude());
                values.put(KEY_RECORDCISWAISHI, model.getCistern_waiting_shift());
                values.put(KEY_RECORDPROCIS, model.getProgramming_cistern());
                values.put(KEY_RECORDWATTES, model.getWater_test());
                values.put(KEY_RECORDMUL, model.getMultiload());
                values.put(KEY_RECORDPHY, model.getPhysical());
                values.put(KEY_RECORDTRANUM, model.getTransaction_number());
                values.put(KEY_RECORDCAPRES, model.getCapacidaRestante());
                values.put(KEY_RECORDFINFLA, model.getFinal_flag());
                db.insert(TABLE_APP_RECEPTION_ORDER, null, values);
                //db.close();
            }

            public void updateValueReceiptOrder(String param,String value, String orderNumber){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values =new ContentValues();
                values.put(param,value);
                db.update(TABLE_APP_RECEPTION_ORDER, values, KEY_RECORDORDNUM + " = ?",new String[] { orderNumber });
                //db.close();
            }

            public ReceptionOrderModel getReceptionOrder(String orderNumber) {
                ReceptionOrderModel model =  new ReceptionOrderModel();
                String selectQuery = "SELECT * FROM " + TABLE_APP_RECEPTION_ORDER + " WHERE "+ KEY_RECORDORDNUM + " ='" + orderNumber + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    model.setId(cursor.getInt(cursor.getColumnIndex(KEY_RECORDID)));
                    model.setIdShipmetSql(cursor.getInt(cursor.getColumnIndex(KEY_RECORDIDSHIPSQL)));
                    model.setOrderNumber(cursor.getString(cursor.getColumnIndex(KEY_RECORDORDNUM)));
                    model.setOrdernNumberApi(cursor.getString(cursor.getColumnIndex(KEY_RECORDORDNUMAPI)));
                    model.setReceptionDate(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECDAT)));
                    model.setTransportCompany(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRACOM)));
                    model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_RECORDSHIPNUM)));
                    model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_RECORDDRI)));
                    model.setScop(cursor.getString(cursor.getColumnIndex(KEY_RECORDSCO)));
                    model.setTractPlate(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAPLA)));
                    model.setCisternPlate(cursor.getString(cursor.getColumnIndex(KEY_RECORDCISPLA)));
                    model.setProducto(cursor.getString(cursor.getColumnIndex(KEY_RECORDPROD)));

                    model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_RECORD_METHODOLOGY)));
                    model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_TARE_WEIGHT)));
                    model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_GROSS_WEIGHT)));
                    model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_NET_WEIGHT)));
                    model.setDischarged_volume(cursor.getString(cursor.getColumnIndex(KEY_RECORD_DISCHARGE_VOLUME)));
                    model.setDischarged_volume_60(cursor.getString(cursor.getColumnIndex(KEY_RECORD_DISCHARGE_VOLUME_60)));

                    model.setProductoId(cursor.getString(cursor.getColumnIndex(KEY_RECORDPRODID)));
                    model.setId_location_tap(cursor.getString(cursor.getColumnIndex(KEY_RECORDLOCID)));
                    model.setLocation_tap(cursor.getString(cursor.getColumnIndex(KEY_RECORDLOC)));
                    model.setComment(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOM)));
                    model.setState(cursor.getString(cursor.getColumnIndex(KEY_RECORDSTA)));
                    model.setTransport_unit_image(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAUNIIMA)));
                    model.setTransport_unit_image_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAUNIIMADAT)));
                    model.setComptometer_image(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOMIMA)));
                    model.setComptometer_image_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOMIMADAT)));
                    model.setReceipt_ballot_date(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECBALDAT)));
                    model.setReceipt_ballot_responsible_signature(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECBALRESSIG)));
                    model.setResponsible_signature_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDRESSIGDAT)));
                    model.setObservation_approbation(cursor.getString(cursor.getColumnIndex(KEY_RECORDOBSAPP)));
                    model.setLatitude(cursor.getString(cursor.getColumnIndex(KEY_RECORDLATI)));
                    model.setLongitude(cursor.getString(cursor.getColumnIndex(KEY_RECORDLONG)));
                    model.setCistern_waiting_shift(cursor.getString(cursor.getColumnIndex(KEY_RECORDCISWAISHI)));
                    model.setProgramming_cistern(cursor.getString(cursor.getColumnIndex(KEY_RECORDPROCIS)));
                    model.setWater_test(cursor.getString(cursor.getColumnIndex(KEY_RECORDWATTES)));
                    model.setMultiload(cursor.getString(cursor.getColumnIndex(KEY_RECORDMUL)));
                    model.setPhysical(cursor.getString(cursor.getColumnIndex(KEY_RECORDPHY)));
                    model.setTransaction_number(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRANUM)));
                    model.setCapacidaRestante(cursor.getString(cursor.getColumnIndex(KEY_RECORDCAPRES)));
                    model.setFinal_flag(cursor.getString(cursor.getColumnIndex(KEY_RECORDFINFLA)));

                    model.setReoperaciName(cursor.getString(cursor.getColumnIndex(KEY_REOPERACINAME)));
                    model.setReoperaciPk(cursor.getInt(cursor.getColumnIndex(KEY_REOPERACIPK)));
                    //KEY_RECORDFINFLA

                }
                cursor.close();
                //db.close();
                return model;
            }

            public ArrayList<ReceptionOrderModel> getAllReceptionOrder() {
                ArrayList<ReceptionOrderModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_RECEPTION_ORDER;
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ReceptionOrderModel model = new ReceptionOrderModel();
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_RECORDID)));
                        model.setIdShipmetSql(cursor.getInt(cursor.getColumnIndex(KEY_RECORDIDSHIPSQL)));
                        model.setOrderNumber(cursor.getString(cursor.getColumnIndex(KEY_RECORDORDNUM)));
                        model.setOrdernNumberApi(cursor.getString(cursor.getColumnIndex(KEY_RECORDORDNUMAPI)));
                        model.setReceptionDate(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECDAT)));
                        model.setTransportCompany(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRACOM)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_RECORDSHIPNUM)));
                        model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_RECORDDRI)));
                        model.setScop(cursor.getString(cursor.getColumnIndex(KEY_RECORDSCO)));
                        model.setTractPlate(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAPLA)));
                        model.setCisternPlate(cursor.getString(cursor.getColumnIndex(KEY_RECORDCISPLA)));
                        model.setProducto(cursor.getString(cursor.getColumnIndex(KEY_RECORDPROD)));
                        model.setProductoId(cursor.getString(cursor.getColumnIndex(KEY_RECORDPRODID)));
                        model.setLocation_tap(cursor.getString(cursor.getColumnIndex(KEY_RECORDLOC)));
                        model.setId_location_tap(cursor.getString(cursor.getColumnIndex(KEY_RECORDLOCID)));

                        model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_RECORD_METHODOLOGY)));
                        model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_TARE_WEIGHT)));
                        model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_GROSS_WEIGHT)));
                        model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_NET_WEIGHT)));
                        model.setDischarged_volume(cursor.getString(cursor.getColumnIndex(KEY_RECORD_DISCHARGE_VOLUME)));
                        model.setDischarged_volume_60(cursor.getString(cursor.getColumnIndex(KEY_RECORD_DISCHARGE_VOLUME_60)));
                        model.setComment(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOM)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_RECORDSTA)));
                        model.setTransport_unit_image(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAUNIIMA)));
                        model.setTransport_unit_image_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAUNIIMADAT)));
                        model.setComptometer_image(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOMIMA)));
                        model.setComptometer_image_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOMIMADAT)));
                        model.setReceipt_ballot_date(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECBALDAT)));
                        model.setReceipt_ballot_responsible_signature(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECBALRESSIG)));
                        model.setResponsible_signature_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDRESSIGDAT)));
                        model.setObservation_approbation(cursor.getString(cursor.getColumnIndex(KEY_RECORDOBSAPP)));
                        model.setLatitude(cursor.getString(cursor.getColumnIndex(KEY_RECORDLATI)));
                        model.setLongitude(cursor.getString(cursor.getColumnIndex(KEY_RECORDLONG)));
                        model.setCistern_waiting_shift(cursor.getString(cursor.getColumnIndex(KEY_RECORDCISWAISHI)));
                        model.setProgramming_cistern(cursor.getString(cursor.getColumnIndex(KEY_RECORDPROCIS)));
                        model.setWater_test(cursor.getString(cursor.getColumnIndex(KEY_RECORDWATTES)));
                        model.setMultiload(cursor.getString(cursor.getColumnIndex(KEY_RECORDMUL)));
                        model.setPhysical(cursor.getString(cursor.getColumnIndex(KEY_RECORDPHY)));
                        model.setTransaction_number(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRANUM)));
                        model.setCapacidaRestante(cursor.getString(cursor.getColumnIndex(KEY_RECORDCAPRES)));
                        model.setFinal_flag(cursor.getString(cursor.getColumnIndex(KEY_RECORDFINFLA)));

                        model.setReoperaciName(cursor.getString(cursor.getColumnIndex(KEY_REOPERACINAME)));
                        model.setReoperaciPk(cursor.getInt(cursor.getColumnIndex(KEY_REOPERACIPK)));

                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

            public int getId(String OrderNumber, String shipmentNumber){
                int result=0;
                String selectQuery = "SELECT "+ KEY_RECORDID + " FROM " + TABLE_APP_RECEPTION_ORDER + " WHERE "+ KEY_RECORDORDNUM + " ='" + OrderNumber + "' AND " + KEY_RECORDSHIPNUM + " ='" + shipmentNumber + "'" ;
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    result = cursor.getInt((cursor.getColumnIndex(KEY_RECORDID)));
                }
                cursor.close();
                //db.close();
                return result;
            }

            public void deleteReceipt(int id){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_RECEPTION_ORDER , KEY_RECORDID + " = ?",
                        new String[] { String.valueOf(id) });
                //db.close();

            }

            public ArrayList<ReceptionOrderModel> getAllReceptionOrderByParam(String param,String value) {
                ArrayList<ReceptionOrderModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_RECEPTION_ORDER + " WHERE " + param + " ='" + value + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ReceptionOrderModel model = new ReceptionOrderModel();
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_RECORDID)));
                        model.setIdShipmetSql(cursor.getInt(cursor.getColumnIndex(KEY_RECORDIDSHIPSQL)));
                        model.setOrderNumber(cursor.getString(cursor.getColumnIndex(KEY_RECORDORDNUM)));
                        model.setReceptionDate(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECDAT)));
                        model.setTransportCompany(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRACOM)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_RECORDSHIPNUM)));
                        model.setDriver(cursor.getString(cursor.getColumnIndex(KEY_RECORDDRI)));
                        model.setScop(cursor.getString(cursor.getColumnIndex(KEY_RECORDSCO)));
                        model.setTractPlate(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAPLA)));
                        model.setCisternPlate(cursor.getString(cursor.getColumnIndex(KEY_RECORDCISPLA)));
                        model.setProducto(cursor.getString(cursor.getColumnIndex(KEY_RECORDPROD)));
                        model.setProductoId(cursor.getString(cursor.getColumnIndex(KEY_RECORDPRODID)));

                        model.setMethodology(cursor.getString(cursor.getColumnIndex(KEY_RECORD_METHODOLOGY)));
                        model.setTare_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_TARE_WEIGHT)));
                        model.setGross_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_GROSS_WEIGHT)));
                        model.setNet_weight(cursor.getString(cursor.getColumnIndex(KEY_RECORD_NET_WEIGHT)));
                        model.setDischarged_volume(cursor.getString(cursor.getColumnIndex(KEY_RECORD_DISCHARGE_VOLUME)));
                        model.setDischarged_volume_60(cursor.getString(cursor.getColumnIndex(KEY_RECORD_DISCHARGE_VOLUME_60)));
                        model.setLocation_tap(cursor.getString(cursor.getColumnIndex(KEY_RECORDLOC)));
                        model.setId_location_tap(cursor.getString(cursor.getColumnIndex(KEY_RECORDLOCID)));
                        model.setComment(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOM)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_RECORDSTA)));
                        model.setTransport_unit_image(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAUNIIMA)));
                        model.setTransport_unit_image_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRAUNIIMADAT)));
                        model.setComptometer_image(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOMIMA)));
                        model.setComptometer_image_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDCOMIMADAT)));
                        model.setReceipt_ballot_date(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECBALDAT)));
                        model.setReceipt_ballot_responsible_signature(cursor.getString(cursor.getColumnIndex(KEY_RECORDRECBALRESSIG)));
                        model.setResponsible_signature_datetime(cursor.getString(cursor.getColumnIndex(KEY_RECORDRESSIGDAT)));
                        model.setObservation_approbation(cursor.getString(cursor.getColumnIndex(KEY_RECORDOBSAPP)));
                        model.setLatitude(cursor.getString(cursor.getColumnIndex(KEY_RECORDLATI)));
                        model.setLongitude(cursor.getString(cursor.getColumnIndex(KEY_RECORDLONG)));
                        model.setCistern_waiting_shift(cursor.getString(cursor.getColumnIndex(KEY_RECORDCISWAISHI)));
                        model.setProgramming_cistern(cursor.getString(cursor.getColumnIndex(KEY_RECORDPROCIS)));
                        model.setWater_test(cursor.getString(cursor.getColumnIndex(KEY_RECORDWATTES)));
                        model.setMultiload(cursor.getString(cursor.getColumnIndex(KEY_RECORDMUL)));
                        model.setPhysical(cursor.getString(cursor.getColumnIndex(KEY_RECORDPHY)));
                        model.setTransaction_number(cursor.getString(cursor.getColumnIndex(KEY_RECORDTRANUM)));
                        model.setCapacidaRestante(cursor.getString(cursor.getColumnIndex(KEY_RECORDCAPRES)));
                        model.setFinal_flag(cursor.getString(cursor.getColumnIndex(KEY_RECORDFINFLA)));

                        model.setReoperaciName(cursor.getString(cursor.getColumnIndex(KEY_REOPERACINAME)));
                        model.setReoperaciPk(cursor.getInt(cursor.getColumnIndex(KEY_REOPERACIPK)));

                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

        }

        /* @CLASS_COMPARTMENT_SQL */
        public class AppCompartmentSql{
            public AppCompartmentSql(){}

            public void deleteCompartmentTable(){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_COMPARTMENT,null,null);
                //db.close();
            }

            public void addCompartment(CompartmentModel model) {
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(KEY_COMPK , model.getPk());

                values.put(KEY_COMCAP , model.getCapacidad());
                values.put(KEY_COMPRO , model.getProduct());
                values.put(KEY_COMORDNUM , model.getOrderNumber());
                values.put(KEY_COMPKSHIP , model.getPkShipment());
                values.put(KEY_COMPKCOMP , model.getPkCisternCompartme());
                values.put(KEY_COMNAM , model.getName());
                values.put(KEY_COMRECPOI , model.getReceptionPoint());
                values.put(KEY_COMCONTIDE , model.getContometerIdent());
                values.put(KEY_COMINILEC , model.getInitialLecture());
                values.put(KEY_COMFINLEC , model.getFinalLecture());
                values.put(KEY_COMPARVOL , model.getPartialVolume());
                values.put(KEY_COMRES , model.getRestante());

                values.put(KEY_COMINILECREM , model.getInitialLectureRemaining());
                values.put(KEY_COMFINLECREM , model.getFinalLectureRemaining());
                values.put(KEY_COMPARVOLREM , model.getPartialVolumenRemaining());
                values.put(KEY_COMTOTVOL , model.getTotalVolume());
                values.put(KEY_COM_TOTAL_VOL_60 , model.getTotalVolume60());

                values.put(KEY_COMFINRECHOU , model.getFinalReceptionHour());
                values.put(KEY_COMINIHOUVER , model.getInitialHourVerification());
                values.put(KEY_COMVALBOX , model.getValvBox());
                values.put(KEY_COMVALCHA , model.getValvCharge());
                values.put(KEY_COMVALCHA2 , model.getValvCharge_2());
                values.put(KEY_COMMANHOLE , model.getManhole());
                values.put(KEY_COMMANHOLE2 , model.getManhole_2());
                values.put(KEY_COMMANCOVSTA , model.getManholeCoverState());
                values.put(KEY_COMNOSPOMAN , model.getNoSpotManhole());
                values.put(KEY_COMNOSPOPLAT , model.getNoSpotPlatform());
                values.put(KEY_COMVALCHASTA , model.getValvChargeState());
                values.put(KEY_COMRECVALVAPSTA , model.getRecupValueVapeState());
                db.insert(TABLE_APP_COMPARTMENT, null, values);
                //db.close();
            }

            public ArrayList<CompartmentModel> getAllCompartmentsByOrderNumber(String orderNumber) {
                ArrayList<CompartmentModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_COMPARTMENT + " WHERE " + KEY_COMORDNUM + " = '" +orderNumber + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        CompartmentModel model = new CompartmentModel();
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_COMID)));
                        model.setPk(cursor.getInt(cursor.getColumnIndex(KEY_COMPK)));
                        model.setCapacidad(cursor.getString(cursor.getColumnIndex( KEY_COMCAP )));
                        model.setProduct(cursor.getString(cursor.getColumnIndex( KEY_COMPRO )));
                        model.setOrderNumber(cursor.getString(cursor.getColumnIndex( KEY_COMORDNUM )));
                        model.setName(cursor.getString(cursor.getColumnIndex( KEY_COMNAM )));
                        model.setPkShipment(cursor.getString(cursor.getColumnIndex( KEY_COMPKSHIP )));
                        model.setPkCisternCompartme(cursor.getString(cursor.getColumnIndex( KEY_COMPKCOMP )));
                        model.setReceptionPoint(cursor.getString(cursor.getColumnIndex( KEY_COMRECPOI )));
                        model.setContometerIdent(cursor.getString(cursor.getColumnIndex( KEY_COMCONTIDE )));
                        model.setInitialLecture(cursor.getString(cursor.getColumnIndex( KEY_COMINILEC )));
                        model.setFinalLecture(cursor.getString(cursor.getColumnIndex( KEY_COMFINLEC )));
                        model.setPartialVolume(cursor.getString(cursor.getColumnIndex( KEY_COMPARVOL )));
                        model.setRestante(cursor.getString(cursor.getColumnIndex( KEY_COMRES )));
                        model.setTotalVolume60(cursor.getString(cursor.getColumnIndex(KEY_COM_TOTAL_VOL_60)));
                        model.setInitialLectureRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMINILECREM )));
                        model.setFinalLectureRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMFINLECREM )));
                        model.setPartialVolumenRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMPARVOLREM )));
                        model.setTotalVolume(cursor.getString(cursor.getColumnIndex( KEY_COMTOTVOL )));
                        model.setFinalReceptionHour(cursor.getString(cursor.getColumnIndex( KEY_COMFINRECHOU )));
                        model.setInitialHourVerification(cursor.getString(cursor.getColumnIndex( KEY_COMINIHOUVER )));
                        model.setValvBox(cursor.getString(cursor.getColumnIndex( KEY_COMVALBOX )));
                        model.setValvCharge(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHA )));
                        model.setValvCharge_2(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHA2 )));
                        model.setManhole(cursor.getString(cursor.getColumnIndex( KEY_COMMANHOLE )));
                        model.setManhole_2(cursor.getString(cursor.getColumnIndex( KEY_COMMANHOLE2 )));
                        model.setManholeCoverState(cursor.getString(cursor.getColumnIndex( KEY_COMMANCOVSTA )));
                        model.setNoSpotManhole(cursor.getString(cursor.getColumnIndex( KEY_COMNOSPOMAN )));
                        model.setNoSpotPlatform(cursor.getString(cursor.getColumnIndex( KEY_COMNOSPOPLAT )));
                        model.setValvChargeState(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHASTA )));
                        model.setRecupValueVapeState(cursor.getString(cursor.getColumnIndex( KEY_COMRECVALVAPSTA)));

                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

            public void deleteCopartiment(String pk){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_COMPARTMENT , KEY_COMPK + " = ?",
                        new String[] { String.valueOf(pk) });
                //db.close();

            }

            public CompartmentModel getCompartmentByPk(String pk) {
                CompartmentModel model = new CompartmentModel();
                String selectQuery = "SELECT * FROM " + TABLE_APP_COMPARTMENT + " WHERE " + KEY_COMPK + " = '" + pk + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    model.setId(cursor.getInt(cursor.getColumnIndex(KEY_COMID)));
                    model.setPk(cursor.getInt(cursor.getColumnIndex(KEY_COMPK)));
                    model.setCapacidad(cursor.getString(cursor.getColumnIndex( KEY_COMCAP )));
                    model.setProduct(cursor.getString(cursor.getColumnIndex( KEY_COMPRO )));
                    model.setOrderNumber(cursor.getString(cursor.getColumnIndex( KEY_COMORDNUM )));
                    model.setName(cursor.getString(cursor.getColumnIndex( KEY_COMNAM )));
                    model.setPkShipment(cursor.getString(cursor.getColumnIndex( KEY_COMPKSHIP )));
                    model.setPkCisternCompartme(cursor.getString(cursor.getColumnIndex( KEY_COMPKCOMP )));
                    model.setReceptionPoint(cursor.getString(cursor.getColumnIndex( KEY_COMRECPOI )));
                    model.setContometerIdent(cursor.getString(cursor.getColumnIndex( KEY_COMCONTIDE )));
                    model.setInitialLecture(cursor.getString(cursor.getColumnIndex( KEY_COMINILEC )));
                    model.setFinalLecture(cursor.getString(cursor.getColumnIndex( KEY_COMFINLEC )));
                    model.setPartialVolume(cursor.getString(cursor.getColumnIndex( KEY_COMPARVOL )));
                    model.setRestante(cursor.getString(cursor.getColumnIndex( KEY_COMRES )));

                    model.setTotalVolume60(cursor.getString(cursor.getColumnIndex(KEY_COM_TOTAL_VOL_60)));
                    model.setInitialLectureRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMINILECREM )));
                    model.setFinalLectureRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMFINLECREM )));
                    model.setPartialVolumenRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMPARVOLREM )));
                    model.setTotalVolume(cursor.getString(cursor.getColumnIndex( KEY_COMTOTVOL )));
                    model.setFinalReceptionHour(cursor.getString(cursor.getColumnIndex( KEY_COMFINRECHOU )));
                    model.setInitialHourVerification(cursor.getString(cursor.getColumnIndex( KEY_COMINIHOUVER )));
                    model.setValvBox(cursor.getString(cursor.getColumnIndex( KEY_COMVALBOX )));
                    model.setValvCharge(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHA )));
                    model.setValvCharge_2(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHA2 )));
                    model.setManhole(cursor.getString(cursor.getColumnIndex( KEY_COMMANHOLE )));
                    model.setManhole_2(cursor.getString(cursor.getColumnIndex( KEY_COMMANHOLE2 )));
                    model.setManholeCoverState(cursor.getString(cursor.getColumnIndex( KEY_COMMANCOVSTA )));
                    model.setNoSpotManhole(cursor.getString(cursor.getColumnIndex( KEY_COMNOSPOMAN )));
                    model.setNoSpotPlatform(cursor.getString(cursor.getColumnIndex( KEY_COMNOSPOPLAT )));
                    model.setValvChargeState(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHASTA )));
                    model.setRecupValueVapeState(cursor.getString(cursor.getColumnIndex( KEY_COMRECVALVAPSTA )));
                }
                cursor.close();
                //db.close();
                return model;
            }

            public void updateValueCompartiment(String param,String value, String pkCompartiento){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values =new ContentValues();
                values.put(param,value);
                db.update(TABLE_APP_COMPARTMENT, values, KEY_COMPK+ " = ?",new String[] { pkCompartiento });
                //db.close();
            }

            public void updateOnlyOrderCompartiment(String OrderNumber, String pk) {
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(KEY_COMORDNUM , OrderNumber);
                db.update(TABLE_APP_COMPARTMENT, values, KEY_COMPK + " = ?",new String[] { pk });

                //db.close();
            }

            public ArrayList<CompartmentModel> getAllCompartmentsByPkShipment(String pkShipment) {
                ArrayList<CompartmentModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_COMPARTMENT + " WHERE " + KEY_COMPKSHIP + " = '" +pkShipment + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        CompartmentModel model = new CompartmentModel();
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_COMID)));
                        model.setPk(cursor.getInt(cursor.getColumnIndex(KEY_COMPK)));
                        model.setCapacidad(cursor.getString(cursor.getColumnIndex( KEY_COMCAP )));
                        model.setProduct(cursor.getString(cursor.getColumnIndex( KEY_COMPRO )));
                        model.setOrderNumber(cursor.getString(cursor.getColumnIndex( KEY_COMORDNUM )));
                        model.setName(cursor.getString(cursor.getColumnIndex( KEY_COMNAM )));
                        model.setPkShipment(cursor.getString(cursor.getColumnIndex( KEY_COMPKSHIP )));
                        model.setPkCisternCompartme(cursor.getString(cursor.getColumnIndex( KEY_COMPKCOMP )));
                        model.setReceptionPoint(cursor.getString(cursor.getColumnIndex( KEY_COMRECPOI )));
                        model.setContometerIdent(cursor.getString(cursor.getColumnIndex( KEY_COMCONTIDE )));
                        model.setInitialLecture(cursor.getString(cursor.getColumnIndex( KEY_COMINILEC )));
                        model.setFinalLecture(cursor.getString(cursor.getColumnIndex( KEY_COMFINLEC )));
                        model.setPartialVolume(cursor.getString(cursor.getColumnIndex( KEY_COMPARVOL )));
                        model.setRestante(cursor.getString(cursor.getColumnIndex( KEY_COMRES )));

                        model.setTotalVolume60(cursor.getString(cursor.getColumnIndex(KEY_COM_TOTAL_VOL_60)));
                        model.setInitialLectureRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMINILECREM )));
                        model.setFinalLectureRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMFINLECREM )));
                        model.setPartialVolumenRemaining(cursor.getString(cursor.getColumnIndex( KEY_COMPARVOLREM )));
                        model.setTotalVolume(cursor.getString(cursor.getColumnIndex( KEY_COMTOTVOL )));
                        model.setFinalReceptionHour(cursor.getString(cursor.getColumnIndex( KEY_COMFINRECHOU )));
                        model.setInitialHourVerification(cursor.getString(cursor.getColumnIndex( KEY_COMINIHOUVER )));
                        model.setValvBox(cursor.getString(cursor.getColumnIndex( KEY_COMVALBOX )));
                        model.setValvCharge(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHA )));
                        model.setValvCharge_2(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHA2 )));
                        model.setManhole(cursor.getString(cursor.getColumnIndex( KEY_COMMANHOLE )));
                        model.setManhole_2(cursor.getString(cursor.getColumnIndex( KEY_COMMANHOLE2 )));
                        model.setManholeCoverState(cursor.getString(cursor.getColumnIndex( KEY_COMMANCOVSTA )));
                        model.setNoSpotManhole(cursor.getString(cursor.getColumnIndex( KEY_COMNOSPOMAN )));
                        model.setNoSpotPlatform(cursor.getString(cursor.getColumnIndex( KEY_COMNOSPOPLAT )));
                        model.setValvChargeState(cursor.getString(cursor.getColumnIndex( KEY_COMVALCHASTA )));
                        model.setRecupValueVapeState(cursor.getString(cursor.getColumnIndex( KEY_COMRECVALVAPSTA )));

                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                //db.close();
                return models;
            }

        }

        /* @CLASS_IMAGE_SQL */
        public class AppImageSql{
            public AppImageSql() {}

            public void deleteImageTable(){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_IMAGE,null,null);
                //db.close();
            }

            public void addImage(ImageModel model) {
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();
                //values.put(KEY_IMAID, model.getId());
                values.put(KEY_IMANAM, model.getName());
                values.put(KEY_IMAORDNUM, model.getOrderNumber());
                values.put(KEY_IMASHIPNUM, model.getShipmentNumber());
                values.put(KEY_IMASTA, model.getState());
                values.put(KEY_IMATYP, model.getType());
                values.put(KEY_IMAOWN, model.getOwner());

                values.put(KEY_IMA_LATITUDE, model.getGps_latitude());
                values.put(KEY_IMA_LONGITUDE, model.getGps_longitude());
                values.put(KEY_IMA_DATETIME, model.getDatetime());
                values.put(KEY_IMA_LABEL, model.getLabel());
                values.put(KEY_IMA_URL, model.getImage_url());
                values.put(KEY_IMA_COMMENT, model.getComment());
                db.insert(TABLE_APP_IMAGE, null, values);
                //db.close();
            }

            public void deleteImage(String orderNumber){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_IMAGE , KEY_IMAORDNUM + " = ?",
                        new String[] { String.valueOf(orderNumber) });
                //db.close();

            }

            /** Devuelve las 3 imagenes de una orden de recepecion generada **/
            public ArrayList<ImageModel> getImagesByOrderNumber(String orderNumber){
                ArrayList<ImageModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_IMAGE + " WHERE " + KEY_IMAORDNUM + "='" + orderNumber + "'" ;
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ImageModel model = new ImageModel();
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_IMAID)));
                        model.setName(cursor.getString(cursor.getColumnIndex(KEY_IMANAM)));
                        model.setOrderNumber(cursor.getString(cursor.getColumnIndex(KEY_IMAORDNUM)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_IMASHIPNUM)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_IMASTA)));
                        model.setType(cursor.getString(cursor.getColumnIndex(KEY_IMATYP)));
                        model.setOwner(cursor.getString(cursor.getColumnIndex(KEY_IMAOWN)));

                        model.setGps_latitude(cursor.getString(cursor.getColumnIndex(KEY_IMA_LATITUDE)));
                        model.setGps_longitude(cursor.getString(cursor.getColumnIndex(KEY_IMA_LONGITUDE)));
                        model.setDatetime(cursor.getString(cursor.getColumnIndex(KEY_IMA_DATETIME)));
                        model.setLabel(cursor.getString(cursor.getColumnIndex(KEY_IMA_LABEL)));
                        model.setImage_url(cursor.getString(cursor.getColumnIndex(KEY_IMA_URL)));
                        model.setComment(cursor.getString(cursor.getColumnIndex(KEY_IMA_COMMENT)));

                        models.add(model);
                    } while (cursor.moveToNext());
                }
                cursor.close();
                //db.close();
                return models;
            }


            public ArrayList<ImageModel> getImagesByField(String value, String param){
                ArrayList<ImageModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_IMAGE + " WHERE " + param + "='" + value + "'" ;
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        ImageModel model = new ImageModel();
                        model.setId(cursor.getInt(cursor.getColumnIndex(KEY_IMAID)));
                        model.setName(cursor.getString(cursor.getColumnIndex(KEY_IMANAM)));
                        model.setOrderNumber(cursor.getString(cursor.getColumnIndex(KEY_IMAORDNUM)));
                        model.setShipmentNumber(cursor.getString(cursor.getColumnIndex(KEY_IMASHIPNUM)));
                        model.setState(cursor.getString(cursor.getColumnIndex(KEY_IMASTA)));
                        model.setType(cursor.getString(cursor.getColumnIndex(KEY_IMATYP)));
                        model.setOwner(cursor.getString(cursor.getColumnIndex(KEY_IMAOWN)));

                        model.setGps_latitude(cursor.getString(cursor.getColumnIndex(KEY_IMA_LATITUDE)));
                        model.setGps_longitude(cursor.getString(cursor.getColumnIndex(KEY_IMA_LONGITUDE)));
                        model.setDatetime(cursor.getString(cursor.getColumnIndex(KEY_IMA_DATETIME)));
                        model.setLabel(cursor.getString(cursor.getColumnIndex(KEY_IMA_LABEL)));
                        model.setImage_url(cursor.getString(cursor.getColumnIndex(KEY_IMA_URL)));
                        model.setComment(cursor.getString(cursor.getColumnIndex(KEY_IMA_COMMENT)));

                        models.add(model);
                    } while (cursor.moveToNext());
                }
                cursor.close();
                //db.close();
                return models;
            }

            public boolean checkIfExistsPhoto(String orderNumber, String type){
                int result;
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor mCount= db.rawQuery("SELECT COUNT(*) FROM " + TABLE_APP_IMAGE + " WHERE " + KEY_IMAORDNUM +"='" + orderNumber + "' AND " + KEY_IMATYP + "='"+type+"'",null);
                mCount.moveToFirst();
                result= mCount.getInt(0);
                mCount.close();
                //db.close();
                return result > 0;
            }

            public String getImagePath(String shipmentNumber,String type) {
                String result = "";
                String selectQuery = "SELECT * FROM " + TABLE_APP_IMAGE +" WHERE "+ KEY_IMAORDNUM + "='" + shipmentNumber + "' AND " + KEY_IMATYP + "='"+type+"'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    result = cursor.getString((cursor.getColumnIndex(KEY_IMANAM)));
                }
                cursor.close();
                //db.close();
                return result;
            }
        }

        public class AppFreightSql{

            public AppFreightSql(){}

            public void deleteFreightTable(){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_FREIGHT,null,null);
            }

            public void addFreight(FreightModel model) {
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(KEY_FREIGHT_ID_API , model.getFreight_id());
                values.put(KEY_FREIGHT_OPERATION , model.getFreight_operation());
                values.put(KEY_FREIGHT_CARRIER , model.getFreight_carrier());
                values.put(KEY_FREIGHT_PRICE , model.getFreight_price());
                values.put(KEY_FREIGHT_PRODUCT , model.getFreight_product());
                values.put(KEY_FREIGHT_ROUTE , model.getFreight_route());
                values.put(KEY_FREIGHT_DATE_END , model.getFreight_date_end());
                values.put(KEY_FREIGHT_DATE_START , model.getFreight_date_start());
                db.insert(TABLE_APP_FREIGHT, null, values);
            }

            public ArrayList<FreightModel> getFreightActive(
                    String dateDocument, String operation, String route, String product, String carrier
            ) {
                ArrayList<FreightModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_FREIGHT + " WHERE " +
                        KEY_FREIGHT_OPERATION + " = '" +operation + "'" + " AND " +
                        KEY_FREIGHT_CARRIER + " = '" +carrier + "'" + " AND " +
                        KEY_FREIGHT_PRODUCT + " = '" +product + "'" + " AND " +
                        KEY_FREIGHT_ROUTE + " = '" +route + "'" + " AND " +
                        KEY_FREIGHT_DATE_START + " <= '" +dateDocument + "'" + " AND " +
                        KEY_FREIGHT_DATE_END + " >= '" +dateDocument + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        FreightModel model = new FreightModel();
                        model.setFreight_id(cursor.getInt(cursor.getColumnIndex(KEY_FREIGHT_ID_API)));
                        model.setFreight_price(cursor.getDouble(cursor.getColumnIndex(KEY_FREIGHT_PRICE)));
                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                return models;
            }

        }

        public class AppVariationSql{

            public AppVariationSql(){}

            public void deleteVariationTable(){
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                db.delete(TABLE_APP_VARIATION,null,null);
            }

            public void addVariation(VariationModel model) {
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                ContentValues values = new ContentValues();
                values.put(KEY_VARIATION_ID_API , model.getVariation_id());
                values.put(KEY_VARIATION_OPERATION , model.getVariation_operation());
                values.put(KEY_VARIATION_PRODUCT , model.getVariation_product());
                values.put(KEY_VARIATION_PERMISSIBLE , model.getPermissible_variation());
                values.put(KEY_VARIATION_DATE_END , model.getVariation_date_end());
                values.put(KEY_VARIATION_DATE_START , model.getVariation_date_start());
                db.insert(TABLE_APP_VARIATION, null, values);
            }

            public ArrayList<VariationModel> getVariationActive(
                    String dateDocument, String operation, String product
            ) {
                ArrayList<VariationModel> models = new ArrayList<>();
                String selectQuery = "SELECT * FROM " + TABLE_APP_VARIATION + " WHERE " +
                        KEY_VARIATION_OPERATION + " = '" +operation + "'" + " AND " +
                        KEY_VARIATION_PRODUCT + " = '" +product + "'" + " AND " +
                        KEY_VARIATION_DATE_START + " <= '" +dateDocument + "'" + " AND " +
                        KEY_VARIATION_DATE_END + " >= '" +dateDocument + "'";
                SQLiteDatabase db = databasehelp.getWritableDatabase();
                Cursor cursor = db.rawQuery(selectQuery, null);
                if (cursor.moveToFirst()) {
                    do{
                        VariationModel model = new VariationModel();
                        model.setVariation_id(cursor.getInt(cursor.getColumnIndex(KEY_VARIATION_ID_API)));
                        model.setPermissible_variation(cursor.getDouble(cursor.getColumnIndex(KEY_VARIATION_PERMISSIBLE)));
                        models.add(model);
                    } while (cursor.moveToNext());

                }
                cursor.close();
                return models;
            }
        }
    }
}