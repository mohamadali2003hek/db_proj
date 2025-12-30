package com.example.portmanagementsystem.dao;

import com.example.portmanagementsystem.db.DBConnection;
import com.example.portmanagementsystem.model.Arrival;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ArrivalDAO {

    // تسجيل وصول (sp_RegisterArrival)
    public static boolean addArrival(Arrival arrival) {
        String sql = "EXEC sp_RegisterArrival ?, ?, ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, arrival.getRef());
            ps.setString(2, arrival.getShipImo());
            ps.setDate(3, java.sql.Date.valueOf(arrival.getArrivalDate()));

            ps.execute();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // تسجيل مغادرة (sp_RegisterDeparture)
    public static boolean registerDeparture(String arrivalRef, LocalDate departureDate) {
        String sql = "EXEC sp_RegisterDeparture ?, ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, arrivalRef);
            ps.setDate(2, java.sql.Date.valueOf(departureDate));

            ps.execute();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // جلب كل الوصولات
    public static List<Arrival> getAllArrivals() {
        List<Arrival> arrivals = new ArrayList<>();
        String sql = "SELECT * FROM ARRIVALS ORDER BY ARRIVALDATE DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Arrival arrival = new Arrival(
                        rs.getString("ARRIVAL_REF"),
                        rs.getString("SHIP_IMO"),
                        rs.getDate("ARRIVALDATE").toLocalDate()
                );

                arrivals.add(arrival);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return arrivals;
    }
}
