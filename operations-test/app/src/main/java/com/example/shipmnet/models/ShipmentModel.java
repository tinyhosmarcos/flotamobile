package com.example.shipmnet.models;

import androidx.annotation.NonNull;

public class ShipmentModel {
    private int id_Sql;                     //id autogenerado en el Celular
    private int id;                         //es el pk en la api
    private String company;
    private String companyId;               //pk en api
    private String customer_company;
    private String customer_companyId;
    private String shipment_company;
    private String shipment_companyId;
    private String driver;
    private String driverId;
    private String route;
    private String routeId;
    private String tranport_unitId;
    private String plateCistern;
    private String plateTracto;
    private String quantityGalons;
    private String totalGalons;

    private int numCompartiments;
    private int cistern_compartiment;
    private String shipment_document_shipment_document_productsID;//id para enviar, es el pk
    private String products;
    private String shipmentNumber;
    private String shipment_document_date;
    private String charge_date;
    private String scop;
    private String state;
    private String capacidadActualizada; //seactualiza en local con compartimentos
    private String operacionName;
    private int operacionPk;

    private String methodology;
    private String api_weight;
    private String tare_weight;
    private String gross_weight;
    private String net_weight;
    private String diff_net_weight;
    private String charged_volume_60;
    private String send_server;

    public ShipmentModel(){}

    public String getSend_server() {
        return send_server;
    }

    public void setSend_server(String send_server) {
        this.send_server = send_server;
    }

    public String getCharged_volume_60() {
        return charged_volume_60;
    }

    public void setCharged_volume_60(String charged_volume_60) {
        this.charged_volume_60 = charged_volume_60;
    }

    public String getMethodology() {
        return methodology;
    }

    public void setMethodology(String methodology) {
        this.methodology = methodology;
    }

    public String getApi_weight() {
        return api_weight;
    }

