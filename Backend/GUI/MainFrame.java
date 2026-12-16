import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/** Main application shell. Individual screens are kept as focused panels. */
public class MainFrame extends JFrame {
    private final GuiController controller;
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JLabel apValue = metricValue();
    private final JLabel deviceValue = metricValue();
    private final JLabel onlineValue = metricValue();
    private final JLabel loadValue = metricValue();
    private final DefaultTableModel deviceModel = model("Device ID", "Name", "MAC", "Bandwidth", "Connected AP");
    private final DefaultTableModel apModel = model("AP ID", "Name", "Status", "Devices", "Bandwidth", "Load");
    private final JTextArea topologyText = new JTextArea();
    private final JTextArea activityText = new JTextArea();

    public MainFrame(GuiController controller) {
        super("UniFi Optimizer | Network Operations");
        this.controller = controller;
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
        side.add(nav, BorderLayout.CENTER);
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
        JPanel metrics = new JPanel(new GridLayout(1, 4, 12, 0));
        metrics.setOpaque(false);
        metrics.add(metricCard("ACCESS POINTS", apValue));
        metrics.add(metricCard("REGISTERED DEVICES", deviceValue));
        metrics.add(metricCard("ONLINE ACCESS POINTS", onlineValue));
        metrics.add(metricCard("BANDWIDTH IN USE", loadValue));
        panel.add(metrics, BorderLayout.NORTH);
        JLabel note = new JLabel("<html><div style='padding:18px'>Live overview of the simulation. Use the navigation to manage devices, access points and network activity.</div></html>");
        note.setForeground(Theme.MUTED);
        panel.add(note, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildTopology() {
        JPanel panel = screen("Network Topology");
        topologyText.setEditable(false);
        topologyText.setBackground(Theme.SURFACE);
        topologyText.setForeground(Theme.TEXT);
        topologyText.setFont(new Font("Monospaced", Font.PLAIN, 13));
        panel.add(new JScrollPane(topologyText), BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildDeviceScreen() {
        JPanel panel = screen("Device Management");
        JTable table = new JTable(deviceModel);
        styleTable(table);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.setOpaque(false);
        javax.swing.JTextField deviceId = new javax.swing.JTextField(10);
        javax.swing.JTextField apId = new javax.swing.JTextField(10);
        JButton connect = action("Connect to AP", true);
        JButton disconnect = action("Disconnect", false);
        JButton transfer = action("Transfer", false);
        JButton delete = action("Delete device", false);
        actions.add(new JLabel("Device ID")); actions.add(deviceId);
        actions.add(new JLabel("AP ID")); actions.add(apId);
        actions.add(connect); actions.add(disconnect); actions.add(transfer); actions.add(delete);
        connect.addActionListener(e -> showResult(controller.connect(apId.getText().trim(), deviceId.getText().trim())));
        disconnect.addActionListener(e -> showResult(controller.disconnect(deviceId.getText().trim())));
        transfer.addActionListener(e -> showResult(controller.transfer(deviceId.getText().trim(), apId.getText().trim())));
        delete.addActionListener(e -> showResult(controller.deleteDevice(deviceId.getText().trim())));
        panel.add(actions, BorderLayout.SOUTH);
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
        panel.add(actions, BorderLayout.SOUTH);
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
        panel.add(controls, BorderLayout.NORTH);
        JLabel hint = new JLabel("Generated objects are added to the existing in-memory simulation. Duplicate IDs are skipped.");
        hint.setForeground(Theme.MUTED);
        panel.add(hint, BorderLayout.CENTER);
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

    private JPanel metricCard(String label, JLabel value) {
        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(Theme.SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER),
            BorderFactory.createEmptyBorder(16, 17, 16, 17)));
        JLabel name = new JLabel(label);
        name.setForeground(Theme.MUTED);
        card.add(name, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        return card;
    }

    private JLabel metricValue() {
        JLabel label = new JLabel("0");
        label.setForeground(Theme.ACCENT);
        label.setFont(new Font("Segoe UI", Font.BOLD, 27));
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
        double max = controller.getMaxBandwidth();
        double used = controller.getUsedBandwidth();
        loadValue.setText(String.format(java.util.Locale.US, "%.1f / %.1f Mbps", used, max));
        refreshDevices();
        refreshAps();
        refreshTopology();
        refreshActivity();
    }

    private void refreshDevices() {
        deviceModel.setRowCount(0);
        Object[] devices = controller.getDevices();
        for (Object item : devices) {
            MobileDevices d = (MobileDevices) item;
            deviceModel.addRow(new Object[] { d.getDeviceId(), d.getDeviceName(), d.getMacAddress(),
                String.format(java.util.Locale.US, "%.1f Mbps", d.getBandwidthUsage()),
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
        StringBuilder out = new StringBuilder();
        Object[] aps = controller.getAccessPoints();
        for (Object item : aps) {
            Ap ap = (Ap) item;
            out.append(ap.checkIsOnline() ? "[ONLINE] " : "[OFFLINE] ")
               .append(ap.getAp()).append("  ").append(ap.getApName())
               .append("  | Load: ").append(String.format(java.util.Locale.US, "%.1f%%", ap.calculateLoad()))
               .append("\n");
            Object[] devices = controller.getDevices();
            for (Object dItem : devices) {
                MobileDevices d = (MobileDevices) dItem;
                if (ap.getAp().equals(d.getCurrentAp())) {
                    out.append("    └── ").append(d.getDeviceId()).append("  ")
                       .append(d.getDeviceName()).append("  | ")
                       .append(String.format(java.util.Locale.US, "%.1f Mbps", d.getBandwidthUsage()))
                       .append("\n");
                }
            }
            out.append("\n");
        }
        if (aps.length == 0) out.append("No access points yet. Open Simulation to generate access points and devices.");
        topologyText.setText(out.toString());
        activityText.setText(joinActivity());
    }

    private String joinActivity() {
        StringBuilder out = new StringBuilder();
        for (String entry : controller.getActivity()) out.append(entry).append("\n");
        if (out.length() == 0) out.append("No operations recorded yet.");
        return out.toString();
    }

    private void refreshActivity() { activityText.setText(joinActivity()); }
}