package command;

public class TurnOffCommand implements Command {

    private Powerable powerable;

    public TurnOffCommand(Powerable powerable) {
        this.powerable = powerable;
    }

    public void execute() {
        powerable.turnOff();
    }
}
