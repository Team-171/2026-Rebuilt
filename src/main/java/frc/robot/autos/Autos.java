package frc.robot.autos;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj2.command.Command;

public class Autos {
    public static Command exampleAuto(){
        return null;
    }

    public static SendableChooser<Command> buildChooser(){
        SendableChooser<Command> sendableChooser = new SendableChooser<>();
        sendableChooser.setDefaultOption("Null", Autos.exampleAuto());

        return sendableChooser;
    }

    private Autos() {
        throw new UnsupportedOperationException("This is a utility class!");
    }
}
