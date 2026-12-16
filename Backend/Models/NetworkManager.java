class NetworkManager{
    private AccessPointManager apManager;
    private DeviceManager deviceManager;
        
        public NetworkManager(AccessPointManager apManager , DeviceManager deviceManager){
            if(apManager != null && deviceManager != null){
                this.deviceManager = deviceManager;
                this.apManager = apManager;
            }  
    }
    public boolean connectDevice(String ApId , String devId){
        if(ApId == null || devId == null){
            return false;
        }
        Ap AccessPoint = apManager.searchAp(ApId);
        MobileDevices MobileDev = deviceManager.searchDevice(devId);
        if(AccessPoint ==  null || MobileDev  == null){
            return false;
        }
        double ApBandwidth = AccessPoint.getAvailableBandWidth();
        double MobileBandWidth = MobileDev.getBandwidthUsage();
        if(ApBandwidth < MobileBandWidth){
            return false;
        }
        boolean checkAdd = AccessPoint.addDevice(MobileDev);
        if(checkAdd){
            AccessPoint.setCurrentBandWidth(AccessPoint.getCurrBandWidth() + MobileBandWidth);
            return true;
        }
        return false;
    }
    
        public boolean deleteMobileDevice(MobileDevices device){
            if(device == null){
                return false;
            }
            if(device.getCurrentAp() == null){
                return deviceManager.removeMobileDevice(device.getDeviceId());

            }
            String currentId = device.getCurrentAp();
            Ap AccessPoint = apManager.searchAp(currentId);
            if(AccessPoint == null){
                return false;
            }
            boolean checkDelete = AccessPoint.removeDevice(device.getDeviceId());
            if(checkDelete){
                AccessPoint.setCurrentBandWidth(AccessPoint.getCurrBandWidth() - device.getBandwidthUsage());
                if(deviceManager.removeMobileDevice(device.getDeviceId())){
                    return true;
                }
                
            }
            return false;

        }
        }
