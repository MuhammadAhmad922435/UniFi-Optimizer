package Backend.Models;
public class DeviceManager{
    private HashMap<String, MobileDevices> devices;

    public DeviceManager(int capacity) 
    {
        if (capacity <= 0) 
        {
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

public MobileDevices searchDevice(String deviceId) {

    if (deviceId == null || deviceId.trim().isEmpty()) {
        return null;
    }

    return devices.get(deviceId);
}

public boolean removeMobileDevice(String deviceId) {

    if (deviceId == null || deviceId.trim().isEmpty()) {
        return false;
    }

    MobileDevices device = searchDevice(deviceId);
    if(device == null){
        return false;
    }
    if(device.getCurrentAp() != null){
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

public String getDisplayInfo() {

    Object[] allDevices = getAllDevices();
    StringBuilder info = new StringBuilder();

    if (allDevices.length == 0) {
        return "No Mobile Devices Registered";
    }

    info.append("Total Mobile Devices: ")
        .append(getDeviceCount()).append("\n\n");

    for (int i = 0; i < allDevices.length; i++) {

        MobileDevices currentDevice = (MobileDevices) allDevices[i];

        info.append(currentDevice.getDeviceInfo());
        info.append("\n----------------------------\n");
    }

    return info.toString();
}

}
