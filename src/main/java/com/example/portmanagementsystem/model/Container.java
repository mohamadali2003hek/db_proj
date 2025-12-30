package com.example.portmanagementsystem.model;

public class Container {

    private String number;
    private String arrivalRef;
    private String type;
    private String status;

    // Constructor كامل
    public Container(String number, String arrivalRef, String type, String status) {
        this.number = number;
        this.arrivalRef = arrivalRef;
        this.type = type;
        this.status = status;
    }

    // Getters
    public String getNumber() {
        return number;
    }

    public String getArrivalRef() {
        return arrivalRef;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    // Setters (اختياري)
    public void setNumber(String number) {
        this.number = number;
    }

    public void setArrivalRef(String arrivalRef) {
        this.arrivalRef = arrivalRef;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
