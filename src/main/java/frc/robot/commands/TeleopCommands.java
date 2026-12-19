package frc.robot.commands;

import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;

import frc.robot.subsystems.arm.ArmSubsystem;

public class TeleopCommands {
    private ArmSubsystem arm; 

    public TeleopCommands(ArmSubsystem arm) {
        this.arm = arm;
    }

    public Command singleCommand() {return Commands.startEnd(() -> arm.setPosition(0.39), () -> arm.setPosition(0));}

    public Command sequentialCommand() {
        return Commands.sequence(
            Commands.runOnce(() -> arm.setPosition(0.39)),
            Commands.waitSeconds(2),
            Commands.runOnce(() -> arm.setPosition(0))
        );
    }

    public Command parallelCommand() {
        double rotations = 0.39;
        return Commands.parallel(
            Commands.runOnce(() -> arm.setPosition(rotations)),
            Commands.runOnce(() -> System.out.println("Pivot set to " + rotations + "  rotations"))
        );
    }
}