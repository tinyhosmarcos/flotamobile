package com.example.shipmnet.models;

public class FreightModel {

    private int freight_id;
    private String freight_product;
    private Double freight_price;
    private String freight_route;
    private String freight_operation;
    private String freight_carrier;
    private String freight_date_start;
    private String freight_date_end;

    public FreightModel(){}

    public FreightModel(int freight_id, String freight_product, Double freight_price, String freight_route, String freight_operation, String freight_carrier, String freight_date_start, String freight_date_end) {
        this.freight_id = freight_id;
        this.freight_product = freight_product;
        this.freight_price = freight_price;
        this.freight_route = freight_route;
        this.freight_operation = freight_operation;
        this.freight_carrier = freight_carrier;
        this.freight_date_start = freight_date_start;
        this.freight_date_end = freight_date_end;
    }

    public int getFreight_id() {
        return freight_id;
    }

    public void setFreight_id(int freight_id) {
        this.freight_id = freight_id;
    }

    public String getFreight_product() {
        return freight_product;
    }

    public void setFreight_product(String freight_product) {
        this.freight_product = freight_product;
    }

    public Double getFreight_price() {
        return freight_price;
    }

    public void setFreight_price(Double freight_price) {
        this.freight_price = freight_price;
    }

    public String getFreight_route() {
        return freight_route;
    }

    public void setFreight_route(String freight_route) {
        this.freight_route = freight_route;
    }

    public String getFreight_operation() {
        return freight_operation;
    }

    public void setFreight_operation(String freight_operation) {
        this.freight_operation = freight_operation;
    }

    public String getFreight_carrier() {
        return freight_carrier;
    }

    public void setFreight_carrier(String freight_carrier) {
        this.freight_carrier = freight_carrier;
    }

    public String getFreight_date_start() {
        return freight_date_start;
    }

    public void setFreight_date_start(String freight_date_start) {
        this.freight_date_start = freight_date_start;
    }

    public String getFreight_date_end() {
        return freight_date_end;
    }

    public void setFreight_date_end(String freight_date_end) {
        this.freight_date_end = freight_date_end;
    }
}
