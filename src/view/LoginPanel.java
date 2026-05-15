package view;

import dao.UserDAO;
import model.User;
import util.UIConstants;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;
    private User currentUser;

    public LoginPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UIConstants.SOFT_PINK);
        setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        // Title
        JLabel titleLabel = new JLabel("Sign In");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.DEEP_BROWN);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Welcome back to GlowShop");
        subtitleLabel.setFont(UIConstants.FONT_SMALL);
        subtitleLabel.setForeground(UIConstants.MUTED_GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(UIConstants.FONT_BODY);
        usernameLabel.setForeground(UIConstants.DEEP_BROWN);
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(250, 35));
        usernameField.setFont(UIConstants.FONT_BODY);
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(UIConstants.FONT_BODY);
        passwordLabel.setForeground(UIConstants.DEEP_BROWN);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(250, 35));
        passwordField.setFont(UIConstants.FONT_BODY);
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Role selector
        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(UIConstants.FONT_BODY);
        roleLabel.setForeground(UIConstants.DEEP_BROWN);
        roleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        roleCombo = new JComboBox<>(new String[]{"CUSTOMER", "ADMIN"});
        roleCombo.setMaximumSize(new Dimension(250, 35));
        roleCombo.setFont(UIConstants.FONT_BODY);
        roleCombo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setMaximumSize(new Dimension(250, 40));
        loginButton.setFont(UIConstants.FONT_BODY);
        loginButton.setBackground(UIConstants.ROSE_GOLD);
        loginButton.setForeground(Color.WHITE);
        UIConstants.styleButton(loginButton);
        loginButton.setCursor(UIConstants.HAND_CURSOR);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });

        add(Box.createVerticalStrut(20));
        add(titleLabel);
        add(Box.createVerticalStrut(3));
        add(subtitleLabel);
        add(Box.createVerticalStrut(30));
        add(usernameLabel);
        add(Box.createVerticalStrut(8));
        add(usernameField);
        add(Box.createVerticalStrut(20));
        add(passwordLabel);
        add(Box.createVerticalStrut(8));
        add(passwordField);
        add(Box.createVerticalStrut(20));
        add(roleLabel);
        add(Box.createVerticalStrut(8));
        add(roleCombo);
        add(Box.createVerticalStrut(30));
        add(loginButton);
        add(Box.createVerticalStrut(15));

        // Register link
        JButton registerLink = new JButton("Don't have an account? Create one");
        registerLink.setMaximumSize(new Dimension(250, 35));
        registerLink.setFont(UIConstants.FONT_SMALL);
        registerLink.setBackground(Color.LIGHT_GRAY);
        registerLink.setForeground(UIConstants.DEEP_BROWN);
        UIConstants.styleButton(registerLink);
        registerLink.setCursor(UIConstants.HAND_CURSOR);
        registerLink.setAlignmentX(Component.CENTER_ALIGNMENT);

        registerLink.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                usernameField.setText("");
                passwordField.setText("");
                MainFrame.navigate("REGISTER");
            }
        });
        add(registerLink);

        add(Box.createVerticalGlue());
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String selectedRole = (String) roleCombo.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and password cannot be empty!", 
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate credentials
        if (!UserDAO.validateUser(username, password)) {
            JOptionPane.showMessageDialog(this, "Invalid username or password!", 
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if role matches
        String userRole = UserDAO.getUserRole(username);
        if (!selectedRole.equals(userRole)) {
            JOptionPane.showMessageDialog(this, 
                    "This account is not registered as " + selectedRole + ". " +
                    "This is a " + userRole + " account.", 
                    "Role Mismatch", JOptionPane.ERROR_MESSAGE);
            return;
        }

        currentUser = new User(username, password, selectedRole);
        usernameField.setText("");
        passwordField.setText("");

        if ("ADMIN".equals(selectedRole)) {
            MainFrame.navigate("ADMIN");
        } else {
            MainFrame.navigate("DASHBOARD");
        }
    }

    private boolean validateCredentials(String username, String password) {
        // Use UserDAO to validate credentials
        return UserDAO.validateUser(username, password);
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
