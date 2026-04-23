public class MainHub {
    public static void main(String[] args) {
        // Upcasting: SmartLamp disimpan dalam wadah SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.10");
        device.turnOn();

        // Downcasting: agar bisa akses connectWifi()
        if (device instanceof SmartLamp) {
            SmartLamp lamp = (SmartLamp) device;
            lamp.connectWifi();
        }
    }
}