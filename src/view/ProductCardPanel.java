package view;

import model.Product;
import util.UIConstants;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class ProductCardPanel extends JPanel {
    private Product product;

    public ProductCardPanel(Product product) {
        this.product = product;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UIConstants.WARM_BEIGE);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Product image
        JLabel imageLabel = new JLabel();
        File imageFile = new File("resources/images/" + product.getImagePath());
        if (imageFile.exists()) {
            try {
                ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
                Image scaledImage = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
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
        imageLabel.setMaximumSize(new Dimension(120, 120));
        imageLabel.setPreferredSize(new Dimension(120, 120));
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        add(imageLabel);

        add(Box.createVerticalStrut(8));

        // Product name
        JLabel nameLabel = new JLabel(product.getName());
        nameLabel.setFont(UIConstants.FONT_BODY);
        nameLabel.setForeground(UIConstants.DEEP_BROWN);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(nameLabel);

        // Brand
        JLabel brandLabel = new JLabel(product.getBrand());
        brandLabel.setFont(UIConstants.FONT_SMALL);
        brandLabel.setForeground(UIConstants.MUTED_GRAY);
        brandLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(brandLabel);

        // Origin flag
        JLabel originLabel = new JLabel(product.getOrigin());
        originLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        originLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(originLabel);

        // Price
        JLabel priceLabel = new JLabel(String.format("৳%.0f", product.getPrice()));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        priceLabel.setForeground(UIConstants.ACCENT_GOLD);
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(priceLabel);

        add(Box.createVerticalStrut(8));

        // View Details button
        JButton detailsBtn = new JButton("View Details");
        detailsBtn.setMaximumSize(new Dimension(120, 30));
        detailsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        detailsBtn.setFont(UIConstants.FONT_SMALL);
        detailsBtn.setBackground(UIConstants.ROSE_GOLD);
        detailsBtn.setForeground(Color.WHITE);
        UIConstants.styleButton(detailsBtn);
        detailsBtn.setCursor(UIConstants.HAND_CURSOR);

        detailsBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ProductDetailPanel.setProduct(product);
                MainFrame.navigate("DETAIL");
            }
        });

        add(detailsBtn);
    }
}
