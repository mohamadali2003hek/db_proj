package com.example.portmanagementsystem.dao;

import com.example.portmanagementsystem.db.DBConnection;
import com.example.portmanagementsystem.model.Container;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ContainerDAO {

    // إضافة حاوية (sp_AddContainer)
    public static boolean addContainer(Container container) {
        String sql = "EXEC sp_AddContainer ?, ?, ?, ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, container.getNumber());
            ps.setString(2, container.getArrivalRef());
            ps.setString(3, container.getType());
            ps.setString(4, container.getStatus());

            ps.execute();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // جلب كل الحاويات
    public static List<Container> getAllContainers() {
        List<Container> containers = new ArrayList<>();
        String sql = "SELECT * FROM CONTAINERS ORDER BY CONTAINER_NO";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                containers.add(new Container(
                        rs.getString("CONTAINER_NO"),
                        rs.getString("ARRIVAL_REF"),
                        rs.getString("TYPE"),
                        rs.getString("STATUS")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return containers;
    }
}
