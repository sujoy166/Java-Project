package view;

import model.Cart;
import model.Product;
import util.UIConstants;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class ProductDetailPanel extends JPanel {
    private static Product selectedProduct;
    private static ProductDetailPanel instance;
    private JLabel imageLabel;
    private JTextArea descriptionArea;
    private JTextArea ingredientsArea;
    private JSpinner qtySpinner;
    private Product lastDisplayedProduct;

    public ProductDetailPanel() {
        instance = this;
        setLayout(new BorderLayout());
        setBackground(UIConstants.CREAM_WHITE);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Update content only if product changed
        if (selectedProduct != null && selectedProduct != lastDisplayedProduct) {
            lastDisplayedProduct = selectedProduct;
            SwingUtilities.invokeLater(() -> refreshContent());
        }
    }

    public void refresh() {
        lastDisplayedProduct = null;  // Force refresh
        repaint();
    }

    private void refreshContent() {
        removeAll();

        // Navbar
        JPanel navbar = createNavbar();
        add(navbar, BorderLayout.NORTH);

        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBackground(UIConstants.CREAM_WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Main content with image and details
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new GridBagLayout());
        mainContent.setBackground(UIConstants.CREAM_WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Image (West)
        imageLabel = new JLabel();
        File imageFile = new File("resources/images/" + selectedProduct.getImagePath());
        if (imageFile.exists()) {
            try {
                ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
                Image scaledImage = icon.getImage().getScaledInstance(240, 240, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(scaledImage));
            } catch (Exception e) {
                imageLabel.setBackground(UIConstants.MUTED_GRAY);
                imageLabel.setOpaque(true);
                imageLabel.setText("Image Error");
                imageLabel.setForeground(Color.WHITE);
            }
        } else {
            imageLabel.setBackground(UIConstants.MUTED_GRAY);
            imageLabel.setOpaque(true);
            imageLabel.setText("No Image");
            imageLabel.setForeground(Color.WHITE);
        }
        imageLabel.setPreferredSize(new Dimension(240, 240));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        mainContent.add(imageLabel, gbc);

        // Details panel (East)
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBackground(UIConstants.CREAM_WHITE);

        // Product name
        JLabel nameLabel = new JLabel(selectedProduct.getName());
        nameLabel.setFont(UIConstants.FONT_TITLE);
        nameLabel.setForeground(UIConstants.DEEP_BROWN);
        detailsPanel.add(nameLabel);

        detailsPanel.add(Box.createVerticalStrut(5));

        // Brand
        JLabel brandLabel = new JLabel("Brand: " + selectedProduct.getBrand());
        brandLabel.setFont(UIConstants.FONT_BODY);
        brandLabel.setForeground(UIConstants.DEEP_BROWN);
        detailsPanel.add(brandLabel);

        // Origin
        JLabel originLabel = new JLabel("From: " + selectedProduct.getOrigin());
        originLabel.setFont(UIConstants.FONT_BODY);
        originLabel.setForeground(UIConstants.DEEP_BROWN);
        detailsPanel.add(originLabel);

        // Category
        JLabel categoryLabel = new JLabel("Category: " + selectedProduct.getCategory());
        categoryLabel.setFont(UIConstants.FONT_BODY);
        categoryLabel.setForeground(UIConstants.DEEP_BROWN);
        detailsPanel.add(categoryLabel);

        detailsPanel.add(Box.createVerticalStrut(15));

        // Price
        JLabel priceLabel = new JLabel(String.format("৳%.0f", selectedProduct.getPrice()));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        priceLabel.setForeground(UIConstants.ACCENT_GOLD);
        detailsPanel.add(priceLabel);

        detailsPanel.add(Box.createVerticalStrut(15));

        // Description
        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(UIConstants.FONT_HEADING);
        descLabel.setForeground(UIConstants.DEEP_BROWN);
        detailsPanel.add(descLabel);

        descriptionArea = new JTextArea(selectedProduct.getDescription());
        descriptionArea.setEditable(false);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(UIConstants.FONT_BODY);
        descriptionArea.setForeground(UIConstants.DEEP_BROWN);
        descriptionArea.setBackground(UIConstants.WARM_BEIGE);
        descriptionArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        descriptionArea.setPreferredSize(new Dimension(300, 80));
        detailsPanel.add(descriptionArea);

        detailsPanel.add(Box.createVerticalStrut(10));

        // Ingredients (collapsible)
        JLabel ingredLabel = new JLabel("Ingredients:");
        ingredLabel.setFont(UIConstants.FONT_HEADING);
        ingredLabel.setForeground(UIConstants.DEEP_BROWN);
        detailsPanel.add(ingredLabel);

        ingredientsArea = new JTextArea(selectedProduct.getIngredients());
        ingredientsArea.setEditable(false);
        ingredientsArea.setLineWrap(true);
        ingredientsArea.setWrapStyleWord(true);
        ingredientsArea.setFont(UIConstants.FONT_SMALL);
        ingredientsArea.setForeground(UIConstants.MUTED_GRAY);
        ingredientsArea.setBackground(UIConstants.WARM_BEIGE);
        ingredientsArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        ingredientsArea.setPreferredSize(new Dimension(300, 60));
        detailsPanel.add(ingredientsArea);

        detailsPanel.add(Box.createVerticalStrut(15));

        // Quantity and Add to Cart
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionPanel.setBackground(UIConstants.CREAM_WHITE);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setFont(UIConstants.FONT_BODY);
        qtyLabel.setForeground(UIConstants.DEEP_BROWN);
        actionPanel.add(qtyLabel);

        qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        qtySpinner.setPreferredSize(new Dimension(60, 30));
        actionPanel.add(qtySpinner);

        JButton addToCartBtn = new JButton("Add to Cart");
        addToCartBtn.setFont(UIConstants.FONT_BODY);
        addToCartBtn.setBackground(UIConstants.ROSE_GOLD);
        addToCartBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(addToCartBtn);
        addToCartBtn.setCursor(UIConstants.HAND_CURSOR);

        addToCartBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int qty = (Integer) qtySpinner.getValue();
                Cart.getInstance().addItem(selectedProduct, qty);
                JOptionPane.showMessageDialog(ProductDetailPanel.this,
                        qty + " item(s) added to cart!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        actionPanel.add(addToCartBtn);

        detailsPanel.add(actionPanel);
        detailsPanel.add(Box.createVerticalGlue());

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        mainContent.add(detailsPanel, gbc);

        contentPanel.add(mainContent, BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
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

    public static void setProduct(Product product) {
        selectedProduct = product;
        if (instance != null) {
            instance.refresh();
        }
    }

    public static ProductDetailPanel getInstance() {
        return instance;
    }
}
