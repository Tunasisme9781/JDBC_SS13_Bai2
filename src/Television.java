public class Television extends Device implements Connectable{
    public Television(String id, String name) {
        super(id, name);
    }

    public Television() {
    }

    @Override
    public void connectWifi() {
        System.out.println("TV Connect Wifi");
    }

    @Override
    void turnOn() {
        System.out.println("TV is turning on");
    }

    @Override
    void turnOff() {
        System.out.println("TV is turning off");
    }
}
