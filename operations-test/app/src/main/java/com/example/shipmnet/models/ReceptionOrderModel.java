package com.example.shipmnet.models;

import androidx.annotation.NonNull;

public class ReceptionOrderModel {

    /** Cabecera **/
    private int id;                 //auto
    private int idShipmetSql;       //el id con el que se guarda en el celular diferente del API
    private String ordernNumberApi; //pk en api

    /** Visible **/
    private String orderNumber;     //ya no viene
    private String receptionDate;   // desde movil
    private String transportCompany; //Shipment Company
    private String shipmentNumber;
    private String driver;
    private String scop;
    private String tractPlate;
    private String cisternPlate;
    private String producto;
    private String methodology;

    /*Weight Methodology*/
    private String tare_weight;
    private String gross_weight;
    private String net_weight;
    private String diff_net_weight;
    private String discharged_volume;
    private String discharged_volume_60;

    /** Por llenar **/
    private String productoId;
    private String id_location_tap; //id desde movil
    private String location_tap; //id desde movil
    private String comment;
    private String state;
    private String transport_unit_image;
    private String transport_unit_image_datetime;
    private String comptometer_image;
    private String comptometer_image_datetime;
    private String receipt_ballot_date;
    private String receipt_ballot_responsible_signature;
    private String responsible_signature_datetime;
    private String observation_approbation;
    private String latitude;
    private String longitude;
    private String cistern_waiting_shift;
    private String programming_cistern;
    private String water_test;
    private String multiload;
    private String physical;
    private String transaction_number;
    private String capacidaRestante;

    private String final_flag;

    /** Operacion**/
    private String reoperaciName;
    private int reoperaciPk;


    public ReceptionOrderModel(){}

    public ReceptionOrderModel(int id,
                               int idShipmetSql,
                               String ordernNumberApi,
                               String orderNumber,
                               String transportCompany,
                               String shipmentNumber,
                               String driver,
                               String scop,
                               String tractPlate,
                               String cisternPlate,
                               String producto,
                               String productoId,
                               String state,
                               String final_flag) {
        this.id = id;
        this.idShipmetSql = idShipmetSql;
        this.ordernNumberApi = ordernNumberApi;
        this.orderNumber = orderNumber;
        this.receptionDate = "";
        this.transportCompany = transportCompany;
        this.shipmentNumber = shipmentNumber;
        this.driver = driver;
        this.scop = scop;
        this.tractPlate = tractPlate;
        this.cisternPlate = cisternPlate;
        this.producto = producto;
        this.productoId = productoId;
        this.id_location_tap = "";
        this.location_tap = "";
        this.comment = "";
        this.state = state;
        this.transport_unit_image = "";
        this.transport_unit_image_datetime = "";
        this.comptometer_image = "";
        this.comptometer_image_datetime = "";
        this.receipt_ballot_date = "";
        this.receipt_ballot_responsible_signature = "";
        this.responsible_signature_datetime = "";
        this.observation_approbation = "";
        this.latitude = "";
        this.longitude = "";
        this.cistern_waiting_shift = "";
        this.programming_cistern = "";
        this.water_test = "";
        this.multiload = "";
        this.physical = "";
        this.transaction_number = "";
        this.capacidaRestante = "";
        this.final_flag = final_flag;
    }

    public String getMethodology() {
        return methodology;
    }

    public void setMethodology(String methodology) {
        this.methodology = methodology;
    }

    public String getTare_weight() {
        return tare_weight;
    }

    public void setTare_weight(String tare_weight) {
        this.tare_weight = tare_weight;
    }

    public String getGross_weight() {
        return gross_weight;
    }

    public void setGross_weight(String gross_weight) {
        this.gross_weight = gross_weight;
    }

    public String getNet_weight() {
        return net_weight;
    }

    public void setNet_weight(String net_weight) {
        this.net_weight = net_weight;
    }

    public String getDischarged_volume() {
        return discharged_volume;
    }

    public void setDischarged_volume(String discharged_volume) {
        this.discharged_volume = discharged_volume;
    }

