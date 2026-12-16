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
        public boolean DisconnectDevice(String Id){
            if(Id == null){
                return false;
            }
            MobileDevices device = deviceManager.searchDevice(Id);
            if(device == null){
                return false;
            }
            String Ap = device.getCurrentAp();
            if(Ap == null){
                return false;
            }
            Ap AccessPoint = apManager.searchAp(Ap);
            if(AccessPoint == null){
                return false;
            }
            boolean checkRemove = AccessPoint.removeDevice(Id);
            if(checkRemove){
                AccessPoint.setCurrentBandWidth(AccessPoint.getCurrBandWidth() - device.getBandwidthUsage());
                return true;
            }
            return false;
        }
        public boolean TransferDevice(String devId , String newAp){
            if(devId == null || newAp == null){
                return false;
            }
            MobileDevices dev = deviceManager.searchDevice(devId);
            if(dev == null){
                return false;
            }
            String currentAp = dev.getCurrentAp();
            if(currentAp == null || currentAp.equals(newAp)){
                return false;
            }
            Ap AccessPoint = apManager.searchAp(newAp);
            if(AccessPoint == null){
                return false;
            }
            if(AccessPoint.checkIsOnline() && AccessPoint.getAvailableDeviceCount() > 0 && AccessPoint.getAvailableBandWidth() >= dev.getBandwidthUsage()
            && AccessPoint.searchdevice(devId) == null
            ){
                boolean Disconnect = DisconnectDevice(devId);
                if(!Disconnect){
                    return false;
                }
                boolean Connected = connectDevice(newAp, devId);
                if(Connected){
                    return true;
                }
                boolean rollback = connectDevice(currentAp, devId);
                if(rollback){
                    return  false;
                }
            }
            

            return false;
        }
        public boolean autoConnect(String DevId){
            if(DevId == null){
                return false;
            }
            MobileDevices mobileDev = deviceManager.searchDevice(DevId);
            if(mobileDev == null){
                return false;
            }
            Ap bestAP = apManager.searchLeastAp(mobileDev);
            if(bestAP == null){
                return false;
            }
            String ApId = bestAP.getAp();
            if(ApId == null){
                return false;
            }
            boolean connectDevice = connectDevice(ApId, DevId);
            if(connectDevice){
                return true;
            }
            return false;
        }
        }
