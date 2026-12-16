class SimulationManager{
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

    public boolean connectDevice(String ApId , String devId){
        if(ApId == null || devId == null){
            return false;
        }
        Ap AccessPoint = apManager.searchAp(ApId);
        MobileDevices MobileDev = devManager.searchDevice(devId);
        if(AccessPoint ==  null || MobileDev  == null){
            return false;
        }
        double ApBandwidth = AccessPoint.getAvailableBandWidth();
        double MobileBandWidth = MobileDev.getBandwidthUsage();
        if(ApBandwidth < MobileBandWidth){
            return false;
        }
        AccessPoint.addDevice(MobileDev);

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
       return true;
    }
    public double generateRandomBandwidth(){
    int randomvalue =(int)(Math.random() * 21);
    return randomvalue + 5;
}
}