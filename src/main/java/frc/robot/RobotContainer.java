package frc.robot;

import org.wpilib.command2.Command;
import org.wpilib.command2.button.CommandXboxController;
import frc.robot.commands.TeleopCommands;
import frc.robot.subsystems.arm.ArmSubsystem;

public class RobotContainer {

  //Initialize Subsystems
  private final ArmSubsystem arm = new ArmSubsystem();

  //Initialize Controller
  private final CommandXboxController controller = new CommandXboxController(0);

  //Initialize Commands
  private final TeleopCommands teleopCommands = new TeleopCommands(arm);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    controller.a().onTrue(teleopCommands.singleCommand());
    controller.b().onTrue(teleopCommands.sequentialCommand());
    controller.y().onTrue(teleopCommands.parallelCommand());
  }

  public Command getAutonomousCommand() {return null;}
}
