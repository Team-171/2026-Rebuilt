// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import frc.robot.Constants.OIConstants;
import frc.robot.autos.Autos;
import frc.robot.subsystems.DriveSubsystem;

public class RobotContainer {
  private final SendableChooser<Command> autoChooser;
  XboxController m_driverController = new XboxController(OIConstants.kDriverControllerPort);
  // XboxController m_operatorController = new XboxController(OIConstants.kOperatorControllerPort);

  private DriveSubsystem m_driveSubsystem = new DriveSubsystem();

  public RobotContainer() {
    autoChooser = Autos.buildChooser();
    SmartDashboard.putData(autoChooser);

    configureBindings();

    m_driveSubsystem.setDefaultCommand(
        // The left stick controls translation of the robot.
        // Turning is controlled by the X axis of the right stick.
        new RunCommand(
            () -> m_driveSubsystem.drive(
                -(MathUtil.applyDeadband(m_driverController.getLeftY(), OIConstants.kDriveDeadband))
                    * Math.abs((MathUtil.applyDeadband(m_driverController.getLeftY(), OIConstants.kDriveDeadband))),
                -MathUtil.applyDeadband(m_driverController.getLeftX(), OIConstants.kDriveDeadband)
                    * Math.abs((MathUtil.applyDeadband(m_driverController.getLeftX(), OIConstants.kDriveDeadband))),
                -MathUtil.applyDeadband(m_driverController.getRightX(), OIConstants.kDriveDeadband)
                    * Math.abs((MathUtil.applyDeadband(m_driverController.getRightX(), OIConstants.kRotationDeadband))),
                false),
            m_driveSubsystem));
  }

  private void configureBindings() {
  }

  public Command getAutonomousCommand() {
    return autoChooser.getSelected();
  }
}
