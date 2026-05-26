/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.Customer;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import mylib.DBUtils;

/**
 *
 * @author Admin
 */
public class CustomerDAO {
    //ham nay de? them 1 kha'ch hang` moi' vao` ba?ng customer
    //input: dau` vao` la` Customer
    //outut: 1 or 0
    public int createCustomer(Customer c) {
        int result = 0;
        Connection cn = null;
        try {
            //buoc' 1: make connection
            cn = DBUtils.getConnection();
            if (cn != null) {
                //buoc 2: viet sql
                String sql = "insert dbo.Customers([FullName], [Email], [Password], TierID, [CreatedAt], [Status]) \n"
                        + "	values(?, ?, ?, ?, ?, ?)";
                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, c.getFullname());
                st.setString(2, c.getEmail());
                st.setString(3, c.getPassword());
                st.setInt(4, 1);  //default tierId = 1 ~ member thuong`
                st.setDate(5, new Date(System.currentTimeMillis()));
                st.setBoolean(6, true); //default status = true
                result = st.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                //buoc 4
                if (cn != null) 
                    cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        return result;
    }
    
    //ham` nay` de? la'y Customer du.a vao` Email
    public Customer getCustomer(String email) {
        Customer result  = null;
        Connection cn = null;
        try {
            //buoc' 1: make connection
            cn = DBUtils.getConnection();
            if (cn != null) {
                //buoc 2: viet sql
                String sql = "select [CustomerID], [FullName], [Email], [Password], [TierID], [CreatedAt], [Status]\n"
                        + "from [dbo].[Customers]\n"
                        + "where Email = ?";
                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, email);
                ResultSet table = st.executeQuery();
                //buo'c 3: do.c data trong bie'n table
                while (table.next()) {                    
                    int cusid = table.getInt("CustomerID");
                    String name = table.getString("FullName");
                    //String email = table.getString("Email");
                    String password = table.getString("Password");
                    int tierid = table.getInt("TierID");
                    Date createDate = table.getDate("CreatedAt");
                    boolean status = table.getBoolean("Status");
                    result = new Customer(cusid, name, email, password, createDate, status);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                //buoc 4
                if (cn != null) 
                    cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }
    
     //ham` nay` de? la'y Customer du.a vao` Email va` password
    public Customer getCustomer(String email, String password) {
        Customer result  = null;
        Connection cn = null;
        try {
            //buoc' 1: make connection
            cn = DBUtils.getConnection();
            if (cn != null) {
                //buoc 2: viet sql
                String sql = "select [CustomerID], [FullName], [Email], [Password], [TierID], [CreatedAt], [Status]\n"
                        + "from [dbo].[Customers]\n"
                        + "where Email = ? and Password = ?";
                PreparedStatement st = cn.prepareStatement(sql);
                st.setString(1, email);
                st.setString(2, password);
                ResultSet table = st.executeQuery();
                //buo'c 3: do.c data trong bie'n table
                while (table.next()) {                    
                    int cusid = table.getInt("CustomerID");
                    String name = table.getString("FullName");
                    //String email = table.getString("Email");
                    //String password = table.getString("Password");
                    int tierid = table.getInt("TierID");
                    Date createDate = table.getDate("CreatedAt");
                    boolean status = table.getBoolean("Status");
                    result = new Customer(cusid, name, email, password, createDate, status);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                //buoc 4
                if (cn != null) 
                    cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }
}
