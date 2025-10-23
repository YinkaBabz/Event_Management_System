/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class Organizer {
    private int organizerId;
    private String oName;
    private String email;
    private String phone;    
    
    public Organizer(int organizerId, String oName, String email, String phone){
        this.organizerId = organizerId;
        this.oName = oName;
        this.email = email;
        this.phone = phone;
    }
    
    public int getOrganizerId() {
        return organizerId;
    }

    public void setOrganizerId(int organizerId) {
        this.organizerId = organizerId;
    }

    public String getOname() {
        return oName;
    }

    public void setOname(String oName) {
        this.oName = oName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

