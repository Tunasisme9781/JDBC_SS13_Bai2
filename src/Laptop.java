public class Laptop extends Device implements Connectable,Chargeable {
    public Laptop(String id, String name) {
        super(id, name);
    }

    public Laptop() {
    }

    @Override
    public void charge() {
        System.out.println("Laptop is charging");
    }

    @Override
    public void connectWifi() {
        System.out.println("Laptop is connecting Wifi");
    }

    @Override
    void turnOn() {
        System.out.println("Laptop is turning on");
    }

    @Override
    void turnOff() {
        System.out.println("Laptop is turning off");
    }
}
