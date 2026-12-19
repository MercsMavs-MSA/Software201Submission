package frc.robot;

import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.command2.button.Trigger;
import frc.robot.commands.TeleopCommands;
import frc.robot.subsystems.arm.ArmSubsystem;
import frc.robot.subsystems.arm.ArmConstants.OperatorConstants;


public class RobotContainer {
  // The robot's subsystems are defined here
  ArmSubsystem pivot = new ArmSubsystem();

  private final CommandXboxController m_driverController = new CommandXboxController(OperatorConstants.kDriverControllerPort);

  private final TeleopCommands teleopCommands = new TeleopCommands(pivot);

  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }

  private void configureBindings() {

    m_driverController.b().whileTrue(teleopCommands.singleCommand());

    m_driverController.a().onTrue(teleopCommands.sequentialCommand());

    m_driverController.x().onTrue(teleopCommands.parallelCommand());
  }
}
