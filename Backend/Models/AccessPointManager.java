package Backend.Models;

public class AccessPointManager{

    private HashMap<String, Ap> e ;

    public AccessPointManager(int capacity) {
    if(capacity <= 0){
        throw  new IllegalArgumentException("invalid value");
    }
        e = new HashMap<>(capacity);
    }
    
       public boolean addAp(Ap AccessPoint ){
        if(AccessPoint == null){
            return false;
        }
        String ApId = AccessPoint.getAp();
        if(ApId == null || ApId.trim().isEmpty()){
            return false;
        }
        boolean available = e.containsKey(ApId);
        if(!available){
            e.put(ApId, AccessPoint);
            return true;
        }

        return false;

    }
    public Ap searchAp(String id){
        if(id == null || id.trim().isEmpty()){
            return null;
        }
        return e.get(id);
    }
    public boolean removeAp(String id){
        if(id  == null || id.trim().isEmpty()){
            return false;
        }
        Ap searchvalue = searchAp(id);
        if(searchvalue == null){
            return false;
        }
        int devicecount = searchvalue.getDeviceCount();
        if(devicecount > 0){
            return false;
        }
        e.remove(id);
        return true;
    }
    public int getApCount(){
        return e.size();
    }

    public Ap searchLeastAp(MobileDevices device){
        if(device ==null){
            return null;
        }
        Object[] Aps = e.values();
        Ap bestAp = null;
        double leastLoad = Double.POSITIVE_INFINITY;
        for(int i = 0 ; i < Aps.length ;i++){
            Ap AccessPoint = (Ap) Aps[i];
            if(AccessPoint.checkIsOnline() && AccessPoint.getAvailableDeviceCount() > 0 && AccessPoint.getAvailableBandWidth() >= device.getBandwidthUsage() 
            && !AccessPoint.getAp().equals(device.getCurrentAp())
            ){
                double load = ((AccessPoint.getCurrBandWidth() + device.getBandwidthUsage()) / AccessPoint.getMaxBandthWidth()) * 100;
                if(load < leastLoad){
                    leastLoad = load;
                    bestAp = AccessPoint;
                }
            }
        }
        return bestAp;

    }

    public int countOverloadAp(){
        Object[] devices = e.values();
        int count = 0;
        for(int i = 0 ; i < devices.length ; i++){
            Ap device = (Ap) devices[i];
            if(device.isOverLoad() && device.checkIsOnline()){
                count++;
            }
        }
        return count;
    }
    public int countOnlineAp(){
        Object[] devices = e.values();
        int count = 0;
        for(int i = 0 ; i < devices.length ; i++){
            Ap device = (Ap) devices[i];
            if(device.checkIsOnline()){
                count++;
            }
        }
        return count;
    }
    public double countOverallMaxBandWidth(){
        Object[] devices = e.values();
        double sum = 0;
        for(int i = 0 ; i < devices.length ; i++){
            Ap device = (Ap) devices[i];
            sum = sum + device.getMaxBandthWidth();
        }
        return sum;
       
    }
    public double countOnlineMaxBandwidth(){
    Object[] devices = e.values();
    double sum = 0;
    for(int i = 0; i < devices.length; i++){
        Ap device = (Ap) devices[i];
        if(device.checkIsOnline()){
            sum += device.getMaxBandthWidth();
            }
        }
    return sum;
    }
    public double countTotalBandWidthUsed(){
        Object[] devices = e.values();
        double sum = 0;
        for(int i = 0 ; i < devices.length ; i++){
            Ap device = (Ap) devices[i];
            if(device.checkIsOnline()){
            sum += device.getCurrBandWidth();
            }
        }
        return sum;
       
    }
    public Object[] getAllAccessPoints(){
    return e.values();
        }
    public String getDisplayInfo() {
    Object[] accessPoints = e.values();
    StringBuilder info = new StringBuilder();

    if (accessPoints.length == 0) {
        return "No Access Points Registered";
    }

    info.append("Total Access Points: ")
        .append(getApCount()).append("\n\n");

    for (int i = 0; i < accessPoints.length; i++) {
        Ap currentAp = (Ap) accessPoints[i];

        info.append(currentAp.getDisplayInfo());
        info.append("\n----------------------------\n");
    }

    return info.toString();
}
}