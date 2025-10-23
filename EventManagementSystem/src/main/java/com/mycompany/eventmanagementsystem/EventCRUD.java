/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventmanagementsystem;

import java.awt.HeadlessException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URISyntaxException;
import java.security.CodeSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.swing.JOptionPane;

/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class EventCRUD {
    private static final Logger logger = Logger.getLogger(EventCRUD.class.getName());
    
    public static void initializeDatabase() {
        try (Connection connection = DB_Connection.getConnection();
             Statement statement = connection.createStatement()) {
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void addEvent(Event e) {
        String sql = "INSERT INTO Event (eventId,venueId,organizerId,eName,date,description,startTime,endTime)"
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getEventId());
            ps.setInt(2, e.getVenueId());
            ps.setInt(3, e.getOrganizerId());
            ps.setString(4, e.getEname());
            ps.setString(5, String.valueOf(e.getDate()));
            ps.setString(6, e.getDescription());
            ps.setString(7, e.getStartTime());
            ps.setString(8, e.getEndTime());

            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static void editEvent(int eId, int vId, int oId, String nName, Date d,
            String desc, String sTime, String eTime){
        String sql = "UPDATE Event SET venueId = ?, organizerId = ?, eName = ?, date = ?, description = ? ,startTime = ?, endTime = ? "
                + "WHERE eventId = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vId);
            statement.setInt(2, oId);
            statement.setString(3, nName);
            statement.setDate(4, (java.sql.Date) d);
            statement.setString(5, desc);
            statement.setString(6, sTime);
            statement.setString(7, eTime);
            statement.setInt(8, eId);
            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                System.out.println("No Event found with ID: " + eId);
            } else {
                System.out.println("Event with ID " + eId + " updated successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void deleteEvent(int eventId) {
        String sql = "DELETE FROM Event WHERE eventId = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, eventId);

            preparedStatement.executeUpdate();
            
            System.out.println("Event with ID " + eventId + " deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void listEvent(){
        List<Event> Events = listAllEvents();

        // Print table header
        System.out.println("+----+------------+--------------+----------------------+------------------+-----------------------+----------------+-------------+");
        System.out.println("| ID | Venue ID   | Organizer ID |        Name          |        Date      |      Description      |    Start Time  |   End Time  |");
        System.out.println("+----+------------+--------------+----------------------+------------------+-----------------------+----------------+-------------+");

        // Print table data
        for (Event event : Events) {
            System.out.printf("\n%3s %5s %5s %15s %15s %20s %15s %17s\n",
             event.getEventId(),event.getVenueId(),event.getOrganizerId(),event.getEname(),event.getDate(),event.getDescription(),
             event.getStartTime(),event.getEndTime());
        }

        // Print table footer
        System.out.println("+----+------------+--------------+----------------------+------------------+------------------------+----------------+-------------+");
    }
    public static List<Event> listAllEvents(){
        List<Event> events= new ArrayList<>();
        try(Connection connection= DB_Connection.getConnection();
            Statement statement= connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * from Event")){

            while (resultSet.next()){
                int eventId= resultSet.getInt("eventId");
                int venueId= resultSet.getInt("venueId");
                int organizerId= resultSet.getInt("organizerId");
                String eName= resultSet.getString("eName");
                Date date= resultSet.getDate("date");
                String description= resultSet.getString("description");
                String startTime= resultSet.getString("startTime");
                String endTime= resultSet.getString("endTime");
                
                events.add(new Event(eventId, venueId, organizerId, eName, date, description, startTime, endTime ));
            }
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return events;
    }
    
    public static void BackupEvents() {
        try {
            // Get the path to the executing JAR file
            CodeSource codeSource = EventCRUD.class.getProtectionDomain().getCodeSource();
            File jarFile = new File(codeSource.getLocation().toURI().getPath());
            String jarDir = jarFile.getParentFile().getPath();

            // Database credentials and name
            String dbName = "my_database";
            String dbUser = "root";
            String dbPass = "mrrobot007";

            // Create the backup folder if it doesn't exist
            String folderPath = jarDir + "\\backup";
            File backupFolder = new File(folderPath);
            if (!backupFolder.exists()) {
                backupFolder.mkdirs();
            }

            // Define the path to save the backup file
            String savePath = jarDir + "\\backup\\backup1.sql";

            // Define the command as a String array
            String[] executeCmd = {
                "C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysqldump.exe", 
                "-u" + dbUser, 
                "-p" + dbPass, 
                dbName, 
                "-r", 
                savePath
            };

            // Run the process
            Process process = Runtime.getRuntime().exec(executeCmd);

            // Capture error and output streams
            BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            String errorLine;
            while ((errorLine = errorReader.readLine()) != null) {
                System.err.println("Error: " + errorLine);
            }

            BufferedReader inputReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String inputLine;
            while ((inputLine = inputReader.readLine()) != null) {
                System.out.println("Output: " + inputLine);
            }

            // Wait for the process to complete
            int processComplete = process.waitFor();

            // Check if the process completed successfully
            if (processComplete == 0) {
                System.out.println("Database backup completed successfully.");
            } else {
                System.out.println("Could not create the backup. Process exit code: " + processComplete);
            }

        } catch (URISyntaxException | IOException | InterruptedException ex) {
            JOptionPane.showMessageDialog(null, "Error during backup: " + ex.getMessage());
            }
        }
    public static void RestoreEvents(String s) {
    try {
        /* Get the path to the JAR file being executed */
        CodeSource codeSource = EventCRUD.class.getProtectionDomain().getCodeSource();
        File jarFile = new File(codeSource.getLocation().toURI().getPath());
        String jarDir = jarFile.getParentFile().getPath();

        /* Create Database Constraints */
        String dbName = "my_database";
        String dbUser = "root"; // Change to your database username
        String dbPass = JOptionPane.showInputDialog(null, "Enter MySQL Password:");

        /* Create Path Constraints for restoring */
        String restorePath = jarDir + "\\backup" + "\\" + s;

        /* Used to create a cmd command */
        String[] executeCmd = {"mysql", "-u" + dbUser, "-p" + dbPass, "--default-character-set=utf8mb4", dbName, "-e", "source " + restorePath};

        /* Start the process */
        ProcessBuilder processBuilder = new ProcessBuilder(executeCmd);
        Process runtimeProcess = processBuilder.start();

        /* Handle Streams */
        handleStream(runtimeProcess.getInputStream(), "OUTPUT");
        handleStream(runtimeProcess.getErrorStream(), "ERROR");

        /* Wait for process to finish and handle output */
        int processComplete = runtimeProcess.waitFor();

        if (processComplete == 0) {
            JOptionPane.showMessageDialog(null, "Successfully restored from SQL : " + s);
        } else {
            JOptionPane.showMessageDialog(null, "Error at restoring");
        }

    } catch (URISyntaxException | IOException | InterruptedException | HeadlessException ex) {
        JOptionPane.showMessageDialog(null, "Error at Restoredbfromsql: " + ex.getMessage());
        }
    }

    // Helper method to handle process streams (input and error)
    private static void handleStream(InputStream inputStream, String type) {
    new Thread(() -> {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(type + ": " + line);
            }
        } catch (IOException e) {
            System.err.println(type + " Error: " + e.getMessage());
            }
        }).start();
    }
}
