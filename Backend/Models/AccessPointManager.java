class AccessPointManager{

    HashMap<String, Ap> e ;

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
        if(devicecount <= 0){
            return false;
        }
        e.remove(id);
        return true;
    }
    public int getApCount(){
        return e.size();
    }

    public Ap searchLeastAp(MobileDevices device){

    }
}