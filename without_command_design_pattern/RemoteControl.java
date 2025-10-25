public class RemoteControl {
    private Light light;

    public RemoteControl(Light light) {
        this.light = light;
    }
    
    public void pressLightOffButton() {
        this.light.turnOff();
    }

    public void pressLightOnButton() {
        this.light.turnOn();
    }
}
