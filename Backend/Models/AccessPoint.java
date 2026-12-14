class Ap{
    private String ap;
    private String apName;
    private String macAddress;
    private double maxBandWidth;
    private double currBandWidth;
    private int deviceCount;
    private int maxDevices;
    private boolean isOnline;
    private devices head;

    public Ap(String ap , String apName , String macAddress , double maxBandWidth , int maxDevice){
        this.ap = ap;
        this.apName = apName;
        this.macAddress = macAddress;
        this.maxBandWidth = maxBandWidth;
        this.currBandWidth = 0;
        this.maxDevices = maxDevice;
        this.head = null;
        this.isOnline = true;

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

    public devices checkFirst(){
        return head;
    }
    public int getAvailableDeviceCount(){
        return getmaxDevice() - getDeviceCount();
    }






    public boolean addDevice(String id){
        devices newDev = new devices(id);
        devices curr = checkFirst();
        if (id == null || id.trim().isEmpty()) {
        return false;
}
        if(!getAp().trim().isEmpty() && checkIsOnline() && getAvailableDeviceCount() > 0 && !searchdevice(id)){
        if(curr == null){
            head = newDev;
            setDeviceCount(getDeviceCount() + 1);
            return true;
        }
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = newDev;
        setDeviceCount(getDeviceCount() + 1);
        return true;
}

        return false;
    }

    public boolean removeDevice(String id){
        devices curr = head;
        if(curr == null){
            return false;
        }
        if(curr.getId().equalsIgnoreCase(id)){
            head = curr.next;
            setDeviceCount(getDeviceCount() - 1);
            return true;
        }
        while(curr.next != null){
            if(curr.next.getId().equalsIgnoreCase(id)){
                curr.next = curr.next.next; 
                setDeviceCount(getDeviceCount() - 1);
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public boolean searchdevice(String id){
        devices curr = head;
        if(curr == null){
            return false;
        }
        while(curr != null){
            if(curr.getId().equalsIgnoreCase(id)){
                return true;
            }
            curr = curr.next;
        }
        return false;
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

    devices curr = head;
    int count = 1;

    if (curr == null) {
        info.append("No connected devices\n");
    }

    while (curr != null) {
        info.append(count).append(". ")
            .append(curr.getId()).append("\n");

        curr = curr.next;
        count++;
    }

    return info.toString();
}

}