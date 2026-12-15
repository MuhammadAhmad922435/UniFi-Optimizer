public class DeviceManager 
{
    private HashMap<String, MobileDevices> devices;

    public DeviceManager(int capacity) {
    if (capacity <= 0) {
        throw new IllegalArgumentException("Invalid capacity");
    }

    devices = new HashMap<>(capacity);
}

public boolean addMobileDevice(MobileDevices device) {

    if (device == null) {
        return false;
    }

    String id = device.getDeviceId();

    if (id == null || id.trim().isEmpty()) {
        return false;
    }

    if (devices.containsKey(id)) {
        return false;
    }

    devices.put(id, device);

    return true;
}

public boolean searchDevice(String deviceId) {

    if (deviceId == null || deviceId.trim().isEmpty()) {
        return false;
    }

    return devices.containsKey(deviceId);
}

public boolean removeMobileDevice(String deviceId) {

    if (deviceId == null || deviceId.trim().isEmpty()) {
        return false;
    }

    if (!devices.containsKey(deviceId)) {
        return false;
    }

    devices.remove(deviceId);

    return true;
}

public int getDeviceCount() {
    return devices.size();
}

public Object[] getAllDevices() {
    return devices.values();
}

}
