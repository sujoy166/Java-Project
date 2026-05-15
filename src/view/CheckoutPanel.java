package view;

import model.Cart;
import model.Order;
import model.OrderHistory;
import util.UIConstants;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Random;

public class CheckoutPanel extends JPanel {
    private JTextArea orderSummaryArea;
    private JTextField nameField;
    private JTextField addressField;
    private JTextField phoneField;
    private JLabel totalLabel;

    public CheckoutPanel() {
        setLayout(new BorderLayout());
        setBackground(UIConstants.CREAM_WHITE);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // Navbar
        JPanel navbar = createNavbar();
        add(navbar, BorderLayout.NORTH);

        // Content panel with vertical layout
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(UIConstants.CREAM_WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Title
        JLabel titleLabel = new JLabel("Checkout");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.DEEP_BROWN);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(titleLabel);

        contentPanel.add(Box.createVerticalStrut(20));

        // Order summary
        JLabel summaryLabel = new JLabel("Order Summary:");
        summaryLabel.setFont(UIConstants.FONT_HEADING);
        summaryLabel.setForeground(UIConstants.DEEP_BROWN);
        summaryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(summaryLabel);

        orderSummaryArea = new JTextArea();
        orderSummaryArea.setEditable(false);
        orderSummaryArea.setFont(UIConstants.FONT_BODY);
        orderSummaryArea.setForeground(UIConstants.DEEP_BROWN);
        orderSummaryArea.setBackground(UIConstants.WARM_BEIGE);
        orderSummaryArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        orderSummaryArea.setLineWrap(true);
        orderSummaryArea.setWrapStyleWord(true);
        orderSummaryArea.setPreferredSize(new Dimension(400, 100));

        JScrollPane scrollPane = new JScrollPane(orderSummaryArea);
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        contentPanel.add(scrollPane);

        contentPanel.add(Box.createVerticalStrut(15));

        // Total - will be updated dynamically
        totalLabel = new JLabel("Total: ৳0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(UIConstants.ACCENT_GOLD);
        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(totalLabel);

        contentPanel.add(Box.createVerticalStrut(20));

        // Customer details form
        contentPanel.add(createFormField("Full Name:", nameField = new JTextField()));
        contentPanel.add(createFormField("Delivery Address:", addressField = new JTextField()));
        contentPanel.add(createFormField("Phone Number:", phoneField = new JTextField()));

        contentPanel.add(Box.createVerticalStrut(20));

        // Confirm button
        JButton confirmBtn = new JButton("Confirm Order");
        confirmBtn.setMaximumSize(new Dimension(150, 40));
        confirmBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirmBtn.setFont(UIConstants.FONT_BODY);
        confirmBtn.setBackground(UIConstants.ROSE_GOLD);
        confirmBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(confirmBtn);
        confirmBtn.setCursor(UIConstants.HAND_CURSOR);

        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performCheckout();
            }
        });
        contentPanel.add(confirmBtn);

        contentPanel.add(Box.createVerticalGlue());

        // Load order summary
        loadOrderSummary();

        // Add content panel to main panel
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createNavbar() {
        JPanel navbar = new JPanel();
        navbar.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        navbar.setBackground(UIConstants.SAGE_GREEN);
        navbar.setPreferredSize(new Dimension(0, 60));

        JLabel logoLabel = new JLabel("GlowShop");
        logoLabel.setFont(UIConstants.FONT_HEADING);
        logoLabel.setForeground(Color.WHITE);
        navbar.add(logoLabel);

        navbar.add(Box.createHorizontalStrut(30));

        JButton homeBtn = createNavButton("Home");
        homeBtn.addActionListener(e -> MainFrame.navigate("DASHBOARD"));
        navbar.add(homeBtn);

        JButton catalogBtn = createNavButton("Catalog");
        catalogBtn.addActionListener(e -> MainFrame.navigate("CATALOG"));
        navbar.add(catalogBtn);

        JButton cartBtn = createNavButton("Cart");
        cartBtn.addActionListener(e -> MainFrame.navigate("CART"));
        navbar.add(cartBtn);

        JLabel cartBadge = new JLabel("0");
        cartBadge.setFont(UIConstants.FONT_SMALL);
        cartBadge.setForeground(UIConstants.MUTED_GRAY);
        navbar.add(cartBadge);

        JButton orderHistoryBtn = createNavButton("Orders");
        orderHistoryBtn.addActionListener(e -> MainFrame.navigate("ORDER_HISTORY"));
        navbar.add(orderHistoryBtn);

        navbar.add(Box.createHorizontalGlue());

        JButton logoutBtn = createNavButton("Logout");
        logoutBtn.addActionListener(e -> MainFrame.navigate("LOGIN"));
        navbar.add(logoutBtn);

        return navbar;
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(UIConstants.FONT_BODY);
        btn.setForeground(Color.WHITE);
        btn.setBackground(UIConstants.SAGE_GREEN);
        UIConstants.styleButton(btn);
        btn.setCursor(UIConstants.HAND_CURSOR);
        return btn;
    }

    private JPanel createFormField(String label, JTextField field) {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBackground(UIConstants.CREAM_WHITE);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        JLabel labelComponent = new JLabel(label);
        labelComponent.setFont(UIConstants.FONT_BODY);
        labelComponent.setForeground(UIConstants.DEEP_BROWN);
        labelComponent.setPreferredSize(new Dimension(140, 25));

        field.setFont(UIConstants.FONT_BODY);
        field.setPreferredSize(new Dimension(300, 30));

        panel.add(labelComponent);
        panel.add(field);
        return panel;
    }

    private void loadOrderSummary() {
        StringBuilder sb = new StringBuilder();
        for (java.util.Map.Entry<model.Product, Integer> entry : Cart.getInstance().getItems().entrySet()) {
            model.Product product = entry.getKey();
            Integer qty = entry.getValue();
            sb.append(String.format("%s x%d - ৳%.0f\n", product.getName(), qty, product.getPrice() * qty));
        }
        orderSummaryArea.setText(sb.toString());
    }

    private void performCheckout() {
        String name = nameField.getText().trim();
        String address = addressField.getText().trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Generate order ID
        int orderId = 10000 + new Random().nextInt(90000);
        
        // Get current cart items and total before clearing
        HashMap<model.Product, Integer> orderItems = new HashMap<>(Cart.getInstance().getItems());
        double orderTotal = Cart.getInstance().getTotal();

        // Save order to history
        Order order = new Order(orderId, name, address, phone, orderItems, orderTotal);
        OrderHistory.getInstance().addOrder(order);

        String message = String.format("Order #%d confirmed!\n\nCustomer: %s\nAddress: %s\nPhone: %s\n\nTotal: ৳%.0f\n\nThank you for your purchase!",
                orderId, name, address, phone, orderTotal);

        JOptionPane.showMessageDialog(this, message, "Order Confirmed", JOptionPane.INFORMATION_MESSAGE);

        // Clear cart and navigate back
        Cart.getInstance().clearCart();
        nameField.setText("");
        addressField.setText("");
        phoneField.setText("");
        MainFrame.navigate("DASHBOARD");
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        loadOrderSummary();
        updateTotal();
    }

    public void refresh() {
        loadOrderSummary();
        updateTotal();
        revalidate();
        repaint();
    }

    private void updateTotal() {
        if (totalLabel != null) {
            totalLabel.setText(String.format("Total: ৳%.0f", Cart.getInstance().getTotal()));
        }
    }
}
