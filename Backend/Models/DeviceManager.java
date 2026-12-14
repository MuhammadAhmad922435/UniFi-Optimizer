public class DeviceManager {

    private class Node
    { 
        MobileDevices device;
        Node next;
        Node(MobileDevices device)
        {
            this.device = device;
            this.next = null;
        }
    }

    private Node head;
    private int deviceCount;


    public boolean addMobileDevice(MobileDevices device)
    {
        if (device == null)
        {
            return false;
        }

        Node newNode = new Node(device);
        if(head == null)
        {
            head = newNode;
            deviceCount++; 
            return true;
        }

        Node current = head;
        while(current.next!=null)
        {
        current = current.next;
        }
        current.next = newNode;
        deviceCount++;
        return true;
    }

  public boolean searchDevice(String deviceId)
{
    if (deviceId == null || deviceId.trim().isEmpty())
    {
        return false;
    }

    Node current = head;

    while (current != null)
    {
        if (current.device.getDeviceId().equalsIgnoreCase(deviceId))
        {
            return true;
        }

        current = current.next;
    }

    return false;
}  
}
