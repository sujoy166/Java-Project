package util;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JButton;

public class UIConstants {
    
    // ──────────────── COLORS ────────────────
    public static final Color SOFT_PINK = new Color(255, 240, 243);
    public static final Color ROSE_GOLD = new Color(183, 110, 121);
    public static final Color CREAM_WHITE = new Color(255, 252, 248);
    public static final Color SAGE_GREEN = new Color(143, 170, 143);
    public static final Color WARM_BEIGE = new Color(245, 235, 220);
    public static final Color DEEP_BROWN = new Color(80, 50, 40);
    public static final Color MUTED_GRAY = new Color(140, 130, 125);
    public static final Color ACCENT_GOLD = new Color(200, 160, 80);
    
    // ──────────────── FONTS ─────────────────
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    
    // ──────────────── CURSORS ───────────────
    public static final Cursor HAND_CURSOR = new Cursor(Cursor.HAND_CURSOR);
    public static final Cursor DEFAULT_CURSOR = new Cursor(Cursor.DEFAULT_CURSOR);
    
    // ──────────────── SIZES ─────────────────
    public static final int BUTTON_WIDTH = 120;
    public static final int BUTTON_HEIGHT = 40;
    public static final int PADDING = 15;
    public static final int GAP = 10;
    
    // ──────────────── BUTTON STYLING ───────────────
    /**
     * Style a button with proper macOS/cross-platform compatibility
     */
    public static void styleButton(JButton button) {
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
    }
}
