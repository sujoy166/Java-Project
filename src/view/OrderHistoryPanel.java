package view;

import model.Order;
import model.OrderHistory;
import util.UIConstants;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class OrderHistoryPanel extends JPanel {
    private JList<String> orderList;
    private DefaultListModel<String> listModel;
    private JTextArea orderDetailsArea;

    public OrderHistoryPanel() {
        setLayout(new BorderLayout());
        setBackground(UIConstants.CREAM_WHITE);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // Navbar
        JPanel navbar = createNavbar();
        add(navbar, BorderLayout.NORTH);

        // Content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBackground(UIConstants.CREAM_WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Title
        JLabel titleLabel = new JLabel("Order History");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.DEEP_BROWN);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(UIConstants.CREAM_WHITE);
        topPanel.add(titleLabel);
        contentPanel.add(topPanel, BorderLayout.NORTH);

        // Main content with list and details
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(1, 2, 10, 0));
        mainPanel.setBackground(UIConstants.CREAM_WHITE);

        // Left: Order list
        listModel = new DefaultListModel<>();
        orderList = new JList<>(listModel);
        orderList.setFont(UIConstants.FONT_BODY);
        orderList.setBackground(UIConstants.WARM_BEIGE);
        orderList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        orderList.addListSelectionListener(e -> showOrderDetails());

        JScrollPane listScrollPane = new JScrollPane(orderList);
        listScrollPane.setBorder(BorderFactory.createTitledBorder("Orders"));
        mainPanel.add(listScrollPane);

        // Right: Order details
        orderDetailsArea = new JTextArea();
        orderDetailsArea.setEditable(false);
        orderDetailsArea.setFont(UIConstants.FONT_BODY);
        orderDetailsArea.setForeground(UIConstants.DEEP_BROWN);
        orderDetailsArea.setBackground(UIConstants.WARM_BEIGE);
        orderDetailsArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        orderDetailsArea.setLineWrap(true);
        orderDetailsArea.setWrapStyleWord(true);

        JScrollPane detailsScrollPane = new JScrollPane(orderDetailsArea);
        detailsScrollPane.setBorder(BorderFactory.createTitledBorder("Order Details"));
        mainPanel.add(detailsScrollPane);

        contentPanel.add(mainPanel, BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);

        // Load orders
        refresh();
    }

    private void showOrderDetails() {
        int selectedIndex = orderList.getSelectedIndex();
        if (selectedIndex >= 0) {
            List<Order> orders = OrderHistory.getInstance().getAllOrders();
            if (selectedIndex < orders.size()) {
                Order order = orders.get(selectedIndex);
                StringBuilder details = new StringBuilder();
                details.append("Order ID: #").append(order.getOrderId()).append("\n");
                details.append("Date: ").append(order.getFormattedDate()).append("\n");
                details.append("Customer: ").append(order.getCustomerName()).append("\n");
                details.append("Address: ").append(order.getAddress()).append("\n");
                details.append("Phone: ").append(order.getPhone()).append("\n");
                details.append("\n--- Items ---\n");
                
                for (java.util.Map.Entry<model.Product, Integer> entry : order.getItems().entrySet()) {
                    model.Product product = entry.getKey();
                    Integer qty = entry.getValue();
                    details.append(String.format("%s x%d - ৳%.0f\n", product.getName(), qty, product.getPrice() * qty));
                }
                
                details.append("\n--- Total ---\n");
                details.append(String.format("Total: ৳%.0f", order.getTotal()));
                
                orderDetailsArea.setText(details.toString());
            }
        }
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

    public void refresh() {
        listModel.clear();
        orderDetailsArea.setText("");
        
        List<Order> orders = OrderHistory.getInstance().getAllOrders();
        if (orders.isEmpty()) {
            listModel.addElement("No orders yet");
            orderDetailsArea.setText("You haven't placed any orders yet.");
        } else {
            for (Order order : orders) {
                listModel.addElement(order.toString());
            }
        }
    }
}
