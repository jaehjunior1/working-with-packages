package SmartSystem;

public class Light extends Appliance implements Device {
    private int brightness;
    private String color;

    public int getBrightness() { return brightness; }
    public void setBrightness(int brightness) { this.brightness = brightness; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public void operate() {
        System.out.println("Light operating");
    }

    public void turnOn() { System.out.println("Light ON"); }
    public void turnOff() { System.out.println("Light OFF"); }
    public void getStatus() { System.out.println("Light status"); }
}



