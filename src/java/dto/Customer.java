/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.io.Serializable;
import java.sql.Date;

/**
 *
 * @author Admin
 */
public class Customer implements Serializable{
    private int cusID;
    private String fullname;
    private String email;
    private String password;
    private Date createAt;
    private boolean status;
    //cac filds kha'c duo.c them vao` dua. tren ten co.t cua? ba?ng Customer trong DB

    public Customer() {
    }

    public Customer(int cusID, String fullname, String email, String password, Date createAt, boolean status) {
        this.cusID = cusID;
        this.fullname = fullname;
        this.email = email;
        this.password = password;
        this.createAt = createAt;
        this.status = status;
    }

    public int getCusID() {
        return cusID;
    }

    public void setCusID(int cusID) {
        this.cusID = cusID;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Date createAt) {
        this.createAt = createAt;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    
    
    
}
