package Backend.Models;
public class SimulationManager{
    private AccessPointManager apManager;
    private DeviceManager devManager;
    private NetworkManager networkManager;
    
    public SimulationManager(AccessPointManager apManager , DeviceManager devManager , NetworkManager networkManager){
        if(apManager != null && devManager != null && networkManager != null){
            this.apManager =apManager;
            this.devManager = devManager;
            this.networkManager = networkManager;
        }
        else{
            throw new IllegalArgumentException("Invalid");
        }
    }
    
    public void generateAccessPoints(int count){
        if(count <= 0 || count > 255){
            return ;
        }
        int countAddedAp = 0;
        for(int i = 1 ; i <= count ; i++){
            String ApId = "Ap " + i;
            String ApName = "Access Point " + i;
            String MacAddress = String.format("02:00:00:00:00:%02X" , i);
            Ap newAp = new Ap(ApId , ApName , MacAddress ,100 , 20);
            boolean addAp = apManager.addAp(newAp);
            if(addAp){
                countAddedAp++;
            }
        } 
        int countfailedAddAP =  count - countAddedAp;
    }
    public void generateMobileDevices(int count){

        if(count <= 0 || count > 255){
            return ;
        }
        int countAddMobiles = 0;
        for(int i = 1 ; i <= count ; i++){
            String MobileId = "Mobile " + i;
            MobileDevices mobile = devManager.searchDevice(MobileId);
            if(mobile != null){
               continue;
            }
            String MobileName = "Mobile Device " + i;
            String MacAddress = String.format("02:00:00:00:01:%02X" , i);
            double bandWidthUsage = generateRandomBandwidth();
            int interactionCount = 0;
            String currentAp = null;
            MobileDevices newMobile = new MobileDevices(MobileId , MobileName , MacAddress , bandWidthUsage , interactionCount , currentAp);
            boolean addMobile = devManager.addMobileDevice(newMobile);
            if(addMobile){
                countAddMobiles++;
            }
        }
        int countfailedMobile =  count - countAddMobiles;
    }
    public boolean simulateApStatus(String apId , boolean status){
        if(apId == null){
            return false;
        }
        Ap searchedAp  = apManager.searchAp(apId);
        if(searchedAp == null){
            return false;
        }
       searchedAp.setonline(status);
       if(!status){
        networkManager.handleOfflineAp(apId);
        }
       return true;
    }
    public double generateRandomBandwidth(){
    int randomvalue =(int)(Math.random() * 21);
    return randomvalue + 5;
}
public int connectSampleDevices(){
    Object[] devices = devManager.getAllDevices();
    int connectedCount = 0;
    for(int i = 0; i < devices.length; i++){
        MobileDevices device = (MobileDevices) devices[i];
        if(device.getCurrentAp() == null){
            if(networkManager.autoConnect(device.getDeviceId())){
                connectedCount++;
            }
        }
    }
    return connectedCount;
}
public int simulateBandwidthUsage(){
    Object[] devices = devManager.getAllDevices();
    int updatedCount = 0;
    for(int i = 0; i < devices.length; i++){
        MobileDevices device = (MobileDevices) devices[i];
        if(device.getCurrentAp() == null){
            continue;
        }
        Ap AccessPoint = apManager.searchAp(device.getCurrentAp());
        if(AccessPoint == null || !AccessPoint.checkIsOnline()){
            continue;
        }
        double newBandwidth = generateRandomBandwidth();
        if(networkManager.updateDeviceBandwidth(device.getDeviceId(), newBandwidth)){
            updatedCount++;
        }
    }
    return updatedCount;
}public int simulateInteractions(){
    Object[] devices = devManager.getAllDevices();
    int totalInteractions = 0;
    for(int i = 0; i < devices.length; i++){
        MobileDevices device = (MobileDevices) devices[i];
        if(device.getCurrentAp() == null){
            continue;
        }
        int interactions = (int)(Math.random() * 5) + 1;
        for(int j = 0; j < interactions; j++){
            if(networkManager.updateDeviceInteraction(device.getDeviceId())){
                totalInteractions++;
            }
            else{
                break;
            }
        }
    }
    return totalInteractions;
}
public boolean createOverloadScenario(String apId){
    if(apId == null || apId.trim().isEmpty()){
        return false;
    }
    Ap AccessPoint = apManager.searchAp(apId);
    if(AccessPoint == null || !AccessPoint.checkIsOnline()){
        return false;
    }
    if(AccessPoint.isOverLoad()){
        return true;
    }
    MobileDevices[] devices = AccessPoint.getDevicesByBandwidth();
    if(devices.length == 0){
        return false;
    }
    double targetBandwidth = AccessPoint.getMaxBandthWidth() * 0.85;
    double additionalBandwidth = targetBandwidth - AccessPoint.getCurrBandWidth();
    MobileDevices device = devices[devices.length - 1];
    double newBandwidth = device.getBandwidthUsage() + additionalBandwidth;
    boolean updated = networkManager.updateDeviceBandwidth(device.getDeviceId(), newBandwidth);
    return updated && AccessPoint.isOverLoad();
}public boolean resetSimulation(){
    Object[] devices = devManager.getAllDevices();
    for(int i = 0; i < devices.length; i++){
        MobileDevices device = (MobileDevices) devices[i];
        networkManager.deleteMobileDevice(device);
    }
    Object[] accessPoints = apManager.getAllAccessPoints();
    for(int i = 0; i < accessPoints.length; i++){
        Ap AccessPoint = (Ap) accessPoints[i];
        apManager.removeAp(AccessPoint.getAp());
    }
    return devManager.getDeviceCount() == 0 && apManager.getApCount() == 0;
}
}