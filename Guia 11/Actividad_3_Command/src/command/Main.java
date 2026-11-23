package command;

// Ejemplo de la guía
public class Main {

    public static void main(String[] args) {
        Light light = new Light();

        Command turnOn = new TurnOnLightCommand(light);
        Command turnOff = new TurnOffLightCommand(light);

        RemoteControl remote = new RemoteControl();

        // Turn light on
        remote.setCommand(turnOn);
        remote.pressButton();

        // Turn light off
        remote.setCommand(turnOff);
        remote.pressButton();
    }
}
