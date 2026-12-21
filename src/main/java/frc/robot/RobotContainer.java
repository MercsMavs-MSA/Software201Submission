package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.arm.ArmSubsystem;
import frc.robot.subsystems.arm.ArmConstants.OperatorConstants;

public class RobotContainer {
  // The robot's subsystems are defined here
  private final ArmSubsystem pivot = new ArmSubsystem();
  private final TeleopCommands teleopCommands = new TeleopCommands(pivot);

  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }

  private void configureBindings() {
    m_driverController.b().whileTrue(teleopCommands.holdPivotUp());
    m_driverController.a().onTrue(teleopCommands.sequentialPivotUp());
    m_driverController.x().onTrue(teleopCommands.parallelPivotUp());
  }
}
