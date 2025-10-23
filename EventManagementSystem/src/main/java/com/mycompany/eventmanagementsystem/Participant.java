/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class Participant {
    private int participantId;
    private String pName;
    private String pEmail;
    private String phoneNo;    
    
    public Participant(int participantId, String pName, String pEmail, String phoneNo){
        this.participantId = participantId;
        this.pName = pName;
        this.pEmail = pEmail;
        this.phoneNo = phoneNo;
    }
    
    public int getParticipantId() {
        return participantId;
    }

    public void setParticipantId(int participantId) {
        this.participantId = participantId;
    }

    public String getPname() {
        return pName;
    }

    public void setPname(String pName) {
        this.pName = pName;
    }

    public String getPemail() {
        return pEmail;
    }

    public void setPemail(String pEmail) {
        this.pEmail = pEmail;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}