    public String getDischarged_volume_60() {
        return discharged_volume_60;
    }

    public void setDischarged_volume_60(String discharged_volume_60) {
        this.discharged_volume_60 = discharged_volume_60;
    }

    public String getCapacidaRestante() {
        return capacidaRestante;
    }

    public void setCapacidaRestante(String capacidaRestante) {
        this.capacidaRestante = capacidaRestante;
    }

    public String getLocation_tap() {
        return location_tap;
    }

    public void setLocation_tap(String location_tap) {
        this.location_tap = location_tap;
    }


    public int getId() {
        return id;
    }

    public int getIdShipmetSql() {
        return idShipmetSql;
    }

    public void setIdShipmetSql(int idShipmetSql) {
        this.idShipmetSql = idShipmetSql;
    }

    public String getOrdernNumberApi() {
        return ordernNumberApi;
    }

    public void setOrdernNumberApi(String ordernNumberApi) {
        this.ordernNumberApi = ordernNumberApi;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getReceptionDate() {
        return receptionDate;
    }

    public void setReceptionDate(String receptionDate) {
        this.receptionDate = receptionDate;
    }

    public String getTransportCompany() {
        return transportCompany;
    }

    public void setTransportCompany(String transportCompany) {
        this.transportCompany = transportCompany;
    }

    public String getShipmentNumber() {
        return shipmentNumber;
    }

    public void setShipmentNumber(String shipmentNumber) {
        this.shipmentNumber = shipmentNumber;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getScop() {
        return scop;
    }

    public void setScop(String scop) {
        this.scop = scop;
    }

    public String getTractPlate() {
        return tractPlate;
    }

    public void setTractPlate(String tractPlate) {
        this.tractPlate = tractPlate;
    }

    public String getCisternPlate() {
        return cisternPlate;
    }

    public void setCisternPlate(String cisternPlate) {
        this.cisternPlate = cisternPlate;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getProductoId() {
        return productoId;
    }

    public void setProductoId(String productoId) {
        this.productoId = productoId;
    }

    public String getId_location_tap() {
        return id_location_tap;
    }

    public void setId_location_tap(String id_location_tap) {
        this.id_location_tap = id_location_tap;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getTransport_unit_image() {
        return transport_unit_image;
    }

    public void setTransport_unit_image(String transport_unit_image) {
        this.transport_unit_image = transport_unit_image;
    }

    public String getTransport_unit_image_datetime() {
        return transport_unit_image_datetime;
    }

    public void setTransport_unit_image_datetime(String transport_unit_image_datetime) {
        this.transport_unit_image_datetime = transport_unit_image_datetime;
    }

    public String getComptometer_image() {
        return comptometer_image;
    }

    public void setComptometer_image(String comptometer_image) {
        this.comptometer_image = comptometer_image;
    }

    public String getComptometer_image_datetime() {
        return comptometer_image_datetime;
    }

    public void setComptometer_image_datetime(String comptometer_image_datetime) {
        this.comptometer_image_datetime = comptometer_image_datetime;
    }

    public String getReceipt_ballot_date() {
        return receipt_ballot_date;
    }

    public void setReceipt_ballot_date(String receipt_ballot_date) {
        this.receipt_ballot_date = receipt_ballot_date;
    }

    public String getReceipt_ballot_responsible_signature() {
        return receipt_ballot_responsible_signature;
    }

    public void setReceipt_ballot_responsible_signature(String receipt_ballot_responsible_signature) {
        this.receipt_ballot_responsible_signature = receipt_ballot_responsible_signature;
    }

    public String getResponsible_signature_datetime() {
        return responsible_signature_datetime;
    }

    public void setResponsible_signature_datetime(String responsible_signature_datetime) {
        this.responsible_signature_datetime = responsible_signature_datetime;
    }

    public String getObservation_approbation() {
        return observation_approbation;
    }

    public void setObservation_approbation(String observation_approbation) {
        this.observation_approbation = observation_approbation;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getCistern_waiting_shift() {
        return cistern_waiting_shift;
    }

    public void setCistern_waiting_shift(String cistern_waiting_shift) {
        this.cistern_waiting_shift = cistern_waiting_shift;
    }

    public String getProgramming_cistern() {
        return programming_cistern;
    }

    public void setProgramming_cistern(String programming_cistern) {
        this.programming_cistern = programming_cistern;
    }

    public String getWater_test() {
        return water_test;
    }

    public void setWater_test(String water_test) {
        this.water_test = water_test;
    }

    public String getMultiload() {
        return multiload;
    }

    public void setMultiload(String multiload) {
        this.multiload = multiload;
    }

    public String getPhysical() {
        return physical;
    }

    public void setPhysical(String physical) {
        this.physical = physical;
    }

    public String getTransaction_number() {
        return transaction_number;
    }

    public void setTransaction_number(String transaction_number) {
        this.transaction_number = transaction_number;
    }

    public String getFinal_flag() {
        return final_flag;
    }

    public void setFinal_flag(String final_flag) {
        this.final_flag = final_flag;
    }


    public String getReoperaciName() {
        return reoperaciName;
    }

    public void setReoperaciName(String reoperaciName) {
        this.reoperaciName = reoperaciName;
    }

    public int getReoperaciPk() {
        return reoperaciPk;
    }

    public void setReoperaciPk(int reoperaciPk) {
        this.reoperaciPk = reoperaciPk;
    }

    @NonNull
    @Override
    public String toString() {
        return "ReceptionOrderModel{" +
                "id=" + id +
                ", idShipmetSql=" + idShipmetSql +
                ", ordernNumberApi='" + ordernNumberApi + '\'' +
                ", orderNumber='" + orderNumber + '\'' +
                ", receptionDate='" + receptionDate + '\'' +
                ", transportCompany='" + transportCompany + '\'' +
                ", shipmentNumber='" + shipmentNumber + '\'' +
                ", driver='" + driver + '\'' +
                ", scop='" + scop + '\'' +
                ", tractPlate='" + tractPlate + '\'' +
                ", cisternPlate='" + cisternPlate + '\'' +
                ", producto='" + producto + '\'' +
                ", methodology='" + methodology + '\'' +
                ", tare_weight='" + tare_weight + '\'' +
                ", gross_weight='" + gross_weight + '\'' +
                ", net_weight='" + net_weight + '\'' +
                ", diff_net_weight='" + diff_net_weight + '\'' +
                ", discharged_volume='" + discharged_volume + '\'' +
                ", discharged_volume_60='" + discharged_volume_60 + '\'' +
                ", productoId='" + productoId + '\'' +
                ", id_location_tap='" + id_location_tap + '\'' +
                ", location_tap='" + location_tap + '\'' +
                ", comment='" + comment + '\'' +
                ", state='" + state + '\'' +
                ", transport_unit_image_datetime='" + transport_unit_image_datetime + '\'' +
                ", comptometer_image_datetime='" + comptometer_image_datetime + '\'' +
                ", receipt_ballot_date='" + receipt_ballot_date + '\'' +
                ", receipt_ballot_responsible_signature='" + receipt_ballot_responsible_signature + '\'' +
                ", responsible_signature_datetime='" + responsible_signature_datetime + '\'' +
                ", observation_approbation='" + observation_approbation + '\'' +
                ", latitude='" + latitude + '\'' +
                ", longitude='" + longitude + '\'' +
                ", cistern_waiting_shift='" + cistern_waiting_shift + '\'' +
                ", programming_cistern='" + programming_cistern + '\'' +
                ", water_test='" + water_test + '\'' +
                ", multiload='" + multiload + '\'' +
                ", physical='" + physical + '\'' +
                ", transaction_number='" + transaction_number + '\'' +
                ", capacidaRestante='" + capacidaRestante + '\'' +
                ", final_flag='" + final_flag + '\'' +
                ", reoperaciName='" + reoperaciName + '\'' +
                ", reoperaciPk=" + reoperaciPk +
                '}';
    }
}
