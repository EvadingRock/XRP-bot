// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package frc.robot

import edu.wpi.first.wpilibj.Joystick
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard
import edu.wpi.first.wpilibj.xrp.XRPOnBoardIO
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.InstantCommand
import edu.wpi.first.wpilibj2.command.PrintCommand
import edu.wpi.first.wpilibj2.command.button.JoystickButton
import edu.wpi.first.wpilibj2.command.button.Trigger
import frc.robot.commands.ArcadeDrive
import frc.robot.commands.AutonomousDistance
import frc.robot.commands.AutonomousTime
import frc.robot.subsystems.Arm
import frc.robot.subsystems.Drivetrain

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the [Robot]
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
class RobotContainer {
    // The robot's subsystems and commands are defined here...
    private val m_drivetrain = Drivetrain()
    private val m_onboardIO = XRPOnBoardIO()
    private val m_arm = Arm()

    // Assumes a gamepad plugged into channel 0
    private val m_controller = Joystick(0)

    // Create SmartDashboard chooser for autonomous routines
    private val m_chooser = SendableChooser<Command>()

    /** The container for the robot. Contains subsystems, OI devices, and commands.  */
    init {
        // Configure the button bindings
        configureButtonBindings()
    }

    /**
     * Use this method to define your button->command mappings. Buttons can be created by
     * instantiating a [GenericHID] or one of its subclasses ([ ] or [XboxController]), and then passing it to a [ ].
     */
    private fun configureButtonBindings() {
        // Default command is arcade drive. This will run unless another command
        // is scheduled over it.
        m_drivetrain.defaultCommand = arcadeDriveCommand
        
        // Example of how to use the onboard IO
        val userButton = Trigger { m_onboardIO.userButtonPressed }
        userButton
            .onTrue(PrintCommand("USER Button Pressed"))
            .onFalse(PrintCommand("USER Button Released"))

        val joystickAButton = JoystickButton(m_controller, 1)
        joystickAButton
            .onTrue(InstantCommand({ m_arm.setAngle(45.0) }, m_arm))
            .onFalse(InstantCommand({ m_arm.setAngle(0.0) }, m_arm))

        val joystickBButton = JoystickButton(m_controller, 2)
        joystickBButton
            .onTrue(InstantCommand({ m_arm.setAngle(90.0) }, m_arm))
            .onFalse(InstantCommand({ m_arm.setAngle(0.0) }, m_arm))

        // Setup SmartDashboard options
        m_chooser.setDefaultOption("Auto Routine Distance", AutonomousDistance(m_drivetrain))
        m_chooser.addOption("Auto Routine Time", AutonomousTime(m_drivetrain))
        SmartDashboard.putData(m_chooser)
    }

    val autonomousCommand: Command
        /**
         * Use this to pass the autonomous command to the main [Robot] class.
         *
         * @return the command to run in autonomous
         */
        get() = m_chooser.selected

    val arcadeDriveCommand: Command
        /**
         * Use this to pass the teleop command to the main [Robot] class.
         *
         * @return the command to run in teleop
         */
        get() = ArcadeDrive(
            m_drivetrain,
            { -m_controller.getRawAxis(1) },
            { -m_controller.getRawAxis(0) })
}
