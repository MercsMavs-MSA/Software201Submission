package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.WheelSubsystem;

public class TeleopCommands {

    WheelSubsystem wheel;

    public TeleopCommands(WheelSubsystem wheel) {
        this.wheel = wheel;
    }

    public Command wheelWhileHeld() {
        return Commands.startEnd(
            () -> wheel.goToVelocity(0.39),
            () -> wheel.goToVelocity(0.0),
            wheel
        );
    }

    public Command wheelSequential() {
        return Commands.sequence(
            Commands.runOnce(
                () -> wheel.goToVelocity(0.39),
                wheel
            ),

            Commands.waitSeconds(2.0),

            Commands.runOnce(
                () -> wheel.goToVelocity(0.0),
                wheel
            )
        );
    }

    public Command wheelParallel() {
        return Commands.parallel(
            Commands.runOnce(
                () -> wheel.goToVelocity(0.39),
                wheel
            ),

            Commands.runOnce(
                () -> System.out.println("Parallel command is running!")
            )
        );
    }
}