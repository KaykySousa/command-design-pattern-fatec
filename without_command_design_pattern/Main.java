public class Main {
    public static void main(String[] args) {
        Light light = new Light();
        RemoteControl remoteControl = new RemoteControl(light);

        remoteControl.pressLightOnButton();
        remoteControl.pressLightOffButton();
    }
}
