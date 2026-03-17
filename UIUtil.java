/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbus;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author abhil
 */
public class UIUtil {
     public static void styleFrame(JFrame f) {
        f.setSize(AppConfig.WINDOW_WIDTH, AppConfig.WINDOW_HEIGHT);
        f.setResizable(false);
        f.setLocationRelativeTo(null); // center
        // default close behavior: when any child frame opened we will dispose to keep app running
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // Set default font for components (optional)
        setDefaultFont(new Font("SansSerif", Font.PLAIN, 14));
    }
    public static void setDefaultFont(Font font) {
        UIManager.put("Label.font", font);
        UIManager.put("Button.font", font);
        UIManager.put("TextField.font", font);
        UIManager.put("Table.font", font);
        UIManager.put("TableHeader.font", font.deriveFont(Font.BOLD));
        UIManager.put("ComboBox.font", font);
    }
     public static JLabel colorBox(Color c, int size) {
        JLabel l = new JLabel();
        l.setOpaque(true);
        l.setBackground(c);
        l.setPreferredSize(new Dimension(size, size));
        l.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        return l;
    }
}
