package com.example.portmanagementsystem.controller;

import com.example.portmanagementsystem.db.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardController {

    @FXML private Label currentShipsLabel;
    @FXML private Label availableBerthsLabel;
    @FXML private Label activeContainersLabel;
    @FXML private Label todayArrivalsLabel;

    @FXML
    public void initialize() {
        currentShipsLabel.setText(String.valueOf(getCount(
                "SELECT COUNT(*) FROM ARRIVALS WHERE DEPARTUREDATE IS NULL"
        )));

        availableBerthsLabel.setText(String.valueOf(getCount(
                "SELECT dbo.fn_AvailableBerths()"
        )));

        activeContainersLabel.setText(String.valueOf(getCount(
                "SELECT COUNT(*) FROM CONTAINERS WHERE STATUS IN (N'في الميناء', N'في التخزين')"
        )));

        todayArrivalsLabel.setText(String.valueOf(getCount(
                "SELECT COUNT(*) FROM ARRIVALS WHERE CAST(ARRIVALDATE AS DATE) = CAST(GETDATE() AS DATE)"
        )));
    }

    private int getCount(String sql) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (Exception e) {
            return 0;
        }
    }
}
