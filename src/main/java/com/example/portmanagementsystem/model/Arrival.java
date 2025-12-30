package com.example.portmanagementsystem.model;
import java.time.LocalDate;

public class Arrival {
    private String ref;
    private String shipImo;
    private LocalDate arrivalDate;
    private LocalDate departureDate;

    public Arrival(String ref, String shipImo, LocalDate arrivalDate) {
        this.ref = ref;
        this.shipImo = shipImo;
        this.arrivalDate = arrivalDate;
    }
    public String getRef() {
        return ref;
    }

    public String getShipImo() {
        return shipImo;
    }

    public LocalDate getArrivalDate() {
        return arrivalDate;
    }
}
