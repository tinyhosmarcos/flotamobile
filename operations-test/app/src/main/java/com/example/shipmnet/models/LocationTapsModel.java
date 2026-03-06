package com.example.shipmnet.models;

public class LocationTapsModel {
    private int id;
    private String name;
    private String latitud;
    private String longitud;
    private String operationName;

    public LocationTapsModel(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getOperationName() { return operationName; }

    public void setOperationName(String operationName) {
        this.operationName = operationName;
    }
}
