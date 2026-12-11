
package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

/**
 * Represents a swerve drive module containing a steering motor and a drive
 * motor.
 * <p>
 * This subsystem uses TalonFX motor controllers to control the steering and
 * driving functions of a swerve module. Both motors are configured to use
 * brake mode when no voltage is applied.
 * 
 * <p>
 * This class is not intended to be used as an actual swerve module and if
 * purely
 * for the the testing of the swerve module.
 */
public class SwerveModule extends SubsystemBase {
    private static TalonFX steerMotor;
    private static TalonFX driveMotor;

    /**
     * Constructs a new SwerveModule and initializes its steering and drive motors.
     * <p>
     * Both motors are configured with brake mode as their neutral mode.
     *
     * @param steerID CAN ID of the steering motor
     * @param driveID CAN ID of the drive motor
     */
    public SwerveModule(int steerID, int driveID) {
        steerMotor = new TalonFX(steerID, "Default Name");
        driveMotor = new TalonFX(driveID, "Default Name");

        TalonFXConfiguration config = new TalonFXConfiguration();

        config.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        steerMotor.getConfigurator().apply(config);
        driveMotor.getConfigurator().apply(config);
    }

    /**
     * Creates a command that runs the steering motor at 3 volts.
     *
     * @return command that continuously applies 3 volts to the steering motor
     */
    public Command steerLow() {
        return run(() -> steerMotor.setVoltage(3));
    }

    /**
     * Creates a command that runs the steering motor at 6 volts.
     *
     * @return command that continuously applies 6 volts to the steering motor
     */
    public Command steerMediumLow() {
        return run(() -> steerMotor.setVoltage(6));
    }

    /**
     * Creates a command that runs the steering motor at 9 volts.
     *
     * @return command that continuously applies 9 volts to the steering motor
     */
    public Command steerMediumHigh() {
        return run(() -> steerMotor.setVoltage(9));
    }

    /**
     * Creates a command that runs the steering motor at 12 volts.
     *
     * @return command that continuously applies 12 volts to the steering motor
     */
    public Command steerHigh() {
        return run(() -> steerMotor.setVoltage(12));
    }

    /**
     * Creates a command that stops the steering motor.
     *
     * @return command that stops the steering motor
     */
    public Command steerStop() {
        return run(() -> steerMotor.stopMotor());
    }

    /**
     * Creates a command that runs the drive motor at 3 volts.
     *
     * @return command that continuously applies 3 volts to the drive motor
     */
    public Command driveLow() {
        return run(() -> driveMotor.setVoltage(3));
    }

    /**
     * Creates a command that runs the drive motor at 6 volts.
     *
     * @return command that continuously applies 6 volts to the drive motor
     */
    public Command driveMediumLow() {
        return run(() -> driveMotor.setVoltage(6));
    }

    /**
     * Creates a command that runs the drive motor at 9 volts.
     *
     * @return command that continuously applies 9 volts to the drive motor
     */
    public Command driveMediumHigh() {
        return run(() -> driveMotor.setVoltage(9));
    }

    /**
     * Creates a command that runs the drive motor at 12 volts.
     *
     * @return command that continuously applies 12 volts to the drive motor
     */
    public Command driveHigh() {
        return run(() -> driveMotor.setVoltage(12));
    }

    /**
     * Creates a command that stops the drive motor.
     *
     * @return command that stops the drive motor
     */
    public Command driveStop() {
        return run(() -> driveMotor.stopMotor());
    }
}
