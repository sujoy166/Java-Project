package view;

import dao.ProductDAO;
import model.Cart;
import model.Product;
import util.UIConstants;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class DashboardPanel extends JPanel {
    private JLabel cartBadge;

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(UIConstants.CREAM_WHITE);

        // Navbar
        JPanel navbar = createNavbar();
        add(navbar, BorderLayout.NORTH);

        // Featured products panel
        JPanel featuredPanel = createFeaturedProducts();
        add(new JScrollPane(featuredPanel), BorderLayout.CENTER);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        updateCartBadge();
    }

    private void updateCartBadge() {
        int itemCount = Cart.getInstance().getItemCount();
        cartBadge.setText(String.valueOf(itemCount));
        if (itemCount > 0) {
            cartBadge.setForeground(UIConstants.ROSE_GOLD);
        } else {
            cartBadge.setForeground(UIConstants.MUTED_GRAY);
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

        cartBadge = new JLabel("0");
        cartBadge.setFont(UIConstants.FONT_SMALL);
        cartBadge.setForeground(UIConstants.ROSE_GOLD);
        navbar.add(cartBadge);

        JButton orderHistoryBtn = createNavButton("Orders");
        orderHistoryBtn.addActionListener(e -> MainFrame.navigate("ORDER_HISTORY"));
        navbar.add(orderHistoryBtn);

        navbar.add(Box.createHorizontalGlue());

        JButton logoutBtn = createNavButton("Logout");
        logoutBtn.addActionListener(e -> {
            MainFrame.navigate("LOGIN");
        });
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

    private JPanel createFeaturedProducts() {
        JPanel container = new JPanel();
        container.setLayout(new BorderLayout());
        container.setBackground(UIConstants.CREAM_WHITE);
        container.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Featured Products");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.DEEP_BROWN);
        container.add(titleLabel, BorderLayout.NORTH);

        JPanel productGrid = new JPanel();
        productGrid.setLayout(new GridLayout(2, 3, 12, 12));
        productGrid.setBackground(UIConstants.CREAM_WHITE);

        List<Product> topProducts = ProductDAO.getTopProducts(6);
        for (Product product : topProducts) {
            ProductCardPanel card = new ProductCardPanel(product);
            productGrid.add(card);
        }

        container.add(productGrid, BorderLayout.CENTER);
        return container;
    }
}
