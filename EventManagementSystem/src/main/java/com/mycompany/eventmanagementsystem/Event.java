/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

import java.util.Date;
/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class Event {
    private int eventId;
    private int venueId;
    private int organizerId;
    private String eName;
    private Date date;
    private String description;
    private String startTime;
    private String endTime;    
    
    public Event(int eventId, int venueId, int organizerId, String eName,Date date, String description, String startTime, String endTime){
        this.eventId = eventId;
        this.venueId = venueId;
        this.organizerId = organizerId;
        this.eName = eName;
        this.date = date;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    
    public int getEventId(){
        return eventId;
    }
    
    public void setEventId(int eventId) {
        this.eventId = eventId;
    }
 
    public int getVenueId() {
        return venueId;
    }

    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }

    public int getOrganizerId() {
        return organizerId;
    }

    public void setOrganizerId(int organizerId) {
        this.organizerId = organizerId;
    }
    
    public String getEname(){
        return eName;
    }
    
    public void setEname(String eName){
        this.eName = eName;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}
