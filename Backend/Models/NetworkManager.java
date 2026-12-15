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

        public boolean deleteMobileDevice(MobileDevices device){
            String currentId = device.getCurrentAp();
            Ap AccessPoint = apManager.searchAp(currentId);
            if(AccessPoint == null){
                return false;
            }
            boolean checkDelete = AccessPoint.removeDevice(currentId);
            if(checkDelete){
                return true;
            }
            return false;

        }
        }
