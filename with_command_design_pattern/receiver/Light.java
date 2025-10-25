package receiver;

import command.Powerable;

public class Light implements Powerable {
    private boolean on = false;

    public Light() {}

    public void turnOn() {
        this.on = true;
        System.out.println("A luz está ligada!");
    }

    public void turnOff() {
        this.on = false;
        System.out.println("A luz está desligada!");
    }

    public boolean isOn() {
        return this.on;
    }
}
