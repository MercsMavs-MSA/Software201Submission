package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants.WheelConstants;
import frc.robot.subsystems.Wheel_subsystem;

public class TeleopCommands {
  private final WheelSubsystem wheelSubsystem;

  public TeleopCommands(WheelSubsystem wheelSubsystem) {
    this.wheelSubsystem = wheelSubsystem;
  }

  // Single command, spins wheel while held, stops when released
  public Command spinWheelWhileHeld() {
    return Commands.startEnd(
        () -> wheelSubsystem.goToVelocity(WheelConstants.WHEEL_TARGET_VELOCITY_RPS),
        wheelSubsystem::stop,
        wheelSubsystem);
  }

  // Sequential command, spins wheel, waits 2 seconds, then stops
  public Command spinThenStop() {
    return Commands.sequence(
        Commands.runOnce(
            () -> wheelSubsystem.goToVelocity(WheelConstants.WHEEL_TARGET_VELOCITY_RPS),
            wheelSubsystem),
        Commands.waitSeconds(2.0),
        Commands.runOnce(wheelSubsystem::stop, wheelSubsystem));
  }

  // Parallel command, spins wheel and prints a message at the same time
  public Command spinAndPrint() {
    return Commands.parallel(
        Commands.runOnce(
            () -> wheelSubsystem.goToVelocity(WheelConstants.WHEEL_TARGET_VELOCITY_RPS),
            wheelSubsystem),
        Commands.runOnce(() -> System.out.println("Spinning wheel to target velocity")));
  }
}
