package view;

import dao.ProductDAO;
import model.Product;
import util.UIConstants;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;

public class AdminPanel extends JPanel {
    private JList<Product> productList;
    private JTextField nameField;
    private JComboBox<String> brandCombo;
    private JComboBox<String> originCombo;
    private JComboBox<String> categoryCombo;
    private JTextField priceField;
    private JTextField stockField;
    private JTextArea descriptionArea;
    private JTextArea ingredientsArea;
    private DefaultListModel<Product> listModel;
    private Product selectedProduct;
    private JLabel statsLabel;

    public AdminPanel() {
        setLayout(new BorderLayout());
        setBackground(UIConstants.CREAM_WHITE);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // Top section: navbar + quick entry + stats
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(UIConstants.CREAM_WHITE);

        // Top navbar
        JPanel navbar = createNavbar();
        topPanel.add(navbar);

        // Quick product entry bar
        JPanel quickEntryBar = createQuickEntryBar();
        topPanel.add(quickEntryBar);

        // Stats panel
        statsLabel = new JLabel("Total Products: 0 | Admin Dashboard");
        statsLabel.setFont(UIConstants.FONT_SMALL);
        statsLabel.setForeground(UIConstants.MUTED_GRAY);
        statsLabel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        topPanel.add(statsLabel);

        add(topPanel, BorderLayout.NORTH);

        // Main content panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(UIConstants.CREAM_WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Main content: left panel (product list) and right panel (form)
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setBackground(UIConstants.CREAM_WHITE);

        // Left panel - Product list
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setBackground(UIConstants.CREAM_WHITE);

        JLabel listLabel = new JLabel("Products");
        listLabel.setFont(UIConstants.FONT_HEADING);
        listLabel.setForeground(UIConstants.DEEP_BROWN);
        
        JPanel leftTopPanel = new JPanel();
        leftTopPanel.setLayout(new BorderLayout());
        leftTopPanel.setBackground(UIConstants.CREAM_WHITE);
        leftTopPanel.add(listLabel, BorderLayout.WEST);
        
        JButton addNewBtn = new JButton("+ Add New Product");
        addNewBtn.setFont(UIConstants.FONT_SMALL);
        addNewBtn.setBackground(UIConstants.SAGE_GREEN);
        addNewBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(addNewBtn);
        addNewBtn.setCursor(UIConstants.HAND_CURSOR);
        addNewBtn.addActionListener(e -> addNewProduct());
        leftTopPanel.add(addNewBtn, BorderLayout.EAST);
        
        leftPanel.add(leftTopPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        for (Product p : ProductDAO.getAllProducts()) {
            listModel.addElement(p);
        }

        productList = new JList<>(listModel);
        productList.setFont(UIConstants.FONT_BODY);
        productList.setBackground(UIConstants.WARM_BEIGE);
        productList.setSelectionBackground(UIConstants.ROSE_GOLD);

        productList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectedProduct = productList.getSelectedValue();
                if (selectedProduct != null) {
                    populateForm(selectedProduct);
                }
            }
        });

        JScrollPane listScroll = new JScrollPane(productList);
        leftPanel.add(listScroll, BorderLayout.CENTER);

        // Right panel - Product form
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(UIConstants.CREAM_WHITE);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel formLabel = new JLabel("Product Details");
        formLabel.setFont(UIConstants.FONT_HEADING);
        formLabel.setForeground(UIConstants.DEEP_BROWN);
        rightPanel.add(formLabel);

        rightPanel.add(Box.createVerticalStrut(10));

        // Form fields
        nameField = addFormField(rightPanel, "Product Name:");
        brandCombo = addComboBoxField(rightPanel, "Brand:", getBrands());
        originCombo = addComboBoxField(rightPanel, "Origin:", ProductDAO.getOrigins());
        categoryCombo = addComboBoxField(rightPanel, "Category:", ProductDAO.getCategories());
        priceField = addFormField(rightPanel, "Price:");
        stockField = addFormField(rightPanel, "Stock:");

        rightPanel.add(new JLabel("Description:"));
        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setFont(UIConstants.FONT_SMALL);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        rightPanel.add(descScroll);

        rightPanel.add(new JLabel("Ingredients:"));
        ingredientsArea = new JTextArea(3, 20);
        ingredientsArea.setFont(UIConstants.FONT_SMALL);
        ingredientsArea.setLineWrap(true);
        ingredientsArea.setWrapStyleWord(true);
        JScrollPane ingredScroll = new JScrollPane(ingredientsArea);
        rightPanel.add(ingredScroll);

        rightPanel.add(Box.createVerticalStrut(10));

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setBackground(UIConstants.CREAM_WHITE);

        JButton saveBtn = new JButton("Save");
        saveBtn.setFont(UIConstants.FONT_BODY);
        saveBtn.setBackground(UIConstants.SAGE_GREEN);
        saveBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(saveBtn);
        saveBtn.setCursor(UIConstants.HAND_CURSOR);
        saveBtn.addActionListener(e -> saveProduct());

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setFont(UIConstants.FONT_BODY);
        deleteBtn.setBackground(UIConstants.ROSE_GOLD);
        deleteBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(deleteBtn);
        deleteBtn.setCursor(UIConstants.HAND_CURSOR);
        deleteBtn.addActionListener(e -> deleteProduct());

        JButton clearBtn = new JButton("Clear Form");
        clearBtn.setFont(UIConstants.FONT_BODY);
        clearBtn.setBackground(UIConstants.MUTED_GRAY);
        clearBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(clearBtn);
        clearBtn.setCursor(UIConstants.HAND_CURSOR);
        clearBtn.addActionListener(e -> clearForm());

        buttonPanel.add(saveBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);

        rightPanel.add(buttonPanel);
        rightPanel.add(Box.createVerticalGlue());

        splitPane.setLeftComponent(new JScrollPane(leftPanel));
        splitPane.setRightComponent(rightPanel);
        splitPane.setDividerLocation(250);

        mainPanel.add(splitPane, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createNavbar() {
        JPanel navbar = new JPanel();
        navbar.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        navbar.setBackground(UIConstants.SAGE_GREEN);
        navbar.setPreferredSize(new Dimension(0, 60));

        JLabel titleLabel = new JLabel("GlowShop Admin Panel");
        titleLabel.setFont(UIConstants.FONT_HEADING);
        titleLabel.setForeground(Color.WHITE);
        navbar.add(titleLabel);

        navbar.add(Box.createHorizontalGlue());

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Arial", Font.BOLD, 14));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBackground(UIConstants.ROSE_GOLD);
        logoutBtn.setPreferredSize(new Dimension(100, 40));
        UIConstants.styleButton(logoutBtn);
        logoutBtn.setCursor(UIConstants.HAND_CURSOR);
        logoutBtn.addActionListener(e -> MainFrame.navigate("LOGIN"));
        navbar.add(logoutBtn);

        return navbar;
    }

    private JPanel createQuickEntryBar() {
        JPanel quickBar = new JPanel();
        quickBar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 8));
        quickBar.setBackground(UIConstants.WARM_BEIGE);
        quickBar.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        JLabel quickLabel = new JLabel("Quick Add Product:");
        quickLabel.setFont(new Font("Arial", Font.BOLD, 12));
        quickLabel.setForeground(UIConstants.DEEP_BROWN);
        quickBar.add(quickLabel);

        // Quick Name field
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(UIConstants.FONT_SMALL);
        nameLabel.setForeground(UIConstants.DEEP_BROWN);
        JTextField quickNameField = new JTextField(12);
        quickNameField.setFont(UIConstants.FONT_SMALL);
        quickBar.add(nameLabel);
        quickBar.add(quickNameField);

        // Quick Price field
        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setFont(UIConstants.FONT_SMALL);
        priceLabel.setForeground(UIConstants.DEEP_BROWN);
        JTextField quickPriceField = new JTextField(8);
        quickPriceField.setFont(UIConstants.FONT_SMALL);
        quickBar.add(priceLabel);
        quickBar.add(quickPriceField);

        // Quick Description field
        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(UIConstants.FONT_SMALL);
        descLabel.setForeground(UIConstants.DEEP_BROWN);
        JTextField quickDescField = new JTextField(20);
        quickDescField.setFont(UIConstants.FONT_SMALL);
        quickBar.add(descLabel);
        quickBar.add(quickDescField);

        // Quick Add button
        JButton quickAddBtn = new JButton("Add");
        quickAddBtn.setFont(UIConstants.FONT_SMALL);
        quickAddBtn.setBackground(UIConstants.SAGE_GREEN);
        quickAddBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(quickAddBtn);
        quickAddBtn.setCursor(UIConstants.HAND_CURSOR);
        quickAddBtn.addActionListener(e -> {
            String name = quickNameField.getText().trim();
            String priceStr = quickPriceField.getText().trim();
            String description = quickDescField.getText().trim();

            if (name.isEmpty() || priceStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name and Price are required!", 
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                double price = Double.parseDouble(priceStr);
                if (price <= 0) {
                    JOptionPane.showMessageDialog(this, "Price must be greater than 0!", 
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Create product with quick fields
                int newId = ProductDAO.getNextId();
                Product newProduct = new Product(newId, name, "GlowShop", "Korea", "Premium", 
                        description, "Natural Ingredients", price, 100, "default.png");
                ProductDAO.addProduct(newProduct);
                listModel.addElement(newProduct);
                
                JOptionPane.showMessageDialog(this, "Product added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Clear quick entry fields
                quickNameField.setText("");
                quickPriceField.setText("");
                quickDescField.setText("");
                
                // Refresh the product list
                refresh();
                nameField.requestFocus();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid price format!", 
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        quickBar.add(quickAddBtn);

        return quickBar;
    }

    private void addNewProduct() {
        clearForm();
        selectedProduct = null;
        productList.clearSelection();
        nameField.requestFocus();
    }

    public void refresh() {
        listModel.clear();
        for (Product p : ProductDAO.getAllProducts()) {
            listModel.addElement(p);
        }
        updateStats();
    }

    private void updateStats() {
        if (statsLabel != null) {
            int totalProducts = ProductDAO.getAllProducts().size();
            statsLabel.setText("Total Products: " + totalProducts + " | Admin Dashboard");
        }
    }

    private JTextField addFormField(JPanel panel, String label) {
        JPanel fieldPanel = new JPanel();
        fieldPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 2));
        fieldPanel.setBackground(UIConstants.CREAM_WHITE);

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(UIConstants.FONT_BODY);
        labelComp.setForeground(UIConstants.DEEP_BROWN);
        labelComp.setPreferredSize(new Dimension(100, 25));

        JTextField field = new JTextField(15);
        field.setFont(UIConstants.FONT_BODY);

        fieldPanel.add(labelComp);
        fieldPanel.add(field);
        panel.add(fieldPanel);

        return field;
    }

    private JComboBox<String> addComboBoxField(JPanel panel, String label, List<String> options) {
        JPanel fieldPanel = new JPanel();
        fieldPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 2));
        fieldPanel.setBackground(UIConstants.CREAM_WHITE);

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(UIConstants.FONT_BODY);
        labelComp.setForeground(UIConstants.DEEP_BROWN);
        labelComp.setPreferredSize(new Dimension(100, 25));

        JComboBox<String> combo = new JComboBox<>(options.toArray(new String[0]));
        combo.setFont(UIConstants.FONT_BODY);
        combo.setPreferredSize(new Dimension(170, 25));

        fieldPanel.add(labelComp);
        fieldPanel.add(combo);
        panel.add(fieldPanel);

        return combo;
    }

    private List<String> getBrands() {
        List<String> brands = new ArrayList<>();
        ProductDAO.getAllProducts().stream()
                .map(Product::getBrand)
                .distinct()
                .forEach(brands::add);
        return brands;
    }

    private void populateForm(Product product) {
        nameField.setText(product.getName());
        brandCombo.setSelectedItem(product.getBrand());
        originCombo.setSelectedItem(product.getOrigin());
        categoryCombo.setSelectedItem(product.getCategory());
        priceField.setText(String.valueOf(product.getPrice()));
        stockField.setText(String.valueOf(product.getStock()));
        descriptionArea.setText(product.getDescription());
        ingredientsArea.setText(product.getIngredients());
    }

    private void saveProduct() {
        try {
            String name = nameField.getText().trim();
            String brand = (String) brandCombo.getSelectedItem();
            String origin = (String) originCombo.getSelectedItem();
            String category = (String) categoryCombo.getSelectedItem();
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());
            String description = descriptionArea.getText().trim();
            String ingredients = ingredientsArea.getText().trim();

            if (name.isEmpty() || brand == null || brand.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name and Brand are required!", 
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (selectedProduct != null) {
                // Update existing
                selectedProduct.setName(name);
                selectedProduct.setBrand(brand);
                selectedProduct.setOrigin(origin);
                selectedProduct.setCategory(category);
                selectedProduct.setPrice(price);
                selectedProduct.setStock(stock);
                selectedProduct.setDescription(description);
                selectedProduct.setIngredients(ingredients);
                ProductDAO.updateProduct(selectedProduct);
                JOptionPane.showMessageDialog(this, "Product updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                // Add new
                int newId = ProductDAO.getNextId();
                Product newProduct = new Product(newId, name, brand, origin, category, 
                        description, ingredients, price, stock, "default.png");
                ProductDAO.addProduct(newProduct);
                listModel.addElement(newProduct);
                JOptionPane.showMessageDialog(this, "Product added!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }

            clearForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid price or stock!", 
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteProduct() {
        if (selectedProduct == null) {
            JOptionPane.showMessageDialog(this, "Select a product to delete!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            ProductDAO.deleteProduct(selectedProduct.getId());
            listModel.removeElement(selectedProduct);
            selectedProduct = null;
            clearForm();
            JOptionPane.showMessageDialog(this, "Product deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void clearForm() {
        nameField.setText("");
        brandCombo.setSelectedIndex(0);
        originCombo.setSelectedIndex(0);
        categoryCombo.setSelectedIndex(0);
        priceField.setText("");
        stockField.setText("");
        descriptionArea.setText("");
        ingredientsArea.setText("");
        selectedProduct = null;
        productList.clearSelection();
    }
}
