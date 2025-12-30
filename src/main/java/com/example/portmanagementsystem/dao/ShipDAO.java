package com.example.portmanagementsystem.dao;

import com.example.portmanagementsystem.db.DBConnection;
import com.example.portmanagementsystem.model.Ship;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ShipDAO {

    // إضافة سفينة (sp_AddShip)
    public static boolean addShip(Ship ship) {
        String sql = "EXEC sp_AddShip ?, ?, ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ship.getImo());
            ps.setString(2, ship.getName());
            ps.setString(3, ship.getCompany());

            ps.execute();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // جلب كل السفن
    public static List<Ship> getAllShips() {
        List<Ship> ships = new ArrayList<>();
        String sql = "SELECT * FROM SHIPS ORDER BY SHIPNAME";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ships.add(new Ship(
                        rs.getString("SHIP_IMO"),
                        rs.getString("SHIPNAME"),
                        rs.getString("COMPANY")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ships;
    }
}
