import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.time.Duration;
import java.time.Instant;

public class QuizSystem {
    // Database simulation
    private static HashMap<String, String> users = new HashMap<>();
    private static HashMap<String, String> userDetails = new HashMap<>();
    private static Timer quizTimer;
    private static int timeLeft = 60; // 60 seconds timer
    private static int currentQuestion = 0;
    private static String[] userAnswers = new String[5];

    // Sample questions
    private static String[][] questions = {
            { "What is the capital of France?", "Paris", "London", "Berlin", "Madrid" },
            { "2 + 2 = ?", "4", "22", "0", "5" },
            { "Which planet is closest to the sun?", "Mercury", "Venus", "Earth", "Mars" },
            { "What is the largest mammal?", "Blue Whale", "Elephant", "Giraffe", "Hippo" },
            { "Which language uses 'System.out.println'?", "Java", "Python", "C++", "JavaScript" }
    };

    public static void main(String[] args) {
        // Initialize sample users
        users.put("admin", "admin123");
        userDetails.put("admin", "Admin User;admin@test.com");

        showLoginScreen();
    }

    private static void showLoginScreen() {
        JFrame frame = new JFrame("Quiz System - Login");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton exitBtn = new JButton("Exit");

        formPanel.add(userLabel);
        formPanel.add(userField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        formPanel.add(loginBtn);
        formPanel.add(exitBtn);

        // Login button action
        loginBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (users.containsKey(username) && users.get(username).equals(password)) {
                JOptionPane.showMessageDialog(frame, "Login successful!");
                frame.dispose();
                showMainMenu(username);
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials!", "Login Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Exit button action
        exitBtn.addActionListener(e -> System.exit(0));

        frame.add(formPanel, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void showMainMenu(String username) {
        JFrame frame = new JFrame("Quiz System - Welcome, " + username);
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(4, 1, 10, 10));
        frame.setLocationRelativeTo(null);

        JButton profileBtn = new JButton("Update Profile");
        JButton quizBtn = new JButton("Take Quiz");
        JButton resultBtn = new JButton("View Results");
        JButton logoutBtn = new JButton("Logout");

        // Button actions
        profileBtn.addActionListener(e -> {
            frame.dispose();
            updateProfile(username);
        });

        quizBtn.addActionListener(e -> {
            frame.dispose();
            startQuiz(username);
        });

        logoutBtn.addActionListener(e -> {
            frame.dispose();
            showLoginScreen();
        });

        frame.add(profileBtn);
        frame.add(quizBtn);
        frame.add(resultBtn);
        frame.add(logoutBtn);
        frame.setVisible(true);
    }

    private static void updateProfile(String username) {
        JFrame frame = new JFrame("Update Profile - " + username);
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new GridLayout(4, 2, 10, 10));

        String[] details = userDetails.get(username).split(";");

        JLabel nameLabel = new JLabel("Full Name:");
        JTextField nameField = new JTextField(details[0]);
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField(details[1]);
        JLabel passLabel = new JLabel("New Password:");
        JPasswordField passField = new JPasswordField();
        JButton saveBtn = new JButton("Save Changes");
        JButton backBtn = new JButton("Back");

        // Save button action
        saveBtn.addActionListener(e -> {
            String newPass = new String(passField.getPassword());
            if (!newPass.isEmpty()) {
                users.put(username, newPass);
            }
            userDetails.put(username, nameField.getText() + ";" + emailField.getText());
            JOptionPane.showMessageDialog(frame, "Profile updated successfully!");
        });

        // Back button action
        backBtn.addActionListener(e -> {
            frame.dispose();
            showMainMenu(username);
        });

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(saveBtn);
        frame.add(backBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void startQuiz(String username) {
        JFrame frame = new JFrame("Quiz - " + username);
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel questionPanel = new JPanel(new GridLayout(6, 1));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Timer display
        JLabel timerLabel = new JLabel("Time left: " + timeLeft + " seconds", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // Question display
        JLabel questionLabel = new JLabel();
        ButtonGroup optionsGroup = new ButtonGroup();
        JRadioButton[] optionButtons = new JRadioButton[4];

        // Navigation buttons
        JPanel navPanel = new JPanel(new GridLayout(1, 3));
        JButton prevButton = new JButton("Previous");
        JButton nextButton = new JButton("Next");
        JButton submitButton = new JButton("Submit Quiz");

        // Initialize quiz timer
        quizTimer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time left: " + timeLeft + " seconds");

            if (timeLeft <= 0) {
                quizTimer.stop();
                submitQuiz(username, frame);
            }
        });

        // Load question function
        Runnable loadQuestion = () -> {
            questionLabel.setText(questions[currentQuestion][0]);
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(questions[currentQuestion][i + 1]);
                optionButtons[i].setSelected(false);
                if (userAnswers[currentQuestion] != null &&
                        userAnswers[currentQuestion].equals(questions[currentQuestion][i + 1])) {
                    optionButtons[i].setSelected(true);
                }
            }

            prevButton.setEnabled(currentQuestion > 0);
            nextButton.setEnabled(currentQuestion < questions.length - 1);
            submitButton.setEnabled(currentQuestion == questions.length - 1);
        };

        // Create option buttons
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionsGroup.add(optionButtons[i]);
            questionPanel.add(optionButtons[i]);
        }

        // Navigation button actions
        prevButton.addActionListener(e -> {
            saveAnswer(optionButtons);
            currentQuestion--;
            loadQuestion.run();
        });

        nextButton.addActionListener(e -> {
            saveAnswer(optionButtons);
            currentQuestion++;
            loadQuestion.run();
        });

        submitButton.addActionListener(e -> {
            saveAnswer(optionButtons);
            quizTimer.stop();
            submitQuiz(username, frame);
        });

        // Save selected answer
        ActionListener optionListener = e -> {
            for (int i = 0; i < 4; i++) {
                if (optionButtons[i].isSelected()) {
                    userAnswers[currentQuestion] = optionButtons[i].getText();
                    break;
                }
            }
        };

        for (JRadioButton button : optionButtons) {
            button.addActionListener(optionListener);
        }

        navPanel.add(prevButton);
        navPanel.add(nextButton);
        navPanel.add(submitButton);

        mainPanel.add(timerLabel, BorderLayout.NORTH);
        mainPanel.add(questionLabel, BorderLayout.CENTER);
        mainPanel.add(questionPanel, BorderLayout.CENTER);
        mainPanel.add(navPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Load first question and start timer
        loadQuestion.run();
        quizTimer.start();
    }

    private static void saveAnswer(JRadioButton[] optionButtons) {
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                userAnswers[currentQuestion] = optionButtons[i].getText();
                break;
            }
        }
    }

    private static void submitQuiz(String username, JFrame frame) {
        // Calculate score
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (userAnswers[i] != null && userAnswers[i].equals(questions[i][1])) {
                score++;
            }
        }

        // Reset quiz state
        quizTimer.stop();
        timeLeft = 60;
        currentQuestion = 0;
        userAnswers = new String[5];

        // Show results and return to main menu
        JOptionPane.showMessageDialog(frame,
                "Quiz submitted! Your score: " + score + "/" + questions.length);
        frame.dispose();
        showMainMenu(username);
    }
}
