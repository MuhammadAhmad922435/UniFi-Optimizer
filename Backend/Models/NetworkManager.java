package Backend.Models;

public class NetworkManager{
    private AccessPointManager apManager;
    private DeviceManager deviceManager;
        
        public NetworkManager(AccessPointManager apManager , DeviceManager deviceManager){
            if(apManager != null && deviceManager != null){
                this.deviceManager = deviceManager;
                this.apManager = apManager;
            }
            else{
                throw new IllegalArgumentException("invalid values");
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
                double remainingBandwidth =
                    AccessPoint.getCurrBandWidth() - device.getBandwidthUsage();
                    if(AccessPoint.getDeviceCount() == 0){
                        remainingBandwidth = 0;
                    }

                AccessPoint.setCurrentBandWidth(remainingBandwidth);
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
            if(mobileDev.getCurrentAp() != null){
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
        public boolean updateDeviceBandwidth(String devId, double newBandwidth){

         if(devId == null || devId.trim().isEmpty() ||
         newBandwidth < 0 || !Double.isFinite(newBandwidth)){
                return false;
        }

        MobileDevices device = deviceManager.searchDevice(devId);

            if(device == null){
               return false;
            }

        double oldBandwidth = device.getBandwidthUsage();
        String currentAp = device.getCurrentAp();

          if(currentAp == null){
            device.updateBandwidthUsage(newBandwidth);
                return true;
        }

        Ap AccessPoint = apManager.searchAp(currentAp);

        if(AccessPoint == null){
           return false;
        }   

        double updatedBandwidth = AccessPoint.getCurrBandWidth() - oldBandwidth + newBandwidth;

            if(!Double.isFinite(updatedBandwidth) ||
            updatedBandwidth < 0 || updatedBandwidth > AccessPoint.getMaxBandthWidth()){
                return false;
            }

        device.updateBandwidthUsage(newBandwidth);
        AccessPoint.setCurrentBandWidth(updatedBandwidth);

            return true;
        }
        public boolean updateDeviceInteraction(String devId){

         if(devId == null || devId.trim().isEmpty()){
        return false;
        }

        MobileDevices device = deviceManager.searchDevice(devId);

        if(device == null){
           return false;
        }

        String currentAp = device.getCurrentAp();

        if(currentAp == null){
        return false;
        }

        Ap AccessPoint = apManager.searchAp(currentAp);

        if(AccessPoint == null || !AccessPoint.checkIsOnline()){
           return false;
        }

        device.updateInteractionCount();

        return true;
        }
        public int optimizeNetwork(){
            Object[] AccessPoints = apManager.getAllAccessPoints();
            int transferCounter = 0;
            for(int i = 0 ; i < AccessPoints.length ; i++){
                Ap AccessPoint = (Ap)AccessPoints[i];
                boolean checkOnline = AccessPoint.checkIsOnline();
                boolean isOverLoad = AccessPoint.isOverLoad();
                if(checkOnline && isOverLoad){
                    MobileDevices[] devices = AccessPoint.getDevicesByBandwidth();
                    for(int j  = 0 ; j < devices.length ; j++){
                        if(!AccessPoint.isOverLoad()){
                            break;
                        }
                        if(devices[j].getBandwidthUsage() <= 0){
                            continue;
                        }
                        Ap destinationAp = apManager.searchLeastAp(devices[j]);
                        if(destinationAp == null){
                            continue;
                        }
                        double projectOverload = ((destinationAp.getCurrBandWidth() + devices[j].getBandwidthUsage()) 
                        / destinationAp.getMaxBandthWidth()) * 100 ;
                        if(projectOverload >= 80){
                            continue;
                        }
                        boolean transfered = TransferDevice(devices[j].getDeviceId(), destinationAp.getAp());
                        if(transfered){
                            transferCounter++;
                        }
                    }
                }
            }
            return transferCounter;
        }
        public int handleOfflineAp(String apId){
            if(apId == null || apId.trim().isEmpty()){
                 return 0;
              }
             Ap AccessPoint = apManager.searchAp(apId);
                if(AccessPoint == null || AccessPoint.checkIsOnline()){
                   return 0;
                 }
            MobileDevices[] devices = AccessPoint.getDevicesByBandwidth();
            int transferCounter = 0;
            for(int i = 0; i < devices.length; i++){
           String devId = devices[i].getDeviceId();
            boolean disconnected = DisconnectDevice(devId);
            if(!disconnected){
            continue;
           }
           boolean connected = autoConnect(devId);
           if(connected){
            transferCounter++;
            }
        }
           return transferCounter;
        }
        }
