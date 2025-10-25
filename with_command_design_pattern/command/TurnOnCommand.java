package command;

public class TurnOnCommand implements Command {

    private Powerable powerable;

    public TurnOnCommand(Powerable powerable) {
        this.powerable = powerable;
    }

    public void execute() {
        powerable.turnOn();
    }
}
