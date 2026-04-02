package SmartSystem;

public class Fan extends Appliance implements Controllable {
    private int speed;
    private String mode;

    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public void operate() {
        System.out.println("Fan operating");
    }

    public void increase() { System.out.println("Speed up"); }
    public void decrease() { System.out.println("Speed down"); }
    public void reset() { System.out.println("Reset fan"); }
}