
public class Tv {

    // Data fields
    private int channel;
    private int volumeLevel;
    private boolean on;
    private String brand;
    private int screenSize;

    // Constructors
    public Tv() {
        // TODO: Implement no-arg constructor
        brand = "Generic";
        screenSize = 32;
        channel = 1;
        volumeLevel = 1;
        on = false;
    }

    public Tv(String brand, int screenSize) {
        // TODO: Implement parameterized constructor
        this.brand = brand;
        this.screenSize = screenSize;
        this.channel = 1;
        this.volumeLevel = 1;
        this.on = false;
    }

    // Methods
    public void turnOn() {
        // TODO: Implement
        on = true;
        System.out.println("TV is on.");
    }

    public void turnOff() {
        // TODO: Implement
        on = false;
        System.out.println("TV is off.");
    }

    public void setChannel(int newChannel) {
        // TODO: Implement with validation
        if (!on) {
            System.out.println("TV is off. ");
        } else if (newChannel < 1 && newChannel > 120) {
            System.out.println("Choose between 1 to 120.");
        } else {
            channel = newChannel;
        }
    }

    public void channelUp() {
        // TODO: Implement with wrapping
        if (on) {
            channel++;
            if (channel > 120) {
                channel = 1;
            }
        }
    }

    public void channelDown() {
        // TODO: Implement with wrapping
        if (on) {
            channel--;
            if (channel < 1) {
                channel = 120;
            }
        }
    }

    public void setVolume(int newVolumeLevel) {
        // TODO: Implement with validation
        if (!on) {
            System.out.println("TV is off.");
        } else if (newVolumeLevel < 1 || newVolumeLevel > 7) {
            System.out.println("Choose between 1 to 7 for volume.");
        } else {
            volumeLevel = newVolumeLevel;
        }
    }

    public void volumeUp() {
        // TODO: Implement with limit check
        if (on) {
            volumeLevel++;
            if (volumeLevel > 7) {
                System.out.println("Error.");
                volumeLevel = 7;
            }
        }

    }

    public void volumeDown() {
        // TODO: Implement with limit check
        if (on) {
            volumeLevel--;
            if (volumeLevel < 1) {
                System.out.println("Error.");
                volumeLevel = 1;
            }
        }
    }

    public String getStatus() {
        // TODO: Implement
        String status;
        if (on) {
            status = "TV is on.";
        } else {
            status = "TV is off.";
        }
        return "Brand: " + brand
                + ", Size: " + screenSize + "\""
                + ", Status: " + status
                + ", Channel: " + channel
                + ", Volume: " + volumeLevel;
    }

    @Override
    public String toString() {
        return brand + " TV (" + screenSize + " inches)";
    }

    // Getters
    public int getChannel() {
        return channel;
    }

    public int getVolumeLevel() {
        return volumeLevel;
    }

    public boolean isOn() {
        return on;
    }

    public String getBrand() {
        return brand;
    }

    public int getScreenSize() {
        return screenSize;
    }
}
