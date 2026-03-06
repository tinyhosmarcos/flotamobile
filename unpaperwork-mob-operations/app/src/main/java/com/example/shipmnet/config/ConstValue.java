package com.example.shipmnet.config;

public class ConstValue {

    public static  boolean IS_PRODUCTION = true;
    public static String BASE_URL = "https://unpaperwork.petroperu.net.pe/api/";
    //public static String BASE_URL = "https://unpaperwork.dev.smartory.pe/api/";
    //public static String BASE_URL = "https://unpaperwork.qa.smartory.pe/api/";
    public static final String BASE_URL_SANDBOX = "https://unpaperwork.sandbox.smartory.pe/api/";
    public static final String BASE_URL_DEV = "https://unpaperwork.dev.smartory.pe/api/";
    public static final String BASE_URL_QA = "https://unpaperwork.qa.smartory.pe/api/";
    public static final String BASE_URL_PROD = "https://unpaperwork.petroperu.net.pe/api/";
    public static String BASE_URL_APPS = "https://dev.apps.unpaperwork.smartory.net.pe/boletas.apk";
    public static String JSON_LOGIN = "authentication/login/";
    public static String SHIPMENT_ORDER_ACTIVE = "shipments/shipment_documents/for_process/";
    public static String SHIPMENT_ORDER_DRAFT = "shipments/shipment_documents/in_programs/";
    public static String SHIPMENT_ORDER_PUT = "shipments/shipment_documents_mobile/";
    public static String SHIPMENT_ORDER = "shipments/shipment_documents/";
    public static String SHIPMENT_PRODUCT_COMPARTMENT = "shipments/shipment_documents_products_compartments/";
    public static String SHIPMENT_PHOTO = "shipments/shipment_documents_image/";
    public static String ORDER_PHOTO = "receipts/ballot_receipt_image/";
    public static String POST_ORDER = "receipts/ballot_receipt_mobile/";//
    public static String GET_ORDER = "receipts/ballot_receipt_mobile/";
    public static String POST_COMPARTMENT = "receipts/compartment_mobile/";
    public static String GET_LOCATION = "receipts/locations/";
    public static String PUT_ORDER = "receipts/ballot_receipt/";
    public static String GET_FREIGHT = "operations/operation-product-freight/";
    public static String GET_VARIATION = "operations/operation-product-variation/";
    public static String FIN_TAREA;
    public static String SHIPMENT_REJECT = "rejected";
    public static String SHIPMENT_ON_PROGRESS = "on_progress";
    public static String SHIPMENT_READY = "ready";
    public static String SHIPMENT_COMPLETED = "to_validate";
    public static String shipmentNumber;
    public static void setFinTarea(String finTarea) {
        FIN_TAREA = finTarea;
    }
    public static String getShipmentNumber() {
        return shipmentNumber;
    }
    public static String orderNumber;
    public static String getOrderNumber() {
        return orderNumber;
    }

}
