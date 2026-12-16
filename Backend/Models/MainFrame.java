package Frontend;
import Backend.Models.*;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
public class MainFrame extends JFrame {
    private final GuiController controller;
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JLabel apValue = metricValue();
    private final JLabel deviceValue = metricValue();
    private final JLabel onlineValue = metricValue();
    private final JLabel overloadedValue = metricValue();
    private final JLabel loadValue = metricValue();
    private final DefaultTableModel deviceModel = model("Device ID", "Name", "MAC", "Bandwidth", "Interactions", "Connected AP");
    private final DefaultTableModel apModel = model("AP ID", "Name", "Status", "Devices", "Bandwidth", "Load");
    private final JTextArea activityText = new JTextArea();
    private final JLabel installedValue = detailValue();
    private final JLabel capacityValue = detailValue();
    private final JLabel usedValue = detailValue();
    private final JLabel availableValue = detailValue();
    private final JLabel offlineValue = detailValue();
    private final JLabel onlinePercent = detailValue();
    private final JLabel overloadedPercent = detailValue();
    private final JLabel statusValue = detailValue();
    private final JLabel utilizationText = detailValue();
    private final JProgressBar utilization = new JProgressBar(0, 1000);
    private final TopologyPanel topologyPanel;
    public MainFrame(GuiController controller) {
        super("UniFi Optimizer | Network Operations");
        this.controller = controller;
        this.topologyPanel = new TopologyPanel(controller);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1050, 680));
        setSize(1280, 800);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout());
        add(buildSidebar(), BorderLayout.WEST);
        add(buildHeader(), BorderLayout.NORTH);
        add(buildScreens(), BorderLayout.CENTER);
    }
    private JPanel buildSidebar() {
        JPanel side = new JPanel(new BorderLayout());
        side.setPreferredSize(new Dimension(205, 0));
        side.setBackground(Theme.SURFACE);
        side.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER));
        JLabel brand = new JLabel("<html><b>UNIFI</b><br>OPTIMIZER</html>");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 19));
        brand.setForeground(Theme.TEXT);
        brand.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 10));
        side.add(brand, BorderLayout.NORTH);
        JPanel nav = new JPanel(new GridLayout(0, 1, 0, 7));
        nav.setOpaque(false);
        nav.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));
        addNav(nav, "Dashboard", "dashboard");
        addNav(nav, "Network Topology", "topology");
        addNav(nav, "Devices", "devices");
        addNav(nav, "Access Points", "aps");
        addNav(nav, "Simulation", "simulation");
        addNav(nav, "Activity Log", "activity");
        JPanel navHolder = new JPanel(new BorderLayout());
        navHolder.setOpaque(false);
        navHolder.add(nav, BorderLayout.NORTH);
        side.add(navHolder, BorderLayout.CENTER);
        JLabel footer = new JLabel("  MIDNIGHT EMERALD  ");
        footer.setForeground(Theme.MUTED);
        footer.setBorder(BorderFactory.createEmptyBorder(12, 8, 18, 8));
        side.add(footer, BorderLayout.SOUTH);
        return side;
    }
    private void addNav(JPanel nav, String label, String key) {
        JButton button = new JButton(label);
        Theme.styleButton(button, false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.addActionListener(e -> cards.show(content, key));
        nav.add(button);
    }
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.BACKGROUND);
        header.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));
        JLabel title = new JLabel("NETWORK OPERATIONS CENTER");
        title.setForeground(Theme.TEXT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 17));
        JLabel status = new JLabel("●  SIMULATION READY");
        status.setForeground(Theme.ACCENT);
        header.add(title, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);
        return header;
    }
    private JPanel buildScreens() {
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(5, 20, 20, 20));
        content.add(buildDashboard(), "dashboard");
        content.add(buildTopology(), "topology");
        content.add(buildDeviceScreen(), "devices");
        content.add(buildApScreen(), "aps");
        content.add(buildSimulationScreen(), "simulation");
        content.add(buildActivityScreen(), "activity");
        return content;
    }
    private JPanel buildDashboard() {
        JPanel panel = screen("Dashboard");
        JPanel metrics = new JPanel(new GridLayout(1, 5, 10, 0));
        metrics.setOpaque(false);
        metrics.add(metricCard("ACCESS POINTS", apValue, Theme.ACCENT));
        metrics.add(metricCard("REGISTERED DEVICES", deviceValue, Theme.ACCENT));
        metrics.add(metricCard("ONLINE APs", onlineValue, Theme.BRIGHT));
        metrics.add(metricCard("OVERLOADED APs", overloadedValue, Theme.WARNING));
        metrics.add(metricCard("NETWORK LOAD", loadValue, Theme.ACCENT));
        JPanel overview = new JPanel(new BorderLayout(0, 16));
        overview.setOpaque(false);
        overview.add(metrics, BorderLayout.NORTH);
        JPanel details = new JPanel(new BorderLayout(0, 14));
        details.setOpaque(false);
        JPanel columns = new JPanel(new GridLayout(1, 2, 14, 0));
        columns.setOpaque(false);
        JPanel bandwidth = detailPanel("Bandwidth statistics", new String[]{"Installed capacity", "Online capacity", "Used bandwidth", "Available bandwidth"}, new JLabel[]{installedValue, capacityValue, usedValue, availableValue});
        JPanel health = detailPanel("Access point health", new String[]{"Offline access points", "Online AP percentage", "Overloaded online APs", "Network status"}, new JLabel[]{offlineValue, onlinePercent, overloadedPercent, statusValue});
        columns.add(bandwidth);
        columns.add(health);
        details.add(columns, BorderLayout.NORTH);
        JPanel loadPanel = new JPanel(new BorderLayout(0, 12));
        loadPanel.setBackground(Theme.SURFACE);
        loadPanel.setBorder(panelBorder());
        JPanel loadHeader = new JPanel(new BorderLayout());
        loadHeader.setOpaque(false);
        JLabel loadTitle = new JLabel("Online bandwidth utilization");
        loadTitle.setFont(Theme.BODY.deriveFont(Font.BOLD, 16f));
        loadTitle.setForeground(Theme.TEXT);
        loadHeader.add(loadTitle, BorderLayout.WEST);
        loadHeader.add(utilizationText, BorderLayout.EAST);
        utilization.setBorderPainted(false);
        utilization.setStringPainted(false);
        utilization.setBackground(Theme.BACKGROUND);
        utilization.setForeground(Theme.BRIGHT);
        utilization.setPreferredSize(new Dimension(100, 20));
        JLabel hint = new JLabel("Used bandwidth / total online capacity");
        hint.setForeground(Theme.MUTED);
        hint.setFont(Theme.BODY);
        loadPanel.add(loadHeader, BorderLayout.NORTH);
        loadPanel.add(utilization, BorderLayout.CENTER);
        loadPanel.add(hint, BorderLayout.SOUTH);
        details.add(loadPanel, BorderLayout.CENTER);
        JPanel holder = new JPanel(new BorderLayout());
        holder.setOpaque(false);
        holder.add(details, BorderLayout.NORTH);
        overview.add(holder, BorderLayout.CENTER);
        JScrollPane scroll = new JScrollPane(overview);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Theme.BACKGROUND);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }
    private javax.swing.border.Border panelBorder() {
        return BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.BORDER), BorderFactory.createEmptyBorder(16, 18, 16, 18));
    }
    private JPanel detailPanel(String title, String[] names, JLabel[] values) {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setBackground(Theme.SURFACE);
        panel.setBorder(panelBorder());
        JLabel heading = new JLabel(title);
        heading.setForeground(Theme.TEXT);
        heading.setFont(Theme.BODY.deriveFont(Font.BOLD, 17f));
        JPanel rows = new JPanel(new GridLayout(names.length, 1, 0, 6));
        rows.setOpaque(false);
        for(int i = 0; i < names.length; i++) {
            JPanel row = new JPanel(new BorderLayout(12, 0));
            row.setBackground(i % 2 == 0 ? Theme.SURFACE_ALT : Theme.SURFACE);
            row.setBorder(BorderFactory.createEmptyBorder(9, 10, 9, 10));
            JLabel label = new JLabel(names[i]);
            label.setForeground(Theme.TEXT);
            label.setFont(Theme.BODY);
            row.add(label, BorderLayout.WEST);
            row.add(values[i], BorderLayout.EAST);
            rows.add(row);
        }
        panel.add(heading, BorderLayout.NORTH);
        panel.add(rows, BorderLayout.CENTER);
        return panel;
    }
    private JLabel detailValue() {
        JLabel label = new JLabel("0");
        label.setForeground(Theme.BRIGHT);
        label.setFont(Theme.BODY.deriveFont(Font.BOLD, 16f));
        return label;
    }
    private JPanel buildTopology() {
        JPanel panel = screen("Network Topology");
        panel.add(new JScrollPane(topologyPanel), BorderLayout.CENTER);
        return panel;
    }
    private JPanel buildDeviceScreen() {
        JPanel panel = screen("Device Management");
        JTable table = new JTable(deviceModel);
        styleTable(table);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel actions = new JPanel(new GridLayout(2, 1, 0, 5));
        actions.setOpaque(false);
        JPanel fields = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fields.setOpaque(false);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.setOpaque(false);
        javax.swing.JTextField deviceId = new javax.swing.JTextField(10);
        javax.swing.JTextField apId = new javax.swing.JTextField(10);
        JButton connect = action("Connect to AP", true);
        JButton auto = action("Auto-connect", true);
        JButton disconnect = action("Disconnect", false);
        JButton transfer = action("Transfer", false);
        JButton delete = action("Delete device", false);
        fields.add(new JLabel("Device ID")); fields.add(deviceId);
        fields.add(new JLabel("AP ID")); fields.add(apId);
        buttons.add(connect); buttons.add(auto); buttons.add(disconnect); buttons.add(transfer); buttons.add(delete);
        actions.add(fields); actions.add(buttons);
        auto.addActionListener(e -> showResult(controller.autoConnect(deviceId.getText().trim())));
        connect.addActionListener(e -> showResult(controller.connect(apId.getText().trim(), deviceId.getText().trim())));
        disconnect.addActionListener(e -> showResult(controller.disconnect(deviceId.getText().trim())));
        transfer.addActionListener(e -> showResult(controller.transfer(deviceId.getText().trim(), apId.getText().trim())));
        delete.addActionListener(e -> { if (confirm("Permanently delete this device?")) showResult(controller.deleteDevice(deviceId.getText().trim())); });
        JPanel actionHolder = new JPanel(new BorderLayout());
        actionHolder.setOpaque(false);
        actionHolder.add(actions, BorderLayout.CENTER);
        panel.add(actionHolder, BorderLayout.SOUTH);
        return panel;
    }
    private JPanel buildApScreen() {
        JPanel panel = screen("Access Point Management");
        JTable table = new JTable(apModel);
        styleTable(table);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.setOpaque(false);
        javax.swing.JTextField apId = new javax.swing.JTextField(12);
        JButton online = action("Set Online", true);
        JButton offline = action("Set Offline", false);
        actions.add(new JLabel("AP ID")); actions.add(apId); actions.add(online); actions.add(offline);
        online.addActionListener(e -> showResult(controller.setApStatus(apId.getText().trim(), true)));
        offline.addActionListener(e -> showResult(controller.setApStatus(apId.getText().trim(), false)));
        JPanel actionHolder = new JPanel(new BorderLayout());
        actionHolder.setOpaque(false);
        actionHolder.add(actions, BorderLayout.CENTER);
        panel.add(actionHolder, BorderLayout.SOUTH);
        return panel;
    }
    private JPanel buildSimulationScreen() {
        JPanel panel = screen("Simulation Control");
        JPanel controls = new JPanel(new GridLayout(0, 2, 14, 14));
        controls.setOpaque(false);
        javax.swing.JTextField apCount = new javax.swing.JTextField("5");
        javax.swing.JTextField deviceCount = new javax.swing.JTextField("10");
        Theme.styleInput(apCount); Theme.styleInput(deviceCount);
        JButton generateAps = action("Generate Access Points", true);
        JButton generateDevices = action("Generate Devices", true);
        controls.add(new JLabel("Number of access points (1–255)")); controls.add(apCount);
        controls.add(generateAps); controls.add(new JLabel(""));
        controls.add(new JLabel("Number of mobile devices (1–255)")); controls.add(deviceCount);
        controls.add(generateDevices); controls.add(new JLabel(""));
        generateAps.addActionListener(e -> runGeneration(apCount.getText(), true));
        generateDevices.addActionListener(e -> runGeneration(deviceCount.getText(), false));
        JButton connect = action("Connect Registered Devices", true);
        JButton bandwidth = action("Simulate Bandwidth", false);
        JButton interactions = action("Simulate Interactions", false);
        javax.swing.JTextField overloadId = new javax.swing.JTextField("Ap 1");
        Theme.styleInput(overloadId);
        JButton overload = action("Create Overload", false);
        JButton optimize = action("Optimize Network", true);
        JButton reset = action("Reset Simulation", false);
        controls.add(connect); controls.add(bandwidth);
        controls.add(interactions); controls.add(optimize);
        controls.add(new JLabel("AP ID for overload")); controls.add(overloadId);
        controls.add(overload); controls.add(reset);
        connect.addActionListener(e -> showCount(controller.connectSamples(), "Devices connected"));
        bandwidth.addActionListener(e -> showCount(controller.simulateBandwidth(), "Bandwidth updates accepted"));
        interactions.addActionListener(e -> showCount(controller.simulateInteractions(), "Interactions generated"));
        overload.addActionListener(e -> showResult(controller.createOverload(overloadId.getText().trim())));
        optimize.addActionListener(e -> showCount(controller.optimize(), "Transfers completed. Remaining overloaded APs: " + controller.getOverloadedApCount() + ". Transfers"));
        reset.addActionListener(e -> { if (confirm("Remove ALL devices and access points?")) showResult(controller.reset()); });
        JPanel body = new JPanel(new BorderLayout(0, 18));
        body.setOpaque(false);
        body.add(controls, BorderLayout.NORTH);
        JLabel hint = new JLabel("<html>Generate APs and devices, connect them, then simulate traffic or overload. Optimize moves eligible devices.<br>Existing generated IDs are skipped; all data is in memory.</html>");
        hint.setForeground(Theme.MUTED);
        body.add(hint, BorderLayout.CENTER);
        panel.add(body, BorderLayout.CENTER);
        return panel;
    }
    private JPanel buildActivityScreen() {
        JPanel panel = screen("Activity Log");
        activityText.setEditable(false);
        activityText.setBackground(Theme.SURFACE);
        activityText.setForeground(Theme.TEXT);
        activityText.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panel.add(new JScrollPane(activityText), BorderLayout.CENTER);
        return panel;
    }
    private JPanel screen(String title) {
        JPanel panel = new JPanel(new BorderLayout(0, 18));
        panel.setBackground(Theme.BACKGROUND);
        JLabel heading = new JLabel(title);
        heading.setFont(Theme.HEADING);
        heading.setForeground(Theme.TEXT);
        panel.add(heading, BorderLayout.NORTH);
        return panel;
    }
    private JPanel metricCard(String label, JLabel value, Color color) {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(Theme.SURFACE_ALT);
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(3, 1, 1, 1, color), BorderFactory.createEmptyBorder(12, 11, 14, 11)));
        JLabel name = new JLabel(label);
        name.setForeground(Theme.TEXT);
        name.setFont(Theme.BODY.deriveFont(Font.BOLD, 11f));
        card.add(name, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        return card;
    }
    private JLabel metricValue() {
        JLabel label = new JLabel("0");
        label.setForeground(Theme.BRIGHT);
        label.setFont(Theme.BODY.deriveFont(Font.BOLD, 31f));
        return label;
    }
    private JButton action(String text, boolean primary) {
        JButton button = new JButton(text);
        Theme.styleButton(button, primary);
        return button;
    }
    private void styleTable(JTable table) {
        table.setRowHeight(30);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.setAutoCreateRowSorter(true);
    }
    private DefaultTableModel model(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
    }
    private boolean confirm(String message) {
        return javax.swing.JOptionPane.showConfirmDialog(this, message, "Confirm", javax.swing.JOptionPane.YES_NO_OPTION) == javax.swing.JOptionPane.YES_OPTION;
    }
    private void showCount(int count, String label) {
        javax.swing.JOptionPane.showMessageDialog(this, label + ": " + count, "Simulation Result", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }
    private void showResult(boolean success) {
        javax.swing.JOptionPane.showMessageDialog(this,
            success ? "Operation completed successfully." : "Operation failed. Check the selected IDs and current network state.",
            "Operation Result", success ? javax.swing.JOptionPane.INFORMATION_MESSAGE : javax.swing.JOptionPane.WARNING_MESSAGE);
    }
    private void runGeneration(String value, boolean accessPoints) {
        try {
            int count = Integer.parseInt(value.trim());
            if (count < 1 || count > 255) throw new NumberFormatException();
            if (accessPoints) controller.generateAccessPoints(count);
            else controller.generateDevices(count);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Enter a whole number between 1 and 255.",
                "Invalid quantity", javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }
    public void refreshData() {
        apValue.setText(String.valueOf(controller.getApCount()));
        deviceValue.setText(String.valueOf(controller.getDeviceCount()));
        onlineValue.setText(String.valueOf(controller.getOnlineApCount()));
        overloadedValue.setText(String.valueOf(controller.getOverloadedApCount()));
        double max = controller.getMaxBandwidth();
        double used = controller.getUsedBandwidth();
        double load = controller.getNetworkLoad();
        int online = controller.getOnlineApCount();
        int overloaded = controller.getOverloadedApCount();
        int offline = controller.getOfflineApCount();
        loadValue.setText(percent(load));
        loadValue.setForeground(load >= 80 ? Theme.WARNING : Theme.BRIGHT);
        overloadedValue.setForeground(overloaded > 0 ? Theme.WARNING : Theme.BRIGHT);
        installedValue.setText(mbps(controller.getInstalledBandwidth()));
        capacityValue.setText(mbps(max));
        usedValue.setText(mbps(used));
        availableValue.setText(mbps(controller.getAvailableBandwidth()));
        offlineValue.setText(String.valueOf(offline));
        offlineValue.setForeground(offline > 0 ? Theme.DANGER : Theme.BRIGHT);
        onlinePercent.setText(percent(controller.getOnlinePercentage()));
        overloadedPercent.setText(percent(controller.getOverloadPercentage()));
        overloadedPercent.setForeground(overloaded > 0 ? Theme.WARNING : Theme.BRIGHT);
        statusValue.setText(controller.getApCount() == 0 ? "No APs" : online == 0 ? "Offline" : overloaded > 0 ? "Overloaded" : "Normal");
        statusValue.setForeground(online == 0 && controller.getApCount() > 0 ? Theme.DANGER : overloaded > 0 ? Theme.WARNING : Theme.BRIGHT);
        utilizationText.setText(percent(load));
        utilizationText.setForeground(load >= 80 ? Theme.WARNING : Theme.BRIGHT);
        utilization.setValue((int)Math.round(Math.max(0, Math.min(100, load)) * 10));
        utilization.setForeground(load >= 80 ? Theme.WARNING : Theme.BRIGHT);
        refreshDevices();
        refreshAps();
        refreshTopology();
        refreshActivity();
    }
    private String percent(double value) { return String.format(java.util.Locale.US, "%.1f%%", value); }
    private String mbps(double value) { return String.format(java.util.Locale.US, "%.1f Mbps", value); }
    private void refreshDevices() {
        deviceModel.setRowCount(0);
        Object[] devices = controller.getDevices();
        for (Object item : devices) {
            MobileDevices d = (MobileDevices) item;
            deviceModel.addRow(new Object[] { d.getDeviceId(), d.getDeviceName(), d.getMacAddress(),
                String.format(java.util.Locale.US, "%.1f Mbps", d.getBandwidthUsage()), d.getInteractionCount(),
                d.getCurrentAp() == null ? "Not connected" : d.getCurrentAp() });
        }
    }
    private void refreshAps() {
        apModel.setRowCount(0);
        Object[] aps = controller.getAccessPoints();
        for (Object item : aps) {
            Ap ap = (Ap) item;
            apModel.addRow(new Object[] { ap.getAp(), ap.getApName(),
                ap.checkIsOnline() ? "Online" : "Offline",
                ap.getDeviceCount() + " / " + ap.getmaxDevice(),
                String.format(java.util.Locale.US, "%.1f / %.1f Mbps", ap.getCurrBandWidth(), ap.getMaxBandthWidth()),
                String.format(java.util.Locale.US, "%.1f%%", ap.calculateLoad()) });
        }
    }
    private void refreshTopology() {
        topologyPanel.updateLayout();
        topologyPanel.repaint();
    }
    private String joinActivity() {
        StringBuilder out = new StringBuilder();
        for (String entry : controller.getActivity()) out.append(entry).append("\n");
        if (out.length() == 0) out.append("No operations recorded yet.");
        return out.toString();
    }
    private void refreshActivity() { activityText.setText(joinActivity()); }
}
