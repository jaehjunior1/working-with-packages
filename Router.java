package SmartSystem;

public class Router extends ElectronicDevice implements Connectable {
    private String ipAddress;
    private int ports;

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public int getPorts() { return ports; }
    public void setPorts(int ports) { this.ports = ports; }

    public void displayInfo() {
        System.out.println("Router info");
    }

    public void connect() { System.out.println("Connected"); }
    public void disconnect() { System.out.println("Disconnected"); }
    public void checkConnection() { System.out.println("Checking connection"); }
}
