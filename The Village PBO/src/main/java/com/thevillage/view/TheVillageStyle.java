package com.thevillage.view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.text.JTextComponent;

public class TheVillageStyle {
    public static final Color COLOR_BACKGROUND = new Color(226, 230, 235);
    public static final Color COLOR_VILLAGE_SKY = new Color(249, 239, 221);
    public static final Color COLOR_CARD = new Color(255, 252, 247);
    public static final Color COLOR_SIDE = new Color(250, 241, 225);
    public static final Color COLOR_PRIMARY = new Color(96, 57, 29);
    public static final Color COLOR_PRIMARY_DARK = new Color(72, 42, 22);
    public static final Color COLOR_ACCENT = new Color(199, 103, 25);
    public static final Color COLOR_BORDER = new Color(226, 199, 165);
    public static final Color COLOR_MUTED = new Color(126, 110, 94);
    public static final Color COLOR_TEXT = new Color(28, 24, 20);
    public static final Color COLOR_DANGER = new Color(180, 55, 45);
    public static final Color COLOR_SUCCESS = new Color(56, 142, 60);

    public static final Font FONT_TITLE = new Font("Dialog", Font.BOLD, 26);
    public static final Font FONT_BIG_TITLE = new Font("Dialog", Font.BOLD, 34);
    public static final Font FONT_SUBTITLE = new Font("Dialog", Font.BOLD, 14);
    public static final Font FONT_BODY = new Font("Dialog", Font.PLAIN, 13);
    public static final Font FONT_BODY_BOLD = new Font("Dialog", Font.BOLD, 13);
    public static final Font FONT_BUTTON = new Font("Dialog", Font.BOLD, 13);
    public static final Font FONT_TABLE = new Font("Dialog", Font.PLAIN, 13);

    private TheVillageStyle() {
    }

    public static void applyFrame(JFrame frame, String title, int width, int height) {
        frame.setTitle(title);
        frame.setSize(new Dimension(width, height));
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(COLOR_BACKGROUND);
    }

    public static void applyAuthFrame(JFrame frame, String title) {
        frame.setTitle(title);
        frame.getContentPane().setBackground(COLOR_VILLAGE_SKY);
    }

    public static void styleTitle(JLabel label, int size) {
        label.setFont(new Font("Dialog", Font.BOLD, size));
        label.setForeground(COLOR_PRIMARY);
    }

    public static void styleSubtitle(JLabel label) {
        label.setFont(FONT_SUBTITLE);
        label.setForeground(COLOR_TEXT);
    }

    public static void styleMuted(JLabel label) {
        label.setFont(FONT_BODY);
        label.setForeground(COLOR_MUTED);
    }

    public static void styleCard(JPanel panel) {
        panel.setBackground(COLOR_CARD);
        panel.setOpaque(true);
        panel.setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
    }

    public static void styleSoftPanel(JPanel panel) {
        panel.setBackground(COLOR_BACKGROUND);
        panel.setOpaque(true);
    }

    public static void styleSidePanel(JPanel panel) {
        panel.setBackground(COLOR_SIDE);
        panel.setOpaque(true);
        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, COLOR_BORDER));
    }

    public static void styleField(JTextComponent field) {
        field.setFont(FONT_BODY);
        field.setForeground(COLOR_TEXT);
        field.setBackground(Color.WHITE);
        field.setBorder(new CompoundBorder(
                new LineBorder(COLOR_BORDER, 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }

    public static void styleCombo(JComboBox<?> combo) {
        combo.setFont(FONT_BODY_BOLD);
        combo.setBackground(Color.WHITE);
        combo.setForeground(COLOR_TEXT);
        combo.setBorder(new LineBorder(COLOR_BORDER, 1, true));
    }

    public static void stylePrimaryButton(JButton button) {
        styleButton(button, COLOR_PRIMARY, Color.WHITE);
    }

    public static void styleAccentButton(JButton button) {
        styleButton(button, COLOR_ACCENT, Color.WHITE);
    }

    public static void styleDangerButton(JButton button) {
        styleButton(button, COLOR_DANGER, Color.WHITE);
    }

    public static void styleSuccessButton(JButton button) {
        styleButton(button, COLOR_SUCCESS, Color.WHITE);
    }

    public static void styleSecondaryButton(JButton button) {
        styleButton(button, COLOR_CARD, COLOR_PRIMARY);
        button.setBorder(new LineBorder(COLOR_BORDER, 1, true));
    }

    public static void styleMenuButton(JButton button) {
        button.setFont(FONT_BUTTON);
        button.setBackground(COLOR_SIDE);
        button.setForeground(COLOR_TEXT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        button.setHorizontalAlignment(JButton.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleButton(JButton button, Color bg, Color fg) {
        button.setFont(FONT_BUTTON);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setBorder(new CompoundBorder(
                new LineBorder(bg.darker(), 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleTable(JTable table, JScrollPane scrollPane) {
        table.setFont(FONT_TABLE);
        table.setRowHeight(30);
        table.setGridColor(new Color(235, 225, 212));
        table.setSelectionBackground(new Color(239, 213, 181));
        table.setSelectionForeground(COLOR_TEXT);
        table.getTableHeader().setReorderingAllowed(false);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_BODY_BOLD);
        header.setBackground(COLOR_PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 34));

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setCellRenderer(center);
        }

        scrollPane.setBorder(new LineBorder(COLOR_BORDER, 1, true));
        scrollPane.getViewport().setBackground(Color.WHITE);
    }
}
