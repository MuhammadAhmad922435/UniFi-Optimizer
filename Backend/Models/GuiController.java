package Frontend;
import Backend.Models.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.swing.Timer;
public class GuiController {
    private final AccessPointManager apManager;
    private final DeviceManager deviceManager;
    private final NetworkManager networkManager;
    private final SimulationManager simulationManager;
    private final NetworkStatics statistics;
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
        statistics = new NetworkStatics(apManager);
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
    public double getMaxBandwidth() { return apManager.countOnlineMaxBandwidth(); }
    public double getInstalledBandwidth() { return apManager.countOverallMaxBandWidth(); }
    public int getOfflineApCount() { return statistics.getOfflineApCount(); }
    public double getNetworkLoad() { return statistics.getNetworkLoad(); }
    public double getAvailableBandwidth() { return statistics.getNetworkAvailableBandwidth(); }
    public double getOnlinePercentage() { return statistics.getOnlineApPercentage(); }
    public double getOverloadPercentage() { return statistics.getOverloadApPercentage(); }
    public String getStatistics() { return statistics.getNetworkStatistics(); }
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
    public boolean autoConnect(String deviceId) {
        boolean success = networkManager.autoConnect(deviceId);
        log(success, "Auto-connect " + deviceId);
        refresh();
        return success;
    }
    public int connectSamples() {
        int count = simulationManager.connectSampleDevices();
        log(true, "Auto-connected " + count + " registered devices");
        refresh();
        return count;
    }
    public int simulateBandwidth() {
        int count = simulationManager.simulateBandwidthUsage();
        log(true, "Bandwidth update accepted for " + count + " devices");
        refresh();
        return count;
    }
    public int simulateInteractions() {
        int count = simulationManager.simulateInteractions();
        log(true, "Generated " + count + " interactions");
        refresh();
        return count;
    }
    public boolean createOverload(String apId) {
        boolean success = simulationManager.createOverloadScenario(apId);
        log(success, "Create overload on " + apId);
        refresh();
        return success;
    }
    public int optimize() {
        int count = networkManager.optimizeNetwork();
        log(true, "Optimization: " + count + " transfers; " + getOverloadedApCount() + " APs still overloaded");
        refresh();
        return count;
    }
    public boolean reset() {
        boolean success = simulationManager.resetSimulation();
        log(success, "Reset simulation");
        refresh();
        return success;
    }
    public void stopRefresh() { if (refreshTimer != null) refreshTimer.stop(); }
    public List<String> getActivity() {
        return Collections.unmodifiableList(activity);
    }
    private void log(boolean success, String action) {
        activity.add(0, new Date() + " | " + (success ? "SUCCESS" : "FAILED") + " | " + action);
        if (activity.size() > 200) activity.remove(activity.size() - 1);
    }
}
