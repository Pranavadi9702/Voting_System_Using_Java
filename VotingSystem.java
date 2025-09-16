import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class VotingSystem extends JFrame implements ActionListener {

    private JButton existingUserButton, newUserButton, loginButton, registerButton, votingPortalButton;
    private JTextField usernameField, passwordField, usernameField1, passwordField1, emailField, ageField;
    private JLabel resultLabel;
    private JPanel panel;
    private CardLayout layout;
    private Map<String, User> users; // Keep track of users

    private JButton candidate1Button, candidate2Button, resultButton;
    private int candidate1Votes, candidate2Votes;
    private User currentUser; // Keep track of the current user

    private JButton createBackButton() {
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> layout.show(panel, "Welcome"));
        return backButton;
    }

    public VotingSystem() {
        layout = new CardLayout();
        panel = new JPanel();
        panel.setLayout(layout);
        users = new HashMap<>();

        candidate1Votes = 0;
        candidate2Votes = 0;

        // Welcome Page
        JPanel welcomePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        existingUserButton = new JButton("Existing User");
        existingUserButton.addActionListener(this);
        newUserButton = new JButton("New User");
        newUserButton.addActionListener(this);
        welcomePanel.add(existingUserButton);
        welcomePanel.add(newUserButton);
        panel.add(welcomePanel, "Welcome");

        // Login Page
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        usernameField1 = new JTextField(20);
        passwordField1 = new JPasswordField(20);
        loginButton = new JButton("Login");
        loginButton.addActionListener(this);
        loginPanel.add(new JLabel("Username:"));
        loginPanel.add(usernameField1);
        loginPanel.add(new JLabel("Password:"));
        loginPanel.add(passwordField1);
        loginPanel.add(loginButton);
        loginPanel.add(createBackButton());
        panel.add(loginPanel, "Login");

        // New Registration Page
        JPanel registrationPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        emailField = new JTextField(20);
        ageField = new JTextField(20);
        registerButton = new JButton("Register");
        registerButton.addActionListener(this);
        registrationPanel.add(new JLabel("Username:"));
        registrationPanel.add(usernameField);
        registrationPanel.add(new JLabel("Password:"));
        registrationPanel.add(passwordField);
        registrationPanel.add(new JLabel("Email:"));
        registrationPanel.add(emailField);
        registrationPanel.add(new JLabel("Age:"));
        registrationPanel.add(ageField);
        registrationPanel.add(registerButton);
        registrationPanel.add(createBackButton());
        panel.add(registrationPanel, "Registration");

        // Voting Portal Page
        JPanel votingPortalPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        votingPortalButton = new JButton("Go to Voting");
        votingPortalButton.addActionListener(this);
        votingPortalPanel.add(votingPortalButton);
        votingPortalPanel.add(createBackButton());
        panel.add(votingPortalPanel, "VotingPortal");

        // Voting Page
        JPanel votingPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        candidate1Button = new JButton("Candidate 1");
        candidate1Button.addActionListener(this);
        candidate2Button = new JButton("Candidate 2");
        candidate2Button.addActionListener(this);
        resultButton = new JButton("Show Result");
        resultButton.addActionListener(this);
        resultLabel = new JLabel("Voting Result: Candidate 1 - 0 votes, Candidate 2 - 0 votes");
        votingPanel.add(candidate1Button);
        votingPanel.add(candidate2Button);
        votingPanel.add(resultButton);
        votingPanel.add(resultLabel);
        votingPanel.add(createBackButton());
        panel.add(votingPanel, "Voting");

        layout.show(panel, "Welcome");
        add(panel, BorderLayout.CENTER);

        setTitle("Voting System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == existingUserButton) {
            layout.show(panel, "Login");
        } else if (e.getSource() == newUserButton) {
            layout.show(panel, "Registration");
        } else if (e.getSource() == loginButton) {
            JOptionPane.showMessageDialog(this, "Login successful");
            layout.show(panel, "VotingPortal");
        } else if (e.getSource() == registerButton) {
            try {
                int age = Integer.parseInt(ageField.getText());
                if (age >= 18) {
                    JOptionPane.showMessageDialog(this, "Registration successful!");
                    String username = usernameField.getText();
                    users.put(username, new User(username));
                    currentUser = users.get(username);
                    layout.show(panel, "VotingPortal");
                } else {
                    JOptionPane.showMessageDialog(this, "Age must be 18 or above to register!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid age format!");
            }
        } else if (e.getSource() == votingPortalButton) {
            layout.show(panel, "Voting");
        } else if (e.getSource() == candidate1Button) {
            if (currentUser.hasVoted()) {
                JOptionPane.showMessageDialog(this, "You have already voted!");
            } else {
                candidate1Votes++;
                JOptionPane.showMessageDialog(this, "Vote for Candidate 1 successful!");
                currentUser.setVoted(true);
            }
        } else if (e.getSource() == candidate2Button) {
            if (currentUser.hasVoted()) {
                JOptionPane.showMessageDialog(this, "You have already voted!");
            } else {
                candidate2Votes++;
                JOptionPane.showMessageDialog(this, "Vote for Candidate 2 successful!");
                currentUser.setVoted(true);
            }
        } else if (e.getSource() == resultButton) {
            resultLabel.setText("Voting Result: Candidate 1 - " + candidate1Votes +
                                " votes, Candidate 2 - " + candidate2Votes + " votes");
        }
    }

    public static void main(String[] args) {
        new VotingSystem();
    }
}

class User {
    private String username;
    private boolean hasVoted;

    public User(String username) {
        this.username = username;
        this.hasVoted = false;
    }

    public boolean hasVoted() {
        return hasVoted;
    }

    public void setVoted(boolean voted) {
        this.hasVoted = voted;
    }
}