package b4.model;

public class Television extends Device implements Connectable {

    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("Bật tivi: " + name);
    }

    @Override
    public void turnOff() {
        System.out.println("Tắt tivi: " + name);
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đang kết nối WiFi");
    }
}