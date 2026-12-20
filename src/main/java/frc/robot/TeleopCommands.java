package frc.robot;

import static edu.wpi.first.units.Units.Milliseconds;
import static edu.wpi.first.units.Units.Seconds;

import edu.wpi.first.units.measure.Time;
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

    // TODO: your code here
    public Command posThenZero(double pos) {
        return Commands.startEnd(
            () -> {
                arm.setPosition(pos);
            },
            () -> {
                arm.setPosition(0);
            },
            arm
        );
    }

    public Command posThenZeroDelay(double pos, double delayMs) {
        return Commands.sequence(
            Commands.runOnce(
                () -> {
                    arm.setPosition(pos);
                },
                arm
            ),
            Commands.waitTime(Milliseconds.of(delayMs)),
            Commands.runOnce(
                () -> {
                    arm.setPosition(0);
                },
                arm
            )
        );
    }

    public Command posAndPrint(double pos) {
        return Commands.parallel(
            Commands.runOnce(
                () -> {
                    arm.setPosition(pos);
                },
                arm
            ),
            Commands.runOnce(
                () -> {
                    System.out.println("Arm set to %f".formatted(pos));
                }
            )
        );
    }
}