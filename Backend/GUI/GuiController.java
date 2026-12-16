import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.swing.Timer;

/** Coordinates UI actions with the existing simulation managers. */
public class GuiController {
    private final AccessPointManager apManager;
    private final DeviceManager deviceManager;
    private final NetworkManager networkManager;
    private final SimulationManager simulationManager;
    private final List<String> activity = new ArrayList<String>();
    private MainFrame frame;
    private Timer refreshTimer;

    public GuiController(AccessPointManager ap, DeviceManager devices,
                         NetworkManager network, SimulationManager simulation) {
        if (ap == null || devices == null || network == null || simulation == null) {
            throw new IllegalArgumentException("Backend managers cannot be null.");
        }
        apManager = ap;
        deviceManager = devices;
        networkManager = network;
        simulationManager = simulation;
    }

    public void attach(MainFrame mainFrame) {
        frame = mainFrame;
        refresh();
        refreshTimer = new Timer(2000, e -> refresh());
        refreshTimer.start();
    }

    public void refresh() {
        if (frame != null) frame.refreshData();
    }

    public int getApCount() { return apManager.getApCount(); }
    public int getDeviceCount() { return deviceManager.getDeviceCount(); }
    public int getOnlineApCount() { return apManager.countOnlineAp(); }
    public int getOverloadedApCount() { return apManager.countOverloadAp(); }
    public double getUsedBandwidth() { return apManager.countTotalBandWidthUsed(); }
    public double getMaxBandwidth() { return apManager.countOverallMaxBandWidth(); }
    public Object[] getDevices() { return deviceManager.getAllDevices(); }
    public Object[] getAccessPoints() { return apManager.getAllAccessPoints(); }

    public boolean connect(String apId, String deviceId) {
        boolean success = networkManager.connectDevice(apId, deviceId);
        log(success, "Connect " + deviceId + " to " + apId);
        refresh();
        return success;
    }

    public boolean disconnect(String deviceId) {
        boolean success = networkManager.DisconnectDevice(deviceId);
        log(success, "Disconnect device " + deviceId);
        refresh();
        return success;
    }

    public boolean transfer(String deviceId, String apId) {
        boolean success = networkManager.TransferDevice(deviceId, apId);
        log(success, "Transfer " + deviceId + " to " + apId);
        refresh();
        return success;
    }

    public boolean deleteDevice(String deviceId) {
        MobileDevices device = deviceManager.searchDevice(deviceId);
        boolean success = device != null && networkManager.deleteMobileDevice(device);
        log(success, "Delete device " + deviceId);
        refresh();
        return success;
    }

    public void generateAccessPoints(int count) {
        int before = getApCount();
        simulationManager.generateAccessPoints(count);
        int added = getApCount() - before;
        log(added > 0, "Generate access points: " + added + " added");
        refresh();
    }

    public void generateDevices(int count) {
        int before = getDeviceCount();
        simulationManager.generateMobileDevices(count);
        int added = getDeviceCount() - before;
        log(added > 0, "Generate mobile devices: " + added + " added");
        refresh();
    }

    public boolean setApStatus(String apId, boolean online) {
        boolean success = simulationManager.simulateApStatus(apId, online);
        log(success, (online ? "Bring online " : "Take offline ") + apId);
        refresh();
        return success;
    }

    public List<String> getActivity() {
        return Collections.unmodifiableList(activity);
    }

    private void log(boolean success, String action) {
        activity.add(0, new Date() + " | " + (success ? "SUCCESS" : "FAILED") + " | " + action);
        if (activity.size() > 200) activity.remove(activity.size() - 1);
    }
}