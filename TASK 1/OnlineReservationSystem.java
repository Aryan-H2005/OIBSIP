import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class OnlineReservationSystem {
    // Database simulation using HashMaps
    private static Map<String, String> users = new HashMap<>();
    private static Map<String, Reservation> reservations = new HashMap<>();
    
    public static void main(String[] args) {
        // Initialize some test data
        initializeData();
        
        // Create and show the login frame
        createLoginFrame();
    }
    
    private static void initializeData() {
        // Add sample users
        users.put("admin", "admin123");
        users.put("user1", "password1");
        
        // Add sample train data
        trains.put("12345", "Rajdhani Express");
        trains.put("67890", "Shatabdi Express");
    }
    
    private static void createLoginFrame() {
        JFrame frame = new JFrame("Online Reservation System - Login");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel userLabel = new JLabel("Username:");
        JTextField userText = new JTextField(20);
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passText = new JPasswordField(20);
        JButton loginButton = new JButton("Login");
        
        panel.add(userLabel);
        panel.add(userText);
        panel.add(passLabel);
        panel.add(passText);
        panel.add(new JLabel()); // Empty cell for alignment
        panel.add(loginButton);
        
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passText.getPassword());
                
                if (users.containsKey(username) && users.get(username).equals(password)) {
                    JOptionPane.showMessageDialog(frame, "Login Successful!");
                    frame.dispose();
                    createMainMenu();
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid username or password", 
                        "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        frame.add(panel, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null); // Center the window
        frame.setVisible(true);
    }
    
    private static void createMainMenu() {
        JFrame frame = new JFrame("Online Reservation System - Main Menu");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton reserveButton = new JButton("Make a Reservation");
        JButton cancelButton = new JButton("Cancel Reservation");
        JButton logoutButton = new JButton("Logout");
        
        reserveButton.addActionListener(e -> {
            frame.dispose();
            createReservationFrame();
        });
        
        cancelButton.addActionListener(e -> {
            frame.dispose();
            createCancellationFrame();
        });
        
        logoutButton.addActionListener(e -> {
            frame.dispose();
            createLoginFrame();
        });
        
        panel.add(reserveButton);
        panel.add(cancelButton);
        panel.add(logoutButton);
        
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    private static void createReservationFrame() {
        JFrame frame = new JFrame("Online Reservation System - Reservation");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Form fields
        JLabel nameLabel = new JLabel("Full Name:");
        JTextField nameText = new JTextField();
        
        JLabel ageLabel = new JLabel("Age:");
        JTextField ageText = new JTextField();
        
        JLabel contactLabel = new JLabel("Contact Number:");
        JTextField contactText = new JTextField();
        
        JLabel trainLabel = new JLabel("Train Number:");
        JTextField trainText = new JTextField();
        JButton trainSearchButton = new JButton("Search");
        
        JLabel trainNameLabel = new JLabel("Train Name:");
        JTextField trainNameText = new JTextField();
        trainNameText.setEditable(false);
        
        JLabel classLabel = new JLabel("Class:");
        String[] classOptions = {"First Class", "Second Class", "Sleeper", "General"};
        JComboBox<String> classCombo = new JComboBox<>(classOptions);
        
        JLabel dateLabel = new JLabel("Date of Journey:");
        JTextField dateText = new JTextField("DD/MM/YYYY");
        
        JLabel fromLabel = new JLabel("From:");
        JTextField fromText = new JTextField();
        
        JLabel toLabel = new JLabel("To:");
        JTextField toText = new JTextField();
        
        JButton submitButton = new JButton("Submit Reservation");
        JButton backButton = new JButton("Back to Menu");
        
        // Add components to panel
        panel.add(nameLabel);
        panel.add(nameText);
        panel.add(ageLabel);
        panel.add(ageText);
        panel.add(contactLabel);
        panel.add(contactText);
        panel.add(trainLabel);
        panel.add(trainText);
        panel.add(new JLabel()); // Empty cell
        panel.add(trainSearchButton);
        panel.add(trainNameLabel);
        panel.add(trainNameText);
        panel.add(classLabel);
        panel.add(classCombo);
        panel.add(dateLabel);
        panel.add(dateText);
        panel.add(fromLabel);
        panel.add(fromText);
        panel.add(toLabel);
        panel.add(toText);
        panel.add(submitButton);
        panel.add(backButton);
        
        // Train search functionality
        trainSearchButton.addActionListener(e -> {
            String trainNumber = trainText.getText();
            if (trains.containsKey(trainNumber)) {
                trainNameText.setText(trains.get(trainNumber));
            } else {
                JOptionPane.showMessageDialog(frame, "Train not found", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Submit reservation
        submitButton.addActionListener(e -> {
            // Generate PNR
            String pnr = "PNR" + System.currentTimeMillis();
            
            // Create reservation object
            Reservation reservation = new Reservation(
                nameText.getText(),
                Integer.parseInt(ageText.getText()),
                contactText.getText(),
                trainText.getText(),
                trainNameText.getText(),
                (String)classCombo.getSelectedItem(),
                dateText.getText(),
                fromText.getText(),
                toText.getText()
            );
            
            // Store reservation
            reservations.put(pnr, reservation);
            
            // Show confirmation
            JOptionPane.showMessageDialog(frame, 
                "Reservation successful!\nYour PNR is: " + pnr,
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
            // Clear form
            nameText.setText("");
            ageText.setText("");
            contactText.setText("");
            trainText.setText("");
            trainNameText.setText("");
            dateText.setText("DD/MM/YYYY");
            fromText.setText("");
            toText.setText("");
        });
        
        // Back button
        backButton.addActionListener(e -> {
            frame.dispose();
            createMainMenu();
        });
        
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    private static void createCancellationFrame() {
        JFrame frame = new JFrame("Online Reservation System - Cancellation");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel pnrLabel = new JLabel("Enter PNR Number:");
        JTextField pnrText = new JTextField();
        JButton searchButton = new JButton("Search");
        JButton backButton = new JButton("Back to Menu");
        
        JPanel searchPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        searchPanel.add(pnrText);
        searchPanel.add(searchButton);
        
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton cancelButton = new JButton("Cancel Reservation");
        cancelButton.setEnabled(false);
        
        panel.add(pnrLabel);
        panel.add(searchPanel);
        panel.add(resultArea);
        panel.add(cancelButton);
        panel.add(backButton);
        
        // Search functionality
        searchButton.addActionListener(e -> {
            String pnr = pnrText.getText();
            if (reservations.containsKey(pnr)) {
                Reservation reservation = reservations.get(pnr);
                resultArea.setText(
                    "PNR: " + pnr + "\n" +
                    "Name: " + reservation.name + "\n" +
                    "Train: " + reservation.trainName + " (" + reservation.trainNumber + ")\n" +
                    "Date: " + reservation.date + "\n" +
                    "From: " + reservation.from + " To: " + reservation.to + "\n" +
                    "Class: " + reservation.classType
                );
                cancelButton.setEnabled(true);
            } else {
                resultArea.setText("No reservation found for PNR: " + pnr);
                cancelButton.setEnabled(false);
            }
        });
        
        // Cancel reservation
        cancelButton.addActionListener(e -> {
            String pnr = pnrText.getText();
            if (JOptionPane.showConfirmDialog(frame, 
                "Are you sure you want to cancel this reservation?", 
                "Confirm Cancellation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                
                reservations.remove(pnr);
                resultArea.setText("Reservation cancelled successfully");
                cancelButton.setEnabled(false);
                pnrText.setText("");
            }
        });
        
        // Back button
        backButton.addActionListener(e -> {
            frame.dispose();
            createMainMenu();
        });
        
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    // Train database simulation
    private static Map<String, String> trains = new HashMap<>();
    
    // Reservation class to store reservation data
    static class Reservation {
        String name;
        int age;
        String contact;
        String trainNumber;
        String trainName;
        String classType;
        String date;
        String from;
        String to;
        
        public Reservation(String name, int age, String contact, String trainNumber, 
                          String trainName, String classType, String date, String from, String to) {
            this.name = name;
            this.age = age;
            this.contact = contact;
            this.trainNumber = trainNumber;
            this.trainName = trainName;
            this.classType = classType;
            this.date = date;
            this.from = from;
            this.to = to;
        }
    }
}
