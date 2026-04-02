package SmartSystem;
public class SmartSystemMain {
    

    



    public static void main(String[] args) {
        
        Light light = new Light();
        light.setName("Living Room Light");
        light.setBrand("Philips");
        light.setBrightness(80);
        light.setColor("White");

        light.turnOn();
        light.operate();
        System.out.println("Brightness: " + light.getBrightness());
        System.out.println("Color:" + light.getColor());
        light.turnOff();

        System.out.println("---------------------");


        Fan fan = new Fan();
        fan.setName("Ceiling Fan");
        fan.setBrand("LG");
        fan.setSpeed(3);
        fan.setMode("Cool");

        fan.operate();
        fan.increase();
        System.out.println("Speed: " + fan.getSpeed());
        fan.decrease();
        fan.reset();

        System.out.println("--------------------");

        TemperatureSensor sensor = new TemperatureSensor();
        sensor.setType("Heat Sensor");
        sensor.setValue(36.5);
        sensor.setLocation("Room1");

        sensor.readValue();
        sensor.startMonitoring();
        System.out.println("Temperature: " + sensor.getValue());
        sensor.showReport();
        sensor.stopMonitoring();

        System.out.println("------------------");


        Router router = new Router();
        router.setModel("RTX-2000");
        router.setPower(50);
        router.setIpAddress("192.168.1.1");
        router.setPorts(4);

        router.displayInfo();
        router.connect();
        System.out.println("IP: " + router.getIpAddress());
        router.checkConnection();
        router.disconnect();

        System.out.println("-----------------------");

        AlarmSystem alarm = new AlarmSystem();
        alarm.setModel("SecureX");
        alarm.setPower(20);
        alarm.setAlertType("Fire");
        alarm.setStatus("Active");

        alarm.displayInfo();
        alarm.sendAlert();
        System.out.println("Alert Type: " + alarm.getAlertType());
        alarm.receiveAlert();
        alarm.clearAlert();

        System.out.println("------------------------");

        System.out.println("All systems tested successfully");
    }

    
}
