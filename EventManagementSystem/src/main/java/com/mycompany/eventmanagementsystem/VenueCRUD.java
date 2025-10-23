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
public class VenueCRUD {
    private static final Logger logger = Logger.getLogger(VenueCRUD.class.getName());
    
    public static void initializeDatabase() {
        try (Connection connection = DB_Connection.getConnection();
             Statement statement = connection.createStatement()) {
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void addVenue(Venue v) {
        String sql = "INSERT INTO Venue (venueId,vName,location,capacity,contactInfo)"
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, v.getVenueId());
            ps.setString(2, v.getVname());
            ps.setString(3, v.getLocation());
            ps.setInt(4, v.getCapacity());
            ps.setString(5, v.getContactInfo());

            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static void editVenue(int vId, String nName, String nLocation, int nCapacity, String contact){
        String sql = "UPDATE Venue SET vName = ? ,location = ?,capacity = ?,contactInfo = ? "
                + "WHERE venueId = ?";

        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, nName);
            statement.setString(2, nLocation);
            statement.setInt(3, nCapacity);
            statement.setString(4, contact);
            statement.setInt(5, vId);
            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                System.out.println("No Venue found with ID: " + vId);
            } else {
                System.out.println("Venue with ID " + vId + " updated successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void deleteVenue(int venueId) {
        String sql = "DELETE FROM Venue WHERE venueId = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, venueId);

            preparedStatement.executeUpdate();
            
            System.out.println("Venue with ID " + venueId + " deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void listVenue(){
        List<Venue> Venues = listAllVenues();

        // Print table header
        System.out.println("+----+------------------+-----------------------+------------+-------------------------+");
        System.out.println("| ID |       Name       |       Location        |  Capacity  |       Contact Info      |");
        System.out.println("+----+------------------+-----------------------+------------+-------------------------+");

        // Print table data
        for (Venue venue : Venues) {
            System.out.printf("\n%3s %15s %20s %15s %25s\n",
             venue.getVenueId(),venue.getVname(),venue.getLocation(),venue.getCapacity(),venue.getContactInfo());
        }

        // Print table footer
        System.out.println("+----+-------------------+----------------------+------------+--------------------------+");
    }
    public static List<Venue> listAllVenues(){
        List<Venue> venues = new ArrayList<>();
        try(Connection connection= DB_Connection.getConnection();
            Statement statement= connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * from Venue")){

            while (resultSet.next()){
                int venueId= resultSet.getInt("venueId");
                String vName= resultSet.getString("vName");
                String location= resultSet.getString("location");
                int capacity= resultSet.getInt("capacity");
                String contactInfo= resultSet.getString("contactInfo");
                
                venues.add(new Venue(venueId, vName, location, capacity, contactInfo ));
            }
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return venues;
    }
    
    public static void BackupVenue() {
        try {
            // Get the path to the executing JAR file
            CodeSource codeSource = VenueCRUD.class.getProtectionDomain().getCodeSource();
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
            String savePath = jarDir + "\\backup\\backup3.sql";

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
    public static void RestoreVenue(String s) {
    try {
        /* Get the path to the JAR file being executed */
        CodeSource codeSource = VenueCRUD.class.getProtectionDomain().getCodeSource();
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
