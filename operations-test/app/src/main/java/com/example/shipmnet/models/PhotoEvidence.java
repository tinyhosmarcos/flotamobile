package com.example.shipmnet.models;

import android.graphics.Bitmap;

import java.io.File;

public class PhotoEvidence {
    private Bitmap image;
    private String label;
    private String image_url;
    private String comment;
    private String document;
    private String gps_longitude;
    private String gps_latitude;
    private String datetime;

    public PhotoEvidence(Bitmap image, String label) {
        this.image = image;
        this.label = label;
    }

    public PhotoEvidence(Bitmap image, String label, String image_url, String comment, String document, String gps_longitude, String gps_latitude, String datetime) {
        this.image = image;
        this.label = label;
        this.image_url = image_url;
        this.comment = comment;
        this.document = document;
        this.gps_longitude = gps_longitude;
        this.gps_latitude = gps_latitude;
        this.datetime = datetime;
    }

    public Bitmap getImage() {
        return image;
    }

    public void setImage(Bitmap image) {
        this.image = image;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getGps_longitude() {
        return gps_longitude;
    }

    public void setGps_longitude(String gps_longitude) {
        this.gps_longitude = gps_longitude;
    }

    public String getGps_latitude() {
        return gps_latitude;
    }

    public void setGps_latitude(String gps_latitude) {
        this.gps_latitude = gps_latitude;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }
}
