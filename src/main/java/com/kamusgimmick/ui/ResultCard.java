package com.kamusgimmick.ui;

import com.kamusgimmick.model.KamusEntry;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;

/** Kartu hasil terjemahan. */
public final class ResultCard extends JPanel {
    public ResultCard(KamusEntry entry, String direction, boolean compact, String gimmickLabel) {
        setLayout(new BorderLayout(6, 4));
        setBackground(Color.WHITE);
        setAlignmentX(LEFT_ALIGNMENT);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        compact ? new Color(0xE2E8F0) : new Color(0xBFDBFE), 1, true),
                BorderFactory.createEmptyBorder(compact ? 8 : 12, 12, compact ? 8 : 12, 12)));

        JPanel head = new JPanel(new BorderLayout(8, 2));
        head.setOpaque(false);
        int size = compact ? 14 : 17;
        JLabel words = new JLabel("<html><b style='font-size:" + size + "px;color:#0F172A'>"
                + escape(entry.indonesia()) + "</b> <font color='#2563EB'>&rarr;</font> "
                + "<b style='font-size:" + size + "px;color:#2563EB'>"
                + escape(entry.inggris()) + "</b></html>");
        head.add(words, BorderLayout.WEST);
        add(head, BorderLayout.NORTH);

        if (!compact) {
            JPanel body = new JPanel();
            body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
            body.setOpaque(false);
            JTextArea definisi = area("Definisi: " + entry.definisi(), false);
            body.add(definisi);
            if (!entry.contoh().isEmpty()) {
                body.add(javax.swing.Box.createVerticalStrut(8));
                body.add(area("Contoh: " + entry.contoh(), true));
            }
            add(body, BorderLayout.CENTER);
        }

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        footer.setOpaque(false);
        JLabel badge = new JLabel(entry.jenis());
        badge.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 10));
        badge.setForeground(new Color(0x1D4ED8));
        badge.setOpaque(true);
        badge.setBackground(new Color(0xEFF6FF));
        badge.setBorder(BorderFactory.createEmptyBorder(3, 9, 3, 9));
        footer.add(badge);
        if (direction != null && !direction.isEmpty()) {
            footer.add(small(direction, new Color(0x64748B)));
        }
        if (gimmickLabel != null && !gimmickLabel.isEmpty()) {
            JLabel g = small("★ Gimmick: " + gimmickLabel, new Color(0xB45309));
            g.setOpaque(true);
            g.setBackground(new Color(0xFEF3C7));
            g.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
            footer.add(g);
        }
        add(footer, BorderLayout.SOUTH);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, getPreferredSize().height));
    }

    private static JTextArea area(String text, boolean italic) {
        JTextArea area = new JTextArea(text);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setOpaque(false);
        area.setColumns(46);
        area.setRows(2);
        Font font = new Font(Font.SANS_SERIF, Font.PLAIN, 13);
        area.setFont(italic ? font.deriveFont(Font.ITALIC) : font);
        area.setForeground(italic ? new Color(0x64748B) : new Color(0x334155));
        area.setBorder(BorderFactory.createEmptyBorder(4, 0, 3, 0));
        area.setMaximumSize(new Dimension(Integer.MAX_VALUE, area.getPreferredSize().height));
        return area;
    }

    private static JLabel small(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        label.setForeground(color);
        return label;
    }

    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
