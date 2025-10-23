/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eventmanagementsystem;

/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class EventManagementSystem {

    public static void main(String[] args) {
        VenueCRUD venuecrud;
        ParticipantCRUD participantcrud;
        OrganizerCRUD organizercrud;
        VenueCRUD.initializeDatabase();
        ParticipantCRUD.initializeDatabase();
        OrganizerCRUD.initializeDatabase();

        venuecrud = new VenueCRUD();
        participantcrud = new ParticipantCRUD();
        organizercrud = new OrganizerCRUD();

        // Test cases
        
        Venue venue1 = new Venue(1, "HALL C", "SAN DIEGO", 1000, "comiccon@mail.com" );
        Venue venue2 = new Venue(2, "HILTON", "TEXAS", 500, "hilton@mail.com" );
        Participant part1 = new Participant(1, "Ali Ali", "ali@mail.com", "+901234578" );
        Participant part2 = new Participant(2, "Yinka Babs", "yinks@mail.com", "+234789654587" );
        Organizer org1 = new Organizer(1, "Marvel", "marvel@mail.com", "+25454320054587" );
        Organizer org2 = new Organizer(2, "Anime Club", "aclub@mail.com", "+23478965001147" );

        VenueCRUD.addVenue(venue1);
        VenueCRUD.addVenue(venue2);
        ParticipantCRUD.addParticipant(part1);
        ParticipantCRUD.addParticipant(part2);
        OrganizerCRUD.addOrganizer(org1);
        OrganizerCRUD.addOrganizer(org2);
        
        System.out.println("Before update:");
        System.out.println("Venue Details:");
        VenueCRUD.listVenue();
        System.out.println("Participant Details:");
        ParticipantCRUD.listParticipant();
        System.out.println("Organizer Details:");
        OrganizerCRUD.listOrganizer();
        
        VenueCRUD.BackupVenue();
        ParticipantCRUD.BackupParticipant();
        OrganizerCRUD.BackupOrganizer();

        // Edit 
        VenueCRUD.editVenue( 1, "SHERATON", "WASHINGTON D.C", 5000, "sheraton@mail.com");
        ParticipantCRUD.editParticipant(1, "Danny Babs", "danny@mail.com", "+904789654587" );
        OrganizerCRUD.editOrganizer(1, "DC Studios", "dc@mail.com", "+90024754587" );
        System.out.println("After update:");
        System.out.println("Venue Details:");
        VenueCRUD.listVenue();
        System.out.println("Participant Details:");
        ParticipantCRUD.listParticipant();
        System.out.println("Organizer Details:");
        OrganizerCRUD.listOrganizer();

        // Delete 
        VenueCRUD.deleteVenue(1);
        ParticipantCRUD.deleteParticipant(1);
        OrganizerCRUD.deleteOrganizer(1);

        // Print table after delete
        System.out.println("After delete:");
        System.out.println("Venue Details:");
        VenueCRUD.listVenue();
        System.out.println("Participant Details:");
        ParticipantCRUD.listParticipant();
        System.out.println("Organizer Details:");
        OrganizerCRUD.listOrganizer();
    }
}