    public void setApi_weight(String api_weight) {
        this.api_weight = api_weight;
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

    public String getDiff_net_weight() {
        return diff_net_weight;
    }

    public void setDiff_net_weight(String diff_net_weight) {
        this.diff_net_weight = diff_net_weight;
    }

    public int getId_Sql() {
        return id_Sql;
    }

    public void setId_Sql(int id_Sql) {
        this.id_Sql = id_Sql;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCistern_compartiment() {
        return cistern_compartiment;
    }

    public void setCistern_compartiment(int cistern_compartiment) {
        this.cistern_compartiment = cistern_compartiment;
    }

    public String getShipmentNumber() {
        return shipmentNumber;
    }

    public void setShipmentNumber(String shipmentNumber) {
        this.shipmentNumber = shipmentNumber;
    }

    public String getQuantityGalons() {
        return quantityGalons;
    }

    public void setQuantityGalons(String quantityGalons) {
        this.quantityGalons = quantityGalons;
    }

    public String getShipment_document_date() {
        return shipment_document_date;
    }

    public void setShipment_document_date(String shipment_document_date) {
        this.shipment_document_date = shipment_document_date;
    }

    public String getTotalGalons() {
        return totalGalons;
    }

    public void setTotalGalons(String totalGalons) {
        this.totalGalons = totalGalons;
    }

    public String getCharge_date() {
        return charge_date;
    }

    public void setCharge_date(String charge_date) {
        this.charge_date = charge_date;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getPlateCistern() {
        return plateCistern;
    }

    public void setPlateCistern(String plateCistern) {
        this.plateCistern = plateCistern;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getProducts() {
        return products;
    }

    public void setProducts(String products) {
        this.products = products;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCapacidadActualizada() {
        return capacidadActualizada;
    }

    public void setCapacidadActualizada(String capacidadActualizada) {
        this.capacidadActualizada = capacidadActualizada;
    }

    public String getScop() {
        return scop;
    }

    public void setScop(String scop) {
        this.scop = scop;
    }

    public String getPlateTracto() {
        return plateTracto;
    }

    public void setPlateTracto(String plateTracto) {
        this.plateTracto = plateTracto;
    }


    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getCustomer_company() {
        return customer_company;
    }

    public void setCustomer_company(String customer_company) {
        this.customer_company = customer_company;
    }

    public String getCustomer_companyId() {
        return customer_companyId;
    }

    public void setCustomer_companyId(String customer_companyId) {
        this.customer_companyId = customer_companyId;
    }

    public String getShipment_company() {
        return shipment_company;
    }

    public void setShipment_company(String shipment_company) {
        this.shipment_company = shipment_company;
    }

    public String getShipment_companyId() {
        return shipment_companyId;
    }

    public void setShipment_companyId(String shipment_companyId) {
        this.shipment_companyId = shipment_companyId;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getTranport_unitId() {
        return tranport_unitId;
    }

    public void setTranport_unitId(String tranport_unitId) {
        this.tranport_unitId = tranport_unitId;
    }

    public String getShipment_document_shipment_document_productsID() {
        return shipment_document_shipment_document_productsID;
    }

    public void setShipment_document_shipment_document_productsID(String shipment_document_shipment_document_productsID) {
        this.shipment_document_shipment_document_productsID = shipment_document_shipment_document_productsID;
    }

    public int getNumCompartiments() {
        return numCompartiments;
    }

    public void setNumCompartiments(int numCompartiments) {
        this.numCompartiments = numCompartiments;
    }

    public String getOperacionName() {
        return operacionName;
    }

    public void setOperacionName(String operacionName) {
        this.operacionName = operacionName;
    }

    public int getOperacionPk() {
        return operacionPk;
    }

    public void setOperacionPk(int operacionPk) {
        this.operacionPk = operacionPk;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getRouteId() {
        return routeId;
    }

    public void setRouteId(String routeId) {
        this.routeId = routeId;
    }

    @NonNull
    @Override
    public String toString() {
        return "ShipmentModel{" +
                "id_Sql=" + id_Sql +
                ", id=" + id +
                ", company='" + company + '\'' +
                ", companyId='" + companyId + '\'' +
                ", customer_company='" + customer_company + '\'' +
                ", customer_companyId='" + customer_companyId + '\'' +
                ", shipment_company='" + shipment_company + '\'' +
                ", shipment_companyId='" + shipment_companyId + '\'' +
                ", driver='" + driver + '\'' +
                ", driverId='" + driverId + '\'' +
                ", route='" + route + '\'' +
                ", routeId='" + routeId + '\'' +
                ", tranport_unitId='" + tranport_unitId + '\'' +
                ", plateCistern='" + plateCistern + '\'' +
                ", plateTracto='" + plateTracto + '\'' +
                ", quantityGalons='" + quantityGalons + '\'' +
                ", totalGalons='" + totalGalons + '\'' +
                ", numCompartiments=" + numCompartiments +
                ", cistern_compartiment=" + cistern_compartiment +
                ", shipment_document_shipment_document_productsID='" + shipment_document_shipment_document_productsID + '\'' +
                ", products='" + products + '\'' +
                ", shipmentNumber='" + shipmentNumber + '\'' +
                ", shipment_document_date='" + shipment_document_date + '\'' +
                ", charge_date='" + charge_date + '\'' +
                ", scop='" + scop + '\'' +
                ", state='" + state + '\'' +
                ", capacidadActualizada='" + capacidadActualizada + '\'' +
                ", operacionName='" + operacionName + '\'' +
                ", operacionPk=" + operacionPk +
                ", methodology='" + methodology + '\'' +
                ", api_weight='" + api_weight + '\'' +
                ", tare_weight='" + tare_weight + '\'' +
                ", gross_weight='" + gross_weight + '\'' +
                ", net_weight='" + net_weight + '\'' +
                ", diff_net_weight='" + diff_net_weight + '\'' +
                ", charged_volume_60='" + charged_volume_60 + '\'' +
                '}';
    }
}
