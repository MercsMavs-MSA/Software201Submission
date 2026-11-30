package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.TeleopCommands;
import frc.robot.subsystems.WheelSubsystem;

public class RobotContainer {
  // The robot's subsystems are defined here
  private final WheelSubsystem wheelSubsystem = new WheelSubsystem();
  private final TeleopCommands teleopCommands = new TeleopCommands(wheelSubsystem);

  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }

  private void configureBindings() {
    // Single command from teleop commands, holds B to spin wheel, release B to stop
    m_driverController.b().whileTrue(teleopCommands.spinWheelWhileHeld());

    // Sequential command from teleop commands, press A to spin wheel, wait 2 seconds, then stop
    m_driverController.a().onTrue(teleopCommands.spinThenStop());

    // Parallel command from teleop commands, press X to spin wheel and print message at the same time
    m_driverController.x().onTrue(teleopCommands.spinAndPrint());
  }

  public Command getAutonomousCommand() {
    return Commands.none();
  }
}
