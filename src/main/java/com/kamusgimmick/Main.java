package com.kamusgimmick;

import com.kamusgimmick.ui.MainFrame;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.io.IOException;

/** Entry point aplikasi KamusGimmick. */
public final class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Pakai LookAndFeel default jika yang sistem tidak tersedia.
        }

        SwingUtilities.invokeLater(() -> {
            try {
                new MainFrame().setVisible(true);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Gagal memuat dataset kamus:\n" + e.getMessage(),
                        "KamusGimmick - Error",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}
