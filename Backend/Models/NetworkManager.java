class NetworkManager{
    private AccessPointManager apManager;
    private DeviceManager deviceManager;
        
        public NetworkManager(AccessPointManager apManager , DeviceManager deviceManager){
            if(apManager != null && deviceManager != null){
                this.deviceManager = deviceManager;
                this.apManager = apManager;
            }  
    }
    public boolean connectDevice(String ApId ,String devId){
        if(ApId == null || devId == null || ApId.trim().isEmpty() || devId.trim().isEmpty()){
            return false;
        }
        
        }
        }
