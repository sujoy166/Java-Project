package view;

import util.UIConstants;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartPanel extends JPanel {

    public StartPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UIConstants.SOFT_PINK);
        setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

        // App Logo
        JLabel logoLabel = new JLabel("GlowShop");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        logoLabel.setForeground(UIConstants.DEEP_BROWN);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Foreign Skincare Products Store");
        subtitleLabel.setFont(UIConstants.FONT_SMALL);
        subtitleLabel.setForeground(UIConstants.MUTED_GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel taglineLabel = new JLabel("Discover authentic skincare from Korea, Japan, France & more");
        taglineLabel.setFont(UIConstants.FONT_BODY);
        taglineLabel.setForeground(UIConstants.DEEP_BROWN);
        taglineLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(Box.createVerticalStrut(20));
        add(logoLabel);
        add(Box.createVerticalStrut(5));
        add(subtitleLabel);
        add(Box.createVerticalStrut(10));
        add(taglineLabel);
        add(Box.createVerticalStrut(30));

        // Welcome Message
        JLabel welcomeLabel = new JLabel("Welcome to GlowShop!");
        welcomeLabel.setFont(UIConstants.FONT_HEADING);
        welcomeLabel.setForeground(UIConstants.DEEP_BROWN);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(welcomeLabel);

        add(Box.createVerticalStrut(5));

        JLabel messageLabel = new JLabel("Browse premium skincare products from around the world");
        messageLabel.setFont(UIConstants.FONT_SMALL);
        messageLabel.setForeground(UIConstants.MUTED_GRAY);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(messageLabel);

        add(Box.createVerticalStrut(20));

        // Admin Credentials Box
        JPanel adminPanel = new JPanel();
        adminPanel.setLayout(new BoxLayout(adminPanel, BoxLayout.Y_AXIS));
        adminPanel.setBackground(UIConstants.WARM_BEIGE);
        adminPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.ROSE_GOLD, 2),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)));

        JLabel adminTitleLabel = new JLabel("Admin Credentials");
        adminTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        adminTitleLabel.setForeground(UIConstants.DEEP_BROWN);
        adminTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        adminPanel.add(adminTitleLabel);

        adminPanel.add(Box.createVerticalStrut(5));

        JLabel adminUserLabel = new JLabel("Username: admin");
        adminUserLabel.setFont(UIConstants.FONT_SMALL);
        adminUserLabel.setForeground(UIConstants.MUTED_GRAY);
        adminUserLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        adminPanel.add(adminUserLabel);

        JLabel adminPassLabel = new JLabel("Password: admin123");
        adminPassLabel.setFont(UIConstants.FONT_SMALL);
        adminPassLabel.setForeground(UIConstants.MUTED_GRAY);
        adminPassLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        adminPanel.add(adminPassLabel);

        adminPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        adminPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(adminPanel);

        add(Box.createVerticalStrut(20));

        // Login Button
        JButton loginBtn = createPrimaryButton("Sign In");
        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainFrame.navigate("LOGIN");
            }
        });
        add(loginBtn);

        add(Box.createVerticalStrut(15));

        // Register Button
        JButton registerBtn = createSecondaryButton("Create New Account");
        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainFrame.navigate("REGISTER");
            }
        });
        add(registerBtn);

        add(Box.createVerticalStrut(10));

        // Demo Login Info
        JPanel demoPanel = new JPanel();
        demoPanel.setLayout(new BoxLayout(demoPanel, BoxLayout.Y_AXIS));
        demoPanel.setBackground(UIConstants.WARM_BEIGE);
        demoPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        demoPanel.setMaximumSize(new Dimension(350, 80));
        demoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel demoTitleLabel = new JLabel("Try Demo Account:");
        demoTitleLabel.setFont(UIConstants.FONT_BODY);
        demoTitleLabel.setForeground(UIConstants.DEEP_BROWN);
        demoPanel.add(demoTitleLabel);

        demoPanel.add(Box.createVerticalStrut(3));

        JLabel customerLabel = new JLabel("Customer: user / 1234");
        customerLabel.setFont(UIConstants.FONT_SMALL);
        customerLabel.setForeground(UIConstants.MUTED_GRAY);
        demoPanel.add(customerLabel);

        JLabel adminLabel = new JLabel("Admin: admin / admin123");
        adminLabel.setFont(UIConstants.FONT_SMALL);
        adminLabel.setForeground(UIConstants.MUTED_GRAY);
        demoPanel.add(adminLabel);

        add(demoPanel);

        add(Box.createVerticalGlue());
    }

    private JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(250, 50));
        btn.setFont(UIConstants.FONT_BODY);
        btn.setBackground(UIConstants.ROSE_GOLD);
        btn.setForeground(Color.WHITE);
        UIConstants.styleButton(btn);
        btn.setCursor(UIConstants.HAND_CURSOR);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    private JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(250, 50));
        btn.setFont(UIConstants.FONT_BODY);
        btn.setBackground(UIConstants.SAGE_GREEN);
        btn.setForeground(Color.WHITE);
        UIConstants.styleButton(btn);
        btn.setCursor(UIConstants.HAND_CURSOR);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }
}
