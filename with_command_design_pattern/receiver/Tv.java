package receiver;

import command.Powerable;

public class Tv implements Powerable {
    private boolean on = false;

    public Tv() {}

    @Override
    public void turnOn() {
        this.on = true;
        System.out.println("Tv está ligada!");
    }

    @Override
    public void turnOff() {
        this.on = false;
        System.out.println("Tv está desligada!");
    }

    @Override
    public boolean isOn() {
        return this.on;
    }
}
