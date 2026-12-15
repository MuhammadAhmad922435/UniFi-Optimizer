public class MobileDevices {

    private String deviceId;
    private String deviceName;
    private String macAddress;
    private double bandwidthUsage;
    private int interactionCount;
    private String currentAp;
    public MobileDevices next;
    


public MobileDevices(String deviceId, String deviceName, String macAddress, double bandwidthUsage, int interactionCount, String currentAp) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.macAddress = macAddress;
        this.bandwidthUsage = bandwidthUsage;
        this.interactionCount = interactionCount;
        this.currentAp = currentAp;
        this.next = null;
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

    public void updateInteractionCount( ) {
        this.interactionCount++;
    }

    public void updateCurrentAp(String currentAp) {
        this.currentAp = currentAp;
    }


public String getDeviceInfo() {
  return "Device ID: " + deviceId +
           "\nDevice Name: " + deviceName +
           "\nMAC Address: " + macAddress +
           "\nBandwidth Usage: " + bandwidthUsage +
           "\nInteraction Count: " + interactionCount +
           "\nCurrent AP: " + currentAp;
    }
}
