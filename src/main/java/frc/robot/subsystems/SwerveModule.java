package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class SwerveModule extends SubsystemBase {
    private static TalonFX steerMotor;
    private static TalonFX driveMotor;

    public SwerveModule(int steerID, int driveID) {
        steerMotor = new TalonFX(steerID);
        driveMotor = new TalonFX(driveID);

        TalonFXConfiguration config = new TalonFXConfiguration();

        config.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        steerMotor.getConfigurator().apply(config);
        driveMotor.getConfigurator().apply(config);
    }

    public Command steerLow() {
        return run(() -> steerMotor.setVoltage(3));
    }

    public Command steerMediumLow() {
        return run(() -> steerMotor.setVoltage(6));
    }

    public Command steerMediumHigh() {
        return run(() -> steerMotor.setVoltage(9));
    }

    public Command steerHigh() {
        return run(() -> steerMotor.setVoltage(12));
    }

    public Command driveLow() {
        return run(() -> driveMotor.setVoltage(3));
    }

    public Command driveMediumLow() {
        return run(() -> driveMotor.setVoltage(6));
    }

    public Command driveMediumHigh() {
        return run(() -> driveMotor.setVoltage(9));
    }

    public Command driveHigh() {
        return run(() -> driveMotor.setVoltage(12));
    }
}
