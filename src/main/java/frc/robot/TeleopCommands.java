package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.arm.ArmSubsystem;

public class TeleopCommands
{
    ArmSubsystem arm;
    public TeleopCommands(ArmSubsystem arm)
    {
        this.arm = arm;
    }

    public Command holdPivotUp() {
        return 
        Commands.startEnd(() -> arm.setPosition(0.39), 
        () -> arm.setPosition(0), arm);            
    }

    public Command sequentialPivotUp() {
        return 
        Commands.sequence(Commands.runOnce(() -> arm.setPosition(0.39),arm), 
        Commands.runOnce(() -> Commands.waitSeconds(2), arm), 
        Commands.runOnce(() -> arm.setPosition(0.0), arm));
    }

    public Command parallelPivotUp() {
        return 
        Commands.parallel(
            Commands.runOnce(() -> arm.setPosition(0.39), arm),
            Commands.print("Moving arm to 0.39"));            
    }

}