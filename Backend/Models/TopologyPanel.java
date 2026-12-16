package Frontend;
import Backend.Models.*;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
public class TopologyPanel extends JPanel {
    private final GuiController controller;
    public TopologyPanel(GuiController controller) {
        this.controller = controller;
        setBackground(Theme.BACKGROUND);
        setPreferredSize(new Dimension(900, 520));
    }
    public void updateLayout() {
        int count = Math.max(controller.getAccessPoints().length, controller.getDevices().length);
        setPreferredSize(new Dimension(Math.max(900, (count + 1) * 150), 520));
        revalidate();
    }
    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Object[] aps = controller.getAccessPoints();
        Object[] devices = controller.getDevices();
        int width = Math.max(getWidth(), 900);
        int apY = 95;
        int apGap = width / (Math.max(aps.length, 1) + 1);
        List<PointNode> apNodes = new ArrayList<PointNode>();
        g.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g.setColor(Theme.TEXT);
        g.drawString("ACCESS POINTS", 24, 28);
        g.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        g.setColor(Theme.MUTED);
        g.drawString("Connected devices are linked to their current access point.", 24, 48);
        for (int i = 0; i < aps.length; i++) {
            Ap ap = (Ap) aps[i];
            int x = apGap * (i + 1);
            apNodes.add(new PointNode(ap, x, apY));
            drawNode(g, x, apY, ap.getAp(), ap.checkIsOnline() ? (ap.isOverLoad() ? Theme.WARNING : Theme.ACCENT) : Theme.DANGER,
                ap.getApName(), String.format(java.util.Locale.US, "%.0f%% load", ap.calculateLoad()));
        }
        int connectedIndex = 0;
        int deviceGap = Math.max(115, width / (Math.max(devices.length, 1) + 1));
        int deviceY = 310;
        for (Object item : devices) {
            MobileDevices device = (MobileDevices) item;
            if (device.getCurrentAp() == null) {
                int x = 75 + connectedIndex * deviceGap;
                drawNode(g, x, 440, device.getDeviceId(), Theme.MUTED,
                    device.getDeviceName(), "Not connected");
                connectedIndex++;
                continue;
            }
            Ap owner = null;
            int ownerX = 0;
            for (PointNode node : apNodes) {
                if (node.ap.getAp().equals(device.getCurrentAp())) {
                    owner = node.ap;
                    ownerX = node.x;
                    break;
                }
            }
            int x = 75 + connectedIndex * deviceGap;
            connectedIndex++;
            if (owner != null) {
                g.setColor(new Color(54, 165, 138, 135));
                g.setStroke(new BasicStroke(1.5f));
                g.drawLine(ownerX, apY + 34, x, deviceY - 28);
            }
            drawNode(g, x, deviceY, device.getDeviceId(), Theme.SURFACE_ALT,
                device.getDeviceName(), String.format(java.util.Locale.US, "%.1f Mbps", device.getBandwidthUsage()));
        }
        if (aps.length == 0 && devices.length == 0) {
            g.setColor(Theme.MUTED);
            g.drawString("No network objects yet. Use Simulation to generate access points and devices.", 24, 100);
        }
        g.dispose();
    }
    private void drawNode(Graphics2D g, int x, int y, String id, Color color, String name, String detail) {
        int radius = 27;
        g.setColor(color);
        g.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        g.setColor(Theme.TEXT);
        g.setStroke(new BasicStroke(2f));
        g.drawOval(x - radius, y - radius, radius * 2, radius * 2);
        g.setFont(new Font("Segoe UI", Font.BOLD, 10));
        int textWidth = g.getFontMetrics().stringWidth(id);
        g.drawString(id, x - textWidth / 2, y + 4);
        g.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        g.setColor(Theme.TEXT);
        textWidth = g.getFontMetrics().stringWidth(name);
        g.drawString(name, x - textWidth / 2, y + 48);
        g.setColor(Theme.MUTED);
        textWidth = g.getFontMetrics().stringWidth(detail);
        g.drawString(detail, x - textWidth / 2, y + 64);
    }
    private static final class PointNode {
        final Ap ap;
        final int x;
        PointNode(Ap ap, int x, int y) { this.ap = ap; this.x = x; }
    }
}
