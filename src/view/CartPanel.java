package view;

import model.Cart;
import model.Product;
import util.UIConstants;
import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CartPanel extends JPanel {
    private JTable cartTable;
    private CartTableModel tableModel;
    private JLabel totalLabel;

    public CartPanel() {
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
        JLabel titleLabel = new JLabel("Shopping Cart");
        titleLabel.setFont(UIConstants.FONT_TITLE);
        titleLabel.setForeground(UIConstants.DEEP_BROWN);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(UIConstants.CREAM_WHITE);
        topPanel.add(titleLabel);
        contentPanel.add(topPanel, BorderLayout.NORTH);

        // Table
        tableModel = new CartTableModel();
        cartTable = new JTable(tableModel);
        cartTable.setRowHeight(40);
        cartTable.setFont(UIConstants.FONT_BODY);
        cartTable.setBackground(UIConstants.WARM_BEIGE);
        cartTable.setGridColor(UIConstants.MUTED_GRAY);

        // Set up Remove button column
        cartTable.getColumn("Remove").setCellRenderer(new ButtonRenderer());
        cartTable.getColumn("Remove").setCellEditor(new ButtonEditor(new JCheckBox(), tableModel));

        JScrollPane scrollPane = new JScrollPane(cartTable);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with total and buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.setBackground(UIConstants.CREAM_WHITE);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JPanel totalPanel = new JPanel();
        totalPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.setBackground(UIConstants.CREAM_WHITE);

        totalLabel = new JLabel("Total: ৳0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(UIConstants.ACCENT_GOLD);
        totalPanel.add(totalLabel);

        bottomPanel.add(totalPanel, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(UIConstants.CREAM_WHITE);

        JButton continueBuyingBtn = new JButton("Continue Shopping");
        continueBuyingBtn.setFont(UIConstants.FONT_BODY);
        continueBuyingBtn.setBackground(UIConstants.MUTED_GRAY);
        continueBuyingBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(continueBuyingBtn);
        continueBuyingBtn.setCursor(UIConstants.HAND_CURSOR);
        continueBuyingBtn.addActionListener(e -> MainFrame.navigate("CATALOG"));

        JButton checkoutBtn = new JButton("Checkout");
        checkoutBtn.setFont(UIConstants.FONT_BODY);
        checkoutBtn.setBackground(UIConstants.ROSE_GOLD);
        checkoutBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(checkoutBtn);
        checkoutBtn.setCursor(UIConstants.HAND_CURSOR);
        checkoutBtn.addActionListener(e -> {
            if (Cart.getInstance().isEmpty()) {
                JOptionPane.showMessageDialog(CartPanel.this,
                        "Cart is empty! Add items before checkout.",
                        "Empty Cart",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                MainFrame.navigate("CHECKOUT");
            }
        });

        buttonPanel.add(continueBuyingBtn);
        buttonPanel.add(checkoutBtn);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        contentPanel.add(bottomPanel, BorderLayout.SOUTH);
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

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        tableModel.fireTableDataChanged();
        updateTotal();
    }

    public void refresh() {
        tableModel.fireTableDataChanged();
        updateTotal();
        revalidate();
        repaint();
    }

    private void updateTotal() {
        double total = Cart.getInstance().getTotal();
        totalLabel.setText(String.format("Total: ৳%.0f", total));
    }

    class CartTableModel extends AbstractTableModel {
        private String[] columns = {"Product", "Brand", "Price", "Qty", "Subtotal", "Remove"};

        @Override
        public int getRowCount() {
            return Cart.getInstance().getItems().size();
        }

        @Override
        public int getColumnCount() {
            return columns.length;
        }

        @Override
        public String getColumnName(int col) {
            return columns[col];
        }

        @Override
        public Object getValueAt(int row, int col) {
            List<Product> products = new ArrayList<>(Cart.getInstance().getProducts());
            if (row >= products.size()) return null;

            Product product = products.get(row);
            Integer qty = Cart.getInstance().getQuantity(product);

            switch (col) {
                case 0:
                    return product.getName();
                case 1:
                    return product.getBrand();
                case 2:
                    return String.format("৳%.0f", product.getPrice());
                case 3:
                    return qty;
                case 4:
                    return String.format("৳%.0f", product.getPrice() * qty);
                case 5:
                    return "Remove";
                default:
                    return null;
            }
        }

        @Override
        public boolean isCellEditable(int row, int col) {
            return col == 3 || col == 5;  // Qty and Remove are editable
        }

        @Override
        public void setValueAt(Object value, int row, int col) {
            List<Product> products = new ArrayList<>(Cart.getInstance().getProducts());
            if (row >= products.size()) return;

            Product product = products.get(row);

            if (col == 3) {  // Qty
                try {
                    int newQty = Integer.parseInt(value.toString());
                    Cart.getInstance().updateQuantity(product, newQty);
                    fireTableDataChanged();
                } catch (NumberFormatException e) {
                    // Invalid input
                }
            } else if (col == 5) {  // Remove
                Cart.getInstance().removeItem(product);
                fireTableDataChanged();
            }
        }
    }

    // Button renderer for Remove column
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setContentAreaFilled(true);
            setFocusPainted(false);
            setBorderPainted(true);
        }

        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            setText("Remove");
            setBackground(UIConstants.ROSE_GOLD);
            setForeground(Color.WHITE);
            setFont(UIConstants.FONT_BODY);
            setCursor(UIConstants.HAND_CURSOR);
            return this;
        }
    }

    // Button editor for Remove column
    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean isPushed;
        private CartTableModel model;

        public ButtonEditor(JCheckBox checkBox, CartTableModel model) {
            super(checkBox);
            this.model = model;
            button = new JButton();
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setFocusPainted(false);
            button.setBorderPainted(true);
            button.setBackground(UIConstants.ROSE_GOLD);
            button.setForeground(Color.WHITE);
            button.setFont(UIConstants.FONT_BODY);
            button.setCursor(UIConstants.HAND_CURSOR);
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    fireEditingStopped();
                }
            });
        }

        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            label = "Remove";
            button.setText(label);
            isPushed = true;
            return button;
        }

        public Object getCellEditorValue() {
            if (isPushed) {
                int row = cartTable.getSelectedRow();
                if (row >= 0) {
                    List<Product> products = new ArrayList<>(Cart.getInstance().getProducts());
                    if (row < products.size()) {
                        Product product = products.get(row);
                        Cart.getInstance().removeItem(product);
                        model.fireTableDataChanged();
                        updateTotal();
                    }
                }
            }
            isPushed = false;
            return label;
        }

        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }

        protected void fireEditingStopped() {
            super.fireEditingStopped();
        }
    }
}
