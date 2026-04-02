package SmartSystem;

public class TemperatureSensor extends Sensor implements Monitorable {
    private double temperature;
    private String location;

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public void readValue() {
        System.out.println("Reading temperature");
    }

    public void startMonitoring() { System.out.println("Monitoring started"); }
    public void stopMonitoring() { System.out.println("Monitoring stopped"); }
    public void showReport() { System.out.println("Report shown"); }
}

