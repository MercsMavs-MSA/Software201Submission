package frc.robot.commands;
import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;

import frc.robot.subsystems.arm.ArmSubsystem;

public class TeleopCommands {
    public static final double rotations = 0.39; 
    private ArmSubsystem arm;

    public TeleopCommands(ArmSubsystem arm) {
        this.arm = arm;
    }

    public Command singleCommand() {
        return Commands.startEnd(() -> arm.goToPosition(rotations), () -> arm.goToPosition(0));
    }

    public Command sequentialCommand() {
        return Commands.sequence(
            Commands.runOnce(() -> arm.goToPosition(rotations)),
            Commands.waitSeconds(2),
            Commands.runOnce(() -> arm.goToPosition(0))
        );
    }

    public Command parallelCommand() {
        return Commands.parallel(
            Commands.runOnce(() -> arm.goToPosition(rotations)),
            Commands.runOnce(() -> System.out.println("Arm is moving to position: " + rotations))
        );
    }
}
