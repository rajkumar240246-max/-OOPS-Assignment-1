package polymorphism;

abstract class SmartDevice {
    String name;

    SmartDevice(String name) {
        this.name = name;
    }

    abstract void showStatus();
}

class SmartLight extends SmartDevice {
    boolean isOn;

    SmartLight(String name, boolean isOn) {
        super(name);
        this.isOn = isOn;
    }

    void showStatus() {
        System.out.println(name + " (Smart Light) is " + (isOn ? "ON" : "OFF"));
    }
}

class SmartFan extends SmartDevice {
    int speed;

    SmartFan(String name, int speed) {
        super(name);
        this.speed = speed;
    }

    void showStatus() {
        System.out.println(name + " (Smart Fan) speed is set to " + speed);
    }
}

class SmartSpeaker extends SmartDevice {
    int volume;

    SmartSpeaker(String name, int volume) {
        super(name);
        this.volume = volume;
    }

    void showStatus() {
        System.out.println(name + " (Smart Speaker) volume is " + volume);
    }
}

public class polymorphism {
    public static void main(String[] args) {
        // Create an array of SmartDevice objects
        SmartDevice[] devices = {
            new SmartLight("Living Room Light", true),
            new SmartFan("Bedroom Fan", 3),
            new SmartSpeaker("Kitchen Speaker", 7)
        };

        // Iterate and display statuses (Polymorphism in action)
        for (SmartDevice device : devices) {
            device.showStatus();
        }
    }
}