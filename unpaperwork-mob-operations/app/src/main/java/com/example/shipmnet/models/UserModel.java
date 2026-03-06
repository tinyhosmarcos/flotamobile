package com.example.shipmnet.models;

public class UserModel {

    public int id;
    private String firstName;
    private String lastName;
    private String mail;
    private String password;
    private String phone;
    private String dni;
    private String state;

    public UserModel(){}

    public UserModel(int id, String firstName, String lastName, String mail, String password, String phone, String dni, String state) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mail = mail;
        this.password = password;
        this.phone = phone;
        this.dni = dni;
        this.state = state;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }
}
