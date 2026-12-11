// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.SwerveModule;

public class RobotContainer {
  // Initializes the objects of the controller and the swerve module you want to
  // test
  private SwerveModule swerveModule = new SwerveModule(0, 1);
  private CommandXboxController controller = new CommandXboxController(0);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    // Set the steer motor to a low speed
    controller.povDown().onTrue(swerveModule.steerLow()).onFalse(swerveModule.steerStop());

    // Set the steer motor to a medium low speed
    controller.povLeft().onTrue(swerveModule.steerMediumLow()).onFalse(swerveModule.steerStop());

    // Set the steer motor to a medium high speed
    controller.povRight().onTrue(swerveModule.steerMediumHigh()).onFalse(swerveModule.steerStop());

    // Set the steer motor to a high speed
    controller.povUp().onTrue(swerveModule.steerHigh()).onFalse(swerveModule.steerStop());

    // Set the drive motor to a low speed
    controller.a().onTrue(swerveModule.driveLow()).onFalse(swerveModule.driveStop());

    // Set the drive motor to a medium low speed
    controller.x().onTrue(swerveModule.driveMediumLow()).onFalse(swerveModule.driveStop());

    // Set the drive motor to a medium high speed
    controller.b().onTrue(swerveModule.driveMediumHigh()).onFalse(swerveModule.driveStop());

    // Set the drive motor to a high speed
    controller.y().onTrue(swerveModule.driveHigh()).onFalse(swerveModule.driveStop());
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
