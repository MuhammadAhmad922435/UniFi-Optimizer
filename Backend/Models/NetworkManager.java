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
            if(device.getCurrentAp() == null){
                return false;
            }
            String currentId = device.getCurrentAp();
            Ap AccessPoint = apManager.searchAp(currentId);
            if(AccessPoint == null){
                return false;
            }
            boolean checkDelete = AccessPoint.removeDevice(device.getDeviceId());
            if(checkDelete){
                AccessPoint.setCurrentBandWidth(AccessPoint.getCurrBandWidth() - device.getBandwidthUsage());
                deviceManager.removeMobileDevice(device.getDeviceId());
                return true;
            }
            return false;

        }
        }
