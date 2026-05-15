package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private static MainFrame instance;
    private static CardLayout cardLayout;
    private static JPanel cardPanel;
    private static final String[] CARD_NAMES = {"START", "LOGIN", "REGISTER", "DASHBOARD", "CATALOG", "DETAIL", "CART", "ADMIN", "CHECKOUT", "ORDER_HISTORY"};

    private MainFrame() {
        setTitle("GlowShop - Foreign Skincare Products");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Register all panels
        cardPanel.add(new StartPanel(), "START");
        cardPanel.add(new LoginPanel(), "LOGIN");
        cardPanel.add(new RegisterPanel(), "REGISTER");
        cardPanel.add(new DashboardPanel(), "DASHBOARD");
        cardPanel.add(new CatalogPanel(), "CATALOG");
        cardPanel.add(new ProductDetailPanel(), "DETAIL");
        cardPanel.add(new CartPanel(), "CART");
        cardPanel.add(new AdminPanel(), "ADMIN");
        cardPanel.add(new CheckoutPanel(), "CHECKOUT");
        cardPanel.add(new OrderHistoryPanel(), "ORDER_HISTORY");

        add(cardPanel);
        
        // Start at start screen
        cardLayout.show(cardPanel, "START");
    }

    public static MainFrame getInstance() {
        if (instance == null) {
            instance = new MainFrame();
        }
        return instance;
    }

    public static void navigate(String cardName) {
        cardLayout.show(cardPanel, cardName);
        
        // Refresh certain panels when navigated to
        if ("DETAIL".equals(cardName)) {
            ProductDetailPanel detailPanel = ProductDetailPanel.getInstance();
            if (detailPanel != null) {
                detailPanel.refresh();
            }
        } else if ("CART".equals(cardName)) {
            // Find and refresh CartPanel
            for (Component comp : cardPanel.getComponents()) {
                if (comp instanceof CartPanel) {
                    CartPanel cartPanel = (CartPanel) comp;
                    cartPanel.refresh();
                    break;
                }
            }
        } else if ("CHECKOUT".equals(cardName)) {
            // Find and refresh CheckoutPanel
            for (Component comp : cardPanel.getComponents()) {
                if (comp instanceof CheckoutPanel) {
                    CheckoutPanel checkoutPanel = (CheckoutPanel) comp;
                    checkoutPanel.refresh();
                    break;
                }
            }
        } else if ("ORDER_HISTORY".equals(cardName)) {
            // Find and refresh OrderHistoryPanel
            for (Component comp : cardPanel.getComponents()) {
                if (comp instanceof OrderHistoryPanel) {
                    OrderHistoryPanel historyPanel = (OrderHistoryPanel) comp;
                    historyPanel.refresh();
                    break;
                }
            }
        } else if ("ADMIN".equals(cardName)) {
            // Find and refresh AdminPanel
            for (Component comp : cardPanel.getComponents()) {
                if (comp instanceof AdminPanel) {
                    AdminPanel adminPanel = (AdminPanel) comp;
                    adminPanel.refresh();
                    break;
                }
            }
        }
    }

    public static JPanel getCardPanel() {
        return cardPanel;
    }
}
