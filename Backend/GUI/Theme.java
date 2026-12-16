import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

/** Centralized Midnight Emerald design tokens and reusable Swing styling. */
public final class Theme {
    public static final Color BACKGROUND = new Color(16, 27, 25);
    public static final Color SURFACE = new Color(28, 43, 39);
    public static final Color SURFACE_ALT = new Color(41, 68, 58);
    public static final Color ACCENT = new Color(54, 165, 138);
    public static final Color TEXT = new Color(213, 232, 217);
    public static final Color MUTED = new Color(145, 170, 158);
    public static final Color BORDER = new Color(57, 82, 72);
    public static final Color WARNING = new Color(230, 174, 82);
    public static final Color DANGER = new Color(220, 105, 105);
    public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font HEADING = new Font("Segoe UI", Font.BOLD, 20);

    private Theme() { }

    public static void install() {
        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("OptionPane.background", SURFACE);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Button.font", BODY);
        UIManager.put("Table.font", BODY);
        UIManager.put("Table.foreground", TEXT);
        UIManager.put("Table.background", SURFACE);
        UIManager.put("Table.selectionBackground", SURFACE_ALT);
        UIManager.put("Table.selectionForeground", TEXT);
        UIManager.put("Table.gridColor", BORDER);
        UIManager.put("TableHeader.background", SURFACE_ALT);
        UIManager.put("TableHeader.foreground", TEXT);
        UIManager.put("TextField.background", SURFACE);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("ComboBox.background", SURFACE);
        UIManager.put("ComboBox.foreground", TEXT);
    }

    public static void styleButton(JButton button, boolean primary) {
        button.setFont(BODY.deriveFont(Font.BOLD));
        button.setForeground(TEXT);
        button.setBackground(primary ? ACCENT : SURFACE_ALT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER),
            new EmptyBorder(8, 14, 8, 14)));
        button.setOpaque(true);
    }

    public static void styleInput(JComponent component) {
        component.setFont(BODY);
        component.setForeground(TEXT);
        component.setBackground(SURFACE);
        component.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER),
            new EmptyBorder(7, 9, 7, 9)));
    }
}