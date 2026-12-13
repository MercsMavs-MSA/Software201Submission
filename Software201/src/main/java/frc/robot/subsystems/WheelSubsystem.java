package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class WheelSubsystem extends SubsystemBase {

    private final TalonFX wheelMotor =
            new TalonFX(Constants.SPINDEXER_MOTOR_ID);

    private final VelocityVoltage request =
            new VelocityVoltage(0);

    public WheelSubsystem() {

        TalonFXConfiguration config = new TalonFXConfiguration();

        config.Slot0.kS = Constants.SPINDEXER_KS;
        config.Slot0.kV = Constants.SPINDEXER_KV;
        config.Slot0.kA = Constants.SPINDEXER_KA;
        config.Slot0.kP = Constants.SPINDEXER_KP;

        config.CurrentLimits.StatorCurrentLimitEnable = true;
        config.CurrentLimits.SupplyCurrentLimitEnable = true;

        config.CurrentLimits.StatorCurrentLimit = 80;
        config.CurrentLimits.SupplyCurrentLimit = 60;

        config.Feedback.SensorToMechanismRatio =
                Constants.SPINDEXER_GEAR_RATIO;

        wheelMotor.getConfigurator().apply(config);
    }

    public void goToVelocity(double rotationsPerSecond) {
        wheelMotor.setControl(
                request.withVelocity(rotationsPerSecond)
        );
    }
}