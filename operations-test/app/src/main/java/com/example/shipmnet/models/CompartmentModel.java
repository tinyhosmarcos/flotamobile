package com.example.shipmnet.models;

public class CompartmentModel {

    private int pk;
    private String name;

    private int id;
    private String product;
    private String orderNumber;
    private String pkShipment;
    private String pkCisternCompartme;
    private String capacidad;


    //Contometer PART
    private String receptionPoint;
    private String contometerIdent;
    private String initialLecture;
    private String finalLecture;
    private String partialVolume;
    private String initialLectureRemaining;
    private String finalLectureRemaining;
    private String partialVolumenRemaining;
    private String totalVolume;
    private String totalVolume60;
    private String finalReceptionHour;
    private String restante;

    //Precint PART
    private String initialHourVerification;
    private String valvBox;
    private String valvCharge;
    private String valvCharge_2;
    private String manhole;
    private String manhole_2;

    //Security Inspection PART
    private String manholeCoverState;
    private String noSpotManhole;
    private String noSpotPlatform;
    private String valvChargeState;
    private String recupValueVapeState;

    public CompartmentModel(){}

    public CompartmentModel(int pk,
                            String name,
                            String capacidad,
                            String orderNumber,
                            String pkShipment,
                            String pkCisternCompartment,
                            String partialVolume ) {
        this.pk = pk;
        this.name = name;
        this.id = 0; // BD - ID
        this.capacidad = capacidad;
        this.orderNumber = orderNumber;
        this.pkShipment = pkShipment;
        this.pkCisternCompartme = pkCisternCompartment;
        this.receptionPoint = "";
        this.contometerIdent = "";
        this.initialLecture = "";
        this.finalLecture = "";
        this.partialVolume = partialVolume;
        this.initialLectureRemaining = "";
        this.finalLectureRemaining = "";
        this.partialVolumenRemaining = "";
        this.totalVolume = "";
        this.finalReceptionHour = "";
        this.initialHourVerification = "";
        this.valvBox = "";
        this.valvCharge = "";
        this.valvCharge_2 = "";
        this.manhole = "";
        this.manhole_2 = "";
        this.manholeCoverState = "";
        this.noSpotManhole = "";
        this.noSpotPlatform = "";
        this.valvChargeState = "";
        this.recupValueVapeState = "";
        this.totalVolume60 = "";
    }

    public String getTotalVolume60() {
        return totalVolume60;
    }

    public void setTotalVolume60(String totalVolume60) {
        this.totalVolume60 = totalVolume60;
    }

    public String getRestante() {
        return restante;
    }

    public void setRestante(String restante) {
        this.restante = restante;
    }

    public String getPkCisternCompartme() {
        return pkCisternCompartme;
    }

    public void setPkCisternCompartme(String pkCisternCompartme) {
        this.pkCisternCompartme = pkCisternCompartme;
    }

    public int getPk() {
        return pk;
    }

    public void setPk(int pk) {
        this.pk = pk;
    }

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

    public String getPkShipment() {
        return pkShipment;
    }

    public void setPkShipment(String pkShipment) {
        this.pkShipment = pkShipment;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getReceptionPoint() {
        return receptionPoint;
    }

    public void setReceptionPoint(String receptionPoint) {
        this.receptionPoint = receptionPoint;
    }

    public String getContometerIdent() {
        return contometerIdent;
    }

    public void setContometerIdent(String contometerIdent) {
        this.contometerIdent = contometerIdent;
    }

    public String getInitialLecture() {
        return initialLecture;
    }

    public void setInitialLecture(String initialLecture) {
        this.initialLecture = initialLecture;
    }

    public String getFinalLecture() {
        return finalLecture;
    }

    public void setFinalLecture(String finalLecture) {
        this.finalLecture = finalLecture;
    }

    public String getPartialVolume() {
        return partialVolume;
    }

    public void setPartialVolume(String partialVolume) {
        this.partialVolume = partialVolume;
    }

    public String getInitialLectureRemaining() {
        return initialLectureRemaining;
    }

    public void setInitialLectureRemaining(String initialLectureRemaining) {
        this.initialLectureRemaining = initialLectureRemaining;
    }

    public String getFinalLectureRemaining() {
        return finalLectureRemaining;
    }

    public void setFinalLectureRemaining(String finalLectureRemaining) {
        this.finalLectureRemaining = finalLectureRemaining;
    }

    public String getPartialVolumenRemaining() {
        return partialVolumenRemaining;
    }

    public void setPartialVolumenRemaining(String partialVolumenRemaining) {
        this.partialVolumenRemaining = partialVolumenRemaining;
    }

    public String getTotalVolume() {
        return totalVolume;
    }

    public void setTotalVolume(String totalVolume) {
        this.totalVolume = totalVolume;
    }

    public String getFinalReceptionHour() {
        return finalReceptionHour;
    }

    public void setFinalReceptionHour(String finalReceptionHour) {
        this.finalReceptionHour = finalReceptionHour;
    }

    public String getInitialHourVerification() {
        return initialHourVerification;
    }

    public void setInitialHourVerification(String initialHourVerification) {
        this.initialHourVerification = initialHourVerification;
    }

    public String getValvBox() {
        return valvBox;
    }

    public void setValvBox(String valvBox) {
        this.valvBox = valvBox;
    }

    public String getValvCharge() {
        return valvCharge;
    }

    public void setValvCharge(String valvCharge) {
        this.valvCharge = valvCharge;
    }

    public String getValvCharge_2() {
        return valvCharge_2;
    }

    public void setValvCharge_2(String valvCharge_2) {
        this.valvCharge_2 = valvCharge_2;
    }

    public String getManhole() {
        return manhole;
    }

    public void setManhole(String manhole) {
        this.manhole = manhole;
    }

    public String getManhole_2() {
        return manhole_2;
    }

    public void setManhole_2(String manhole_2) {
        this.manhole_2 = manhole_2;
    }

    public String getManholeCoverState() {
        return manholeCoverState;
    }

    public void setManholeCoverState(String manholeCoverState) {
        this.manholeCoverState = manholeCoverState;
    }

    public String getNoSpotManhole() {
        return noSpotManhole;
    }

    public void setNoSpotManhole(String noSpotManhole) {
        this.noSpotManhole = noSpotManhole;
    }

    public String getNoSpotPlatform() {
        return noSpotPlatform;
    }

    public void setNoSpotPlatform(String noSpotPlatform) {
        this.noSpotPlatform = noSpotPlatform;
    }

    public String getValvChargeState() {
        return valvChargeState;
    }

    public void setValvChargeState(String valvChargeState) {
        this.valvChargeState = valvChargeState;
    }

    public String getRecupValueVapeState() {
        return recupValueVapeState;
    }

    public void setRecupValueVapeState(String recupValueVapeState) {
        this.recupValueVapeState = recupValueVapeState;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "CompartmentModel{" +
                "pk=" + pk +
                ", name='" + name + '\'' +
                ", id=" + id +
                ", product='" + product + '\'' +
                ", orderNumber='" + orderNumber + '\'' +
                ", pkShipment='" + pkShipment + '\'' +
                ", pkCisternCompartme='" + pkCisternCompartme + '\'' +
                ", capacidad='" + capacidad + '\'' +
                ", receptionPoint='" + receptionPoint + '\'' +
                ", contometerIdent='" + contometerIdent + '\'' +
                ", initialLecture='" + initialLecture + '\'' +
                ", finalLecture='" + finalLecture + '\'' +
                ", partialVolume='" + partialVolume + '\'' +
                ", initialLectureRemaining='" + initialLectureRemaining + '\'' +
                ", finalLectureRemaining='" + finalLectureRemaining + '\'' +
                ", partialVolumenRemaining='" + partialVolumenRemaining + '\'' +
                ", totalVolume='" + totalVolume + '\'' +
                ", totalVolume60='" + totalVolume60 + '\'' +
                ", finalReceptionHour='" + finalReceptionHour + '\'' +
                ", restante='" + restante + '\'' +
                ", initialHourVerification='" + initialHourVerification + '\'' +
                ", valvBox='" + valvBox + '\'' +
                ", valvCharge='" + valvCharge + '\'' +
                ", valvCharge_2='" + valvCharge_2 + '\'' +
                ", manhole='" + manhole + '\'' +
                ", manhole_2='" + manhole_2 + '\'' +
                ", manholeCoverState='" + manholeCoverState + '\'' +
                ", noSpotManhole='" + noSpotManhole + '\'' +
                ", noSpotPlatform='" + noSpotPlatform + '\'' +
                ", valvChargeState='" + valvChargeState + '\'' +
                ", recupValueVapeState='" + recupValueVapeState + '\'' +
                '}';
    }
}
