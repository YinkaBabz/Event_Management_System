/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class Venue {
    private int venueId;
    private String vName;
    private String location;
    private int capacity;
    private String contactInfo;    
    
    public Venue(int venueId, String vName, String location, int capacity, String contactInfo){
        this.venueId = venueId;
        this.vName = vName;
        this.location = location;
        this.capacity = capacity;
        this.contactInfo = contactInfo;
    }
    
    public int getVenueId() {
        return venueId;
    }

    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }

    public String getVname() {
        return vName;
    }

    public void setVname(String vName) {
        this.vName = vName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }
}

