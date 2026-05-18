package b4.presentation;

import b4.model.Chargeable;
import b4.model.Connectable;
import b4.model.Device;
import b4.model.Laptop;
import b4.model.SmartPhone;
import b4.model.Television;

public class Main {
    public static void main(String[] args) {
        Device[] devices = new Device[3];

        devices[0] = new SmartPhone(1, "iPhone 15");
        devices[1] = new Laptop(2, "Dell XPS");
        devices[2] = new Television(3, "Samsung TV");

        for (Device device : devices) {
            device.turnOn();

            if (device instanceof Connectable) {
                Connectable connectableDevice = (Connectable) device;
                connectableDevice.connectWifi();
            }

            if (device instanceof Chargeable) {
                Chargeable chargeableDevice = (Chargeable) device;
                chargeableDevice.charge();
            }

            device.turnOff();

            System.out.println("--------------------");
        }
    }
}