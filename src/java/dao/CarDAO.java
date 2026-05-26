/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.Car;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import mylib.DBUtils;

/**
 *
 * @author shin
 */
public class CarDAO {

    //ham` nay` se~ la'y ta't ca? xe trong DB 
    //du.a theo cusid 
    //tra? ve` ds car
    public List<Car> getAllCArs(int cusid) {
        List<Car> result = new ArrayList<>();
        Connection cn = null;
        try {
            cn = DBUtils.getConnection();
            if (cn != null) {
                String sql = "SELECT [VehicleID]\n"
                        + "      ,[CustomerID]\n"
                        + "      ,[LicensePlate]\n"
                        + "      ,[Brand]\n"
                        + "      ,[Model]\n"
                        + "      ,[Color]\n"
                        + "      ,[CreatedAt]\n"
                        + "  FROM [CarWashDB].[dbo].[Vehicles]\n"
                        + "  WHERE CustomerID = ?";
                PreparedStatement st = cn.prepareStatement(sql);
                st.setInt(1, cusid);
                ResultSet table = st.executeQuery();
                if (table != null) {
                    while (table.next()) {
                        int id = table.getInt("VehicleID");
                        String liPlate = table.getString("LicensePlate");
                        String brand = table.getString("Brand");
                        String model = table.getString("Model");
                        String color = table.getString("Color");
                        Date date = table.getDate("CreatedAt");
                        Car c = new Car(id, cusid, liPlate, brand, model, color, date);
                        result.add(c);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        }

        return result;
    }
}
