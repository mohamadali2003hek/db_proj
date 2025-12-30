package com.example.portmanagementsystem.model;

public class Ship {
    private String imo;
    private String name;
    private String company;

    public Ship(String imo, String name, String company) {
        this.imo = imo;
        this.name = name;
        this.company = company;
    }

    public String getImo() { return imo; }
    public String getName() { return name; }
    public String getCompany() { return company; }
}
