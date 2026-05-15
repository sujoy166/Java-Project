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

public class CatalogPanel extends JPanel {
    private JPanel productGrid;
    private List<Product> currentProducts;
    private JLabel cartBadge;

    public CatalogPanel() {
        setLayout(new BorderLayout());
        setBackground(UIConstants.CREAM_WHITE);

        // Top navbar with navigation
        JPanel navbar = createNavbar();
        add(navbar, BorderLayout.NORTH);

        // Product grid - MUST be initialized before createFilterPanel()
        productGrid = new JPanel();
        productGrid.setLayout(new GridLayout(0, 3, 12, 12));
        productGrid.setBackground(UIConstants.CREAM_WHITE);
        productGrid.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Filter panel
        JPanel filterPanel = createFilterPanel();

        // Container for filter and products
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.setBackground(UIConstants.CREAM_WHITE);
        centerPanel.add(filterPanel, BorderLayout.NORTH);

        // Add product grid with scrolling
        JScrollPane scrollPane = new JScrollPane(productGrid);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // Load all products initially
        refreshProducts(ProductDAO.getAllProducts());
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        updateCartBadge();
    }

    private void updateCartBadge() {
        if (cartBadge != null) {
            int itemCount = Cart.getInstance().getItemCount();
            cartBadge.setText(String.valueOf(itemCount));
            if (itemCount > 0) {
                cartBadge.setForeground(UIConstants.ROSE_GOLD);
            } else {
                cartBadge.setForeground(UIConstants.MUTED_GRAY);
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

        cartBadge = new JLabel("0");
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

    private JPanel createFilterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBackground(UIConstants.SAGE_GREEN);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Search bar
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setForeground(Color.WHITE);
        searchLabel.setFont(UIConstants.FONT_BODY);
        panel.add(searchLabel);

        JTextField searchField = new JTextField(15);
        searchField.setFont(UIConstants.FONT_BODY);
        searchField.setPreferredSize(new Dimension(200, 30));
        panel.add(searchField);

        // Category filter
        JLabel catLabel = new JLabel("Category:");
        catLabel.setForeground(Color.WHITE);
        catLabel.setFont(UIConstants.FONT_BODY);
        panel.add(catLabel);

        JComboBox<String> categoryCombo = new JComboBox<>();
        for (String cat : ProductDAO.getCategories()) {
            categoryCombo.addItem(cat);
        }
        categoryCombo.setFont(UIConstants.FONT_BODY);
        categoryCombo.setPreferredSize(new Dimension(150, 30));
        panel.add(categoryCombo);

        // Origin filter
        JLabel originLabel = new JLabel("Origin:");
        originLabel.setForeground(Color.WHITE);
        originLabel.setFont(UIConstants.FONT_BODY);
        panel.add(originLabel);

        JComboBox<String> originCombo = new JComboBox<>();
        for (String origin : ProductDAO.getOrigins()) {
            originCombo.addItem(origin);
        }
        originCombo.setFont(UIConstants.FONT_BODY);
        originCombo.setPreferredSize(new Dimension(150, 30));
        panel.add(originCombo);

        // Sort by price
        JLabel sortLabel = new JLabel("Sort by Price:");
        sortLabel.setForeground(Color.WHITE);
        sortLabel.setFont(UIConstants.FONT_BODY);
        panel.add(sortLabel);

        JComboBox<String> sortCombo = new JComboBox<>(new String[]{"No Sort", "Low to High", "High to Low"});
        sortCombo.setFont(UIConstants.FONT_BODY);
        sortCombo.setPreferredSize(new Dimension(120, 30));
        panel.add(sortCombo);

        // Action listener for automatic filter updates
        ActionListener filterListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                applyFilters(searchField, categoryCombo, originCombo, sortCombo);
            }
        };

        // Add listeners to all filter components
        searchField.addActionListener(filterListener);
        categoryCombo.addActionListener(filterListener);
        originCombo.addActionListener(filterListener);
        sortCombo.addActionListener(filterListener);

        // Search button
        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(UIConstants.FONT_BODY);
        searchBtn.setBackground(UIConstants.ROSE_GOLD);
        searchBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(searchBtn);
        searchBtn.setCursor(UIConstants.HAND_CURSOR);
        searchBtn.setPreferredSize(new Dimension(100, 30));

        searchBtn.addActionListener(filterListener);
        panel.add(searchBtn);

        return panel;
    }

    private void applyFilters(JTextField searchField, JComboBox<String> categoryCombo, 
                               JComboBox<String> originCombo, JComboBox<String> sortCombo) {
        String searchQuery = searchField.getText().trim();
        String category = (String) categoryCombo.getSelectedItem();
        String origin = (String) originCombo.getSelectedItem();
        String sortOption = (String) sortCombo.getSelectedItem();

        // Start with all products if search is empty, otherwise search
        List<Product> results;
        if (searchQuery.isEmpty()) {
            results = ProductDAO.getAllProducts();
        } else {
            results = ProductDAO.searchByName(searchQuery);
        }

        // Apply category and origin filters
        results = filterByCategoryAndOrigin(results, category, origin);
        
        // Apply sorting
        results = sortProducts(results, sortOption);
        
        // Refresh the display
        refreshProducts(results);
    }

    private List<Product> sortProducts(List<Product> products, String sortOption) {
        if ("Low to High".equals(sortOption)) {
            products.sort((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));
        } else if ("High to Low".equals(sortOption)) {
            products.sort((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()));
        }
        return products;
    }

    private List<Product> filterByCategoryAndOrigin(List<Product> products, String category, String origin) {
        return products.stream()
                .filter(p -> (category == null || category.equals("All Categories") || p.getCategory().equals(category)))
                .filter(p -> (origin == null || origin.equals("All Origins") || p.getOrigin().equals(origin)))
                .collect(java.util.stream.Collectors.toList());
    }

    private void refreshProducts(List<Product> products) {
        productGrid.removeAll();
        currentProducts = products;

        for (Product product : products) {
            ProductCardPanel card = new ProductCardPanel(product);
            productGrid.add(card);
        }

        productGrid.revalidate();
        productGrid.repaint();
    }
}
