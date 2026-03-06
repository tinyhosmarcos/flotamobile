package com.example.shipmnet.models;

public class VariationModel {
    private int variation_id;
    private String variation_product;
    private String variation_operation;
    private Double permissible_variation;
    private String variation_date_start;
    private String variation_date_end;

    public VariationModel() {
    }

    public VariationModel(int variation_id, String variation_product, String variation_operation, Double permissible_variation, String variation_date_start, String variation_date_end) {
        this.variation_id = variation_id;
        this.variation_product = variation_product;
        this.variation_operation = variation_operation;
        this.permissible_variation = permissible_variation;
        this.variation_date_start = variation_date_start;
        this.variation_date_end = variation_date_end;
    }

    public int getVariation_id() {
        return variation_id;
    }

    public void setVariation_id(int variation_id) {
        this.variation_id = variation_id;
    }

    public String getVariation_product() {
        return variation_product;
    }

    public void setVariation_product(String variation_product) {
        this.variation_product = variation_product;
    }

    public String getVariation_operation() {
        return variation_operation;
    }

    public void setVariation_operation(String variation_operation) {
        this.variation_operation = variation_operation;
    }

    public Double getPermissible_variation() {
        return permissible_variation;
    }

    public void setPermissible_variation(Double permissible_variation) {
        this.permissible_variation = permissible_variation;
    }

    public String getVariation_date_start() {
        return variation_date_start;
    }

    public void setVariation_date_start(String variation_date_start) {
        this.variation_date_start = variation_date_start;
    }

    public String getVariation_date_end() {
        return variation_date_end;
    }

    public void setVariation_date_end(String variation_date_end) {
        this.variation_date_end = variation_date_end;
    }
}
