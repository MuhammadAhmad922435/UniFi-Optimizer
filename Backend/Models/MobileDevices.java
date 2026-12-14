public class MobileDevices {

    private String deviceId;
    private String deviceName;
    private String macAddress;
    private double bandwidthUsage;
    private int interactionCount;
    private String currentAp;
    


public MobileDevices(String deviceId, String deviceName, String macAddress, double bandwidthUsage, int interactionCount, String currentAp) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.macAddress = macAddress;
        this.bandwidthUsage = bandwidthUsage;
        this.interactionCount = interactionCount;
        this.currentAp = currentAp;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public double getBandwidthUsage() {
        return bandwidthUsage;
    }

    public int getInteractionCount() {
        return interactionCount;
    }

    public String getCurrentAp() {
        return currentAp;
    }

public void updateBandwidthUsage(double bandwidthUsage) {
        this.bandwidthUsage = bandwidthUsage;
    }

    public void updateInteractionCount(int interactionCount) {
        this.interactionCount = interactionCount;
    }

    public void updateCurrentAp(String currentAp) {
        this.currentAp = currentAp;
    }
}
