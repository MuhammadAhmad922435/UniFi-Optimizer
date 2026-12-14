class NetworkStatics{
    private AccessPointManager apManager;
    public NetworkStatics(AccessPointManager apManager){
        if(apManager != null){
            this.apManager = apManager;
        }
        else{
            throw new IllegalArgumentException("invalid");
        }
    }
    public int getOfflineApCount(){
        int online = apManager.countOnlineAp();
        int total = apManager.getApCount();
        return total - online;
    }
    public double getNetworlLoad(){
        double used = apManager.countTotalBandWidthUsed();
        double total = apManager.countOverallMaxBandWidth();
        if(total <= 0){
            return 0;
        }
        return(used / total) * 100;
    }
}