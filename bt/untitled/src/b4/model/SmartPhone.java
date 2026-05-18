package b4.model;

public class SmartPhone extends Device implements Connectable, Chargeable {

    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("Bật điện thoại: " + name);
    }

    @Override
    public void turnOff() {
        System.out.println("Tắt điện thoại: " + name);
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đang kết nối WiFi");
    }

    @Override
    public void charge() {
        System.out.println(name + " đang sạc pin");
    }
}