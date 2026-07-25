public class SmartPhone extends Device implements Chargeable,Connectable{

    public SmartPhone(String id, String name) {
        super(id, name);
    }

    public SmartPhone() {
    }

    @Override
    public void charge() {
        System.out.println("SmartPhone is charging");
    }

    @Override
    public void connectWifi() {
        System.out.println("SmartPhone is connecting Wifi");
    }

    @Override
    void turnOn() {
        System.out.println("SmartPhone is turning on");
    }

    @Override
    void turnOff() {
        System.out.println("SmartPhone is turning off");
    }
}
