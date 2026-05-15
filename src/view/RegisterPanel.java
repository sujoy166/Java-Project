package view;

import dao.UserDAO;
import model.User;
import util.UIConstants;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JTextField emailField;

    public RegisterPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UIConstants.SOFT_PINK);
        setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        // Title
        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.DEEP_BROWN);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Join GlowShop today");
        subtitleLabel.setFont(UIConstants.FONT_SMALL);
        subtitleLabel.setForeground(UIConstants.MUTED_GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(titleLabel);
        add(Box.createVerticalStrut(3));
        add(subtitleLabel);
        add(Box.createVerticalStrut(30));

        // Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(UIConstants.FONT_BODY);
        usernameLabel.setForeground(UIConstants.DEEP_BROWN);
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(250, 35));
        usernameField.setFont(UIConstants.FONT_BODY);
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(usernameField);
        add(Box.createVerticalStrut(10));

        // Email
        JLabel emailLabel = new JLabel("Email Address:");
        emailLabel.setFont(UIConstants.FONT_BODY);
        emailLabel.setForeground(UIConstants.DEEP_BROWN);
        emailLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(250, 35));
        emailField.setFont(UIConstants.FONT_BODY);
        emailField.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(emailField);
        add(Box.createVerticalStrut(10));

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(UIConstants.FONT_BODY);
        passwordLabel.setForeground(UIConstants.DEEP_BROWN);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(250, 35));
        passwordField.setFont(UIConstants.FONT_BODY);
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(passwordField);
        add(Box.createVerticalStrut(10));

        // Confirm Password
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(UIConstants.FONT_BODY);
        confirmLabel.setForeground(UIConstants.DEEP_BROWN);
        confirmLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(confirmLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setMaximumSize(new Dimension(250, 35));
        confirmPasswordField.setFont(UIConstants.FONT_BODY);
        confirmPasswordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(confirmPasswordField);
        add(Box.createVerticalStrut(20));

        // Register button
        JButton registerBtn = new JButton("Create Account");
        registerBtn.setMaximumSize(new Dimension(250, 40));
        registerBtn.setFont(UIConstants.FONT_BODY);
        registerBtn.setBackground(UIConstants.ROSE_GOLD);
        registerBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(registerBtn);
        registerBtn.setCursor(UIConstants.HAND_CURSOR);
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performRegistration();
            }
        });
        add(registerBtn);

        add(Box.createVerticalStrut(15));

        // Back to Login
        JButton backBtn = new JButton("Already have an account? Sign In");
        backBtn.setMaximumSize(new Dimension(250, 35));
        backBtn.setFont(UIConstants.FONT_SMALL);
        backBtn.setBackground(Color.LIGHT_GRAY);
        backBtn.setForeground(UIConstants.DEEP_BROWN);
        UIConstants.styleButton(backBtn);
        backBtn.setCursor(UIConstants.HAND_CURSOR);
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        backBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
                MainFrame.navigate("LOGIN");
            }
        });
        add(backBtn);

        add(Box.createVerticalGlue());
    }

    private void performRegistration() {
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        // Validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (username.length() < 3) {
            JOptionPane.showMessageDialog(this, "Username must be at least 3 characters!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (password.length() < 4) {
            JOptionPane.showMessageDialog(this, "Password must be at least 4 characters!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (UserDAO.userExists(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists! Please choose another.",
                    "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Register the user
        if (UserDAO.registerUser(username, password)) {
            JOptionPane.showMessageDialog(this,
                    "Account created successfully!\n\nUsername: " + username + "\n\nYou can now sign in.",
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE);

            clearForm();
            MainFrame.navigate("LOGIN");
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed! Please try again.",
                    "Registration Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        usernameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        confirmPasswordField.setText("");
    }
}
