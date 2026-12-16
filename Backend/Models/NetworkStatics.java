package Backend.Models;
public class NetworkStatics{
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
    public double getNetworkLoad(){
        double used = apManager.countTotalBandWidthUsed();
        double total = apManager.countOnlineMaxBandwidth();
        if(total <= 0){
            return 0;
        }
        return(used / total) * 100;
    }
    public double getNetworkAvailableBandwidth(){
        return apManager.countOnlineMaxBandwidth()
           - apManager.countTotalBandWidthUsed();
    }
    public double getOverloadApPercentage(){
        double overloaded = apManager.countOverloadAp();
        double total = apManager.countOnlineAp();

        if(total == 0){
           return 0.0;
        }

        return (overloaded / total) * 100;
    }
    public double getOnlineApPercentage(){
        double online = apManager.countOnlineAp();
        double total = apManager.getApCount();

        if(total == 0){
           return 0.0;
        }

     return (online / total) * 100;
    }
    public boolean isNetworkOverload(){
        if(apManager.countOverloadAp() > 0){
            return true;
        }
        return false;
    }
    public String getNetworkStatistics() {
    StringBuilder info = new StringBuilder();

    info.append("===== Network Statistics =====\n\n");

    info.append("Total Access Points: ")
        .append(apManager.getApCount()).append("\n");

    info.append("Online Access Points: ")
        .append(apManager.countOnlineAp()).append("\n");

    info.append("Offline Access Points: ")
        .append(getOfflineApCount()).append("\n");

    info.append("Overloaded Access Points: ")
        .append(apManager.countOverloadAp()).append("\n");

    info.append("\n===== Bandwidth Statistics =====\n\n");

    info.append("Maximum Bandwidth: ")
        .append(apManager.countOverallMaxBandWidth())
        .append(" Mbps\n");
    info.append("Online Maximum Bandwidth: ")
        .append(apManager.countOnlineMaxBandwidth())
        .append(" Mbps\n");

    info.append("Used Bandwidth: ")
        .append(apManager.countTotalBandWidthUsed())
        .append(" Mbps\n");

    info.append("Available Bandwidth: ")
        .append(getNetworkAvailableBandwidth())
        .append(" Mbps\n");

    info.append("Network Load: ")
        .append(String.format("%.2f", getNetworkLoad()))
        .append("%\n");

    info.append("Overloaded AP Percentage: ")
        .append(String.format("%.2f", getOverloadApPercentage()))
        .append("%\n");

    info.append("Online AP Percentage: ")
        .append(String.format("%.2f", getOnlineApPercentage()))
        .append("%\n");

    info.append("\nNetwork Status: ")
        .append(isNetworkOverload() ? "Overloaded" : "Normal")
        .append("\n");

    return info.toString();
}
}