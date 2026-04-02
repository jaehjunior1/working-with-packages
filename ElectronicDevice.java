package SmartSystem;

public abstract class ElectronicDevice {
    private int power;
    private String model;

    public int getPower() { return power; }
    public void setPower(int power) { this.power = power; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public abstract void displayInfo();
}
