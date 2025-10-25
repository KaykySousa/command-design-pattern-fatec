import command.Powerable;
import command.TurnOffCommand;
import command.TurnOnCommand;
import invoker.RemoteControl;
import receiver.Light;
import receiver.Tv;

public class CommandDesignPattern {
    public static void main(String[] args) {
        Powerable light = new Light();
        Powerable tv = new Tv();

        TurnOnCommand turnOnLightCommand = new TurnOnCommand(light);
        TurnOffCommand turnOffLightCommand = new TurnOffCommand(light);
        TurnOnCommand turnOnTvCommand = new TurnOnCommand(tv);
        TurnOffCommand turnOffTvCommand = new TurnOffCommand(tv);

        RemoteControl remoteControl = new RemoteControl();

        remoteControl.setCommand(turnOnLightCommand);
        remoteControl.pressButton();

        remoteControl.setCommand(turnOffLightCommand);
        remoteControl.pressButton();

        remoteControl.setCommand(turnOnTvCommand);
        remoteControl.pressButton();

        remoteControl.setCommand(turnOffTvCommand);
        remoteControl.pressButton();
    }
}