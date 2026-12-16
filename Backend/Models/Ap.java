
package Backend.Models;

import java.util.Arrays;
import java.util.Comparator;

public class Ap{
    private String ap;
    private String apName;
    private String macAddress;
    private double maxBandWidth;
    private double currBandWidth;
    private int deviceCount;
    private int maxDevices;
    private boolean isOnline;
    private MobileDevices head;

    public Ap(String ap , String apName , String macAddress , double maxBandWidth , int maxDevice){
        if(ap != null && !ap.trim().isEmpty() && maxBandWidth > 0 && Double.isFinite(maxBandWidth) && maxDevice > 0 ){
        this.ap = ap;
        this.apName = apName;
        this.macAddress = macAddress;
        this.maxBandWidth = maxBandWidth;
        this.currBandWidth = 0;
        this.maxDevices = maxDevice;
        this.head = null;
        this.isOnline = true;
        }
        else{
            throw new IllegalArgumentException("Invalid Values");
        }

    }
    public String getAp(){
        return ap;
    }
    
    public String getApName(){
        return apName;
    }

    public String getMacAddress(){
        return macAddress;
    }


    public double getMaxBandthWidth(){
        return maxBandWidth;
    }
    public double getCurrBandWidth(){
        return currBandWidth;
    }
    public void setCurrentBandWidth(double bandWidth){
        if(bandWidth >= 0 && bandWidth <= getMaxBandthWidth() ){
        this.currBandWidth = bandWidth;
        }
        
    }
    public int getDeviceCount(){
        return deviceCount;
    }
    private void setDeviceCount(int devCount){
        this.deviceCount = devCount;
    }
    public int getmaxDevice(){
        return maxDevices;
    }
    public boolean checkIsOnline(){
        return isOnline;
    }
    public void setonline(boolean status){
        this.isOnline = status;
    }

    public MobileDevices checkFirst(){
        return head;
    }
    public int getAvailableDeviceCount(){
        return getmaxDevice() - getDeviceCount();
    }






    public boolean addDevice(MobileDevices device){
        MobileDevices curr = checkFirst();
        if (device == null) {
        return false;
        }
        if(device.next != null){
            return false;
        }
        if(device.getDeviceId() == null || device.getDeviceId().trim().isEmpty()){
            return false;
        }
        if(!getAp().trim().isEmpty() && checkIsOnline() && getAvailableDeviceCount() > 0 && searchdevice(device.getDeviceId()) == null && device.getCurrentAp() == null){
        if(curr == null){
            head = device;
            setDeviceCount(getDeviceCount() + 1);
            head.updateCurrentAp(ap);
            return true;
        }
        while(curr.next != null){
            curr = curr.next;
        }
        device.updateCurrentAp(ap);
        curr.next = device;
        setDeviceCount(getDeviceCount() + 1);
        return true;
}

        return false;
    }

    public boolean removeDevice(String id){
        MobileDevices curr = head;
        if(curr == null){
            return false;
        }
        if(curr.getDeviceId().equals(id)){
            head = curr.next;
            curr.next = null;
            setDeviceCount(getDeviceCount() - 1);
            curr.updateCurrentAp(null);
            return true;
        }
        while(curr.next != null){
            if(curr.next.getDeviceId().equals(id)){
                MobileDevices node = curr.next;
                curr.next = curr.next.next; 
                node.next= null;
                setDeviceCount(getDeviceCount() - 1);
                node.updateCurrentAp(null);
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public MobileDevices searchdevice(String id){
        MobileDevices curr = head;
        if(curr == null){
            return null;
        }
        while(curr != null){
            if(curr.getDeviceId().equals(id)){
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }
    
    public double calculateLoad(){
        if(getMaxBandthWidth() > 0){
            return (getCurrBandWidth()/getMaxBandthWidth()) * 100; 
        }
        return 0.0;
    }

    public void updateCurrentBandWidth(double newBandWidth){
            setCurrentBandWidth(newBandWidth);
    }

    public boolean isOverLoad(){
        if(calculateLoad() >= 80 ){
            return true;
        }
        return false;
    }
    public double getAvailableBandWidth(){
        return getMaxBandthWidth() - getCurrBandWidth();
    }
    public String getDisplayInfo() {
    StringBuilder info = new StringBuilder();

    info.append("Access Point ID: ").append(ap).append("\n");
    info.append("Access Point Name: ").append(apName).append("\n");
    info.append("MAC Address: ").append(macAddress).append("\n");
    info.append("Maximum Bandwidth: ").append(maxBandWidth).append(" Mbps\n");
    info.append("Current Bandwidth: ").append(currBandWidth).append(" Mbps\n");
    info.append("Available Bandwidth: ").append(getAvailableBandWidth()).append(" Mbps\n");
    info.append("Load Percentage: ").append(calculateLoad()).append("%\n");
    info.append("Connected Devices: ").append(deviceCount).append("\n");
    info.append("Maximum Devices: ").append(maxDevices).append("\n");

    info.append("Online Status: ")
        .append(isOnline ? "Online" : "Offline").append("\n");

    info.append("AP Status: ")
        .append(isOverLoad() ? "Overloaded" : "Normal").append("\n");

    info.append("\nConnected Devices:\n");

    MobileDevices curr = head;
    int count = 1;

    if (curr == null) {
        info.append("No connected devices\n");
    }

    while (curr != null) {
        info.append(count).append(". ")
            .append(curr.getDeviceId()).append("\n");

        curr = curr.next;
        count++;
    }

    return info.toString();
}
public MobileDevices[] getDevicesByBandwidth(){
    MobileDevices[] devices = new MobileDevices[getDeviceCount()];
    MobileDevices curr = checkFirst();
    int index = 0;
    while (curr != null) { 
        devices[index] = curr;
        index++;
        curr = curr.next;
    }
    Arrays.sort(devices, Comparator
    .comparingDouble(MobileDevices::getBandwidthUsage)
    .thenComparingInt(MobileDevices::getInteractionCount));
    return devices;
}
}