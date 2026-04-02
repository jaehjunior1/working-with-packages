package SmartSystem;

public class AlarmSystem extends ElectronicDevice implements Alertable {
    private String alertType;
    private String status;

    public String getAlertType() { return alertType; }
    public void setAlertType(String alertType) { this.alertType = alertType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void displayInfo() {
        System.out.println("Alarm system info");
    }

    public void sendAlert() { System.out.println("Alert sent"); }
    public void receiveAlert() { System.out.println("Alert received"); }
    public void clearAlert() { System.out.println("Alert cleared"); }
}