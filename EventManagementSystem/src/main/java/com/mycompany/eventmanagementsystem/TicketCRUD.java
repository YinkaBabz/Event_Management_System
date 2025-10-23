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
public class TicketCRUD {
    private static final Logger logger = Logger.getLogger(TicketCRUD.class.getName());
    
    public static void initializeDatabase() {
        try (Connection connection = DB_Connection.getConnection();
             Statement statement = connection.createStatement()) {
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void addTicket(Ticket t) {
        String sql = "INSERT INTO Ticket (ticketId,eventId,participantId,price,seatNo,status)"
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, t.getTicketId());
            ps.setInt(2, t.getEventId());
            ps.setInt(3, t.getParticipantId());
            ps.setFloat(4, t.getPrice());
            ps.setString(5, t.getSeatNo());
            ps.setString(6, t.getStatus());

            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static void editTicket(int tId, int eId, int pId, float nPrice, String seat, String stat){
        String sql = "UPDATE Ticket SET eventId = ?,participantId = ?,price = ?,seatNo = ?, status = ?"
                + "WHERE ticketId = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, eId);
            statement.setInt(2, pId);
            statement.setFloat(3, nPrice);
            statement.setString(4, seat);
            statement.setString(5, stat);
            statement.setInt(6, tId);
            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                System.out.println("No Ticket found with ID: " + tId);
            } else {
                System.out.println("Ticket with ID " + tId + " updated successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void deleteTicket(int ticketId) {
        String sql = "DELETE FROM Ticket WHERE ticketId = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, ticketId);

            preparedStatement.executeUpdate();
            
            System.out.println("Ticket with ID " + ticketId + " deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void listTicket(){
        List<Ticket> Tickets = listAllTickets();

        // Print table header
        System.out.println("+----+------------------+-----------------------+------------+");
        System.out.println("| ID |       Price      |       Seat No         |  Status    |");
        System.out.println("+----+------------------+-----------------------+------------+");

        // Print table data
        for (Ticket ticket : Tickets) {
            System.out.printf("\n%3s %15s %15s %15s\n",
             ticket.getTicketId(),ticket.getPrice(),ticket.getSeatNo(),ticket.getStatus());
        }

        // Print table footer
        System.out.println("+----+------------------+-----------------------+------------+");
    }
    public static List<Ticket> listAllTickets(){
        List<Ticket> tickets = new ArrayList<>();
        try(Connection connection= DB_Connection.getConnection();
            Statement statement= connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * from Ticket")){

            while (resultSet.next()){
                int ticketId= resultSet.getInt("ticketId");
                int eventId= resultSet.getInt("eventId");
                int participantId= resultSet.getInt("participantId");
                float price= resultSet.getFloat("price");
                String seatNo= resultSet.getString("seatNo");
                String status= resultSet.getString("status");
                
                tickets.add(new Ticket(ticketId, eventId, participantId, price, seatNo, status ));
            }
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return tickets;
    }
    
    public static void BackupTicket() {
        try {
            // Get the path to the executing JAR file
            CodeSource codeSource = TicketCRUD.class.getProtectionDomain().getCodeSource();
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
            String savePath = jarDir + "\\backup\\backup5.sql";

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
    public static void RestoreTicket(String s) {
    try {
        /* Get the path to the JAR file being executed */
        CodeSource codeSource = TicketCRUD.class.getProtectionDomain().getCodeSource();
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

