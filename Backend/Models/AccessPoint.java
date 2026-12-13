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

    public Ap(String ap , String apName , String macAddress , double maxBandWidth){
        this.ap = ap;
        this.apName = apName;
        this.macAddress = macAddress;
        this.maxBandWidth = maxBandWidth;
        this.currBandWidth = 0;
        this.deviceCount = 0;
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
    public int getDeviceCount(){
        return deviceCount;
    }
    public void changeDeviceCount(){

    }
    public boolean checkIsOnline(){
        return isOnline;
    }

    public devices checkFirst(){
        return head;
    }






    public boolean addDevice(String id){
        devices newDev = new devices(id);
        devices curr = checkFirst();
        
        if(curr == null){
            head = newDev;
            return true;
        }
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = newDev;
        
        return true;
    }

    public boolean removeDevice(String id){
        devices curr = head;
        if(curr == null){
            return false;
        }
        while(curr != null){
            if(curr.next.getId().equalsIgnoreCase(id)){
                curr.next = curr.next.next; 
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

}