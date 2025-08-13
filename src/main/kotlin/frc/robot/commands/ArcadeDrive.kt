// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package frc.robot.commands

import edu.wpi.first.wpilibj2.command.Command
import frc.robot.subsystems.Drivetrain
import java.util.function.Supplier

class ArcadeDrive(
    private val m_drivetrain: Drivetrain,
    private val m_xaxisSpeedSupplier: Supplier<Double>,
    private val m_zaxisRotateSupplier: Supplier<Double>
) : Command() {
    /**
     * Creates a new ArcadeDrive. This command will drive your robot according to the speed supplier
     * lambdas. This command does not terminate.
     *
     * @param drivetrain The drivetrain subsystem on which this command will run
     * @param xaxisSpeedSupplier Lambda supplier of forward/backward speed
     * @param zaxisRotateSupplier Lambda supplier of rotational speed
     */
    init {
        addRequirements(m_drivetrain)
    }

    // Called when the command is initially scheduled.
    override fun initialize() {}

    // Called every time the scheduler runs while the command is scheduled.
    override fun execute() {
        m_drivetrain.arcadeDrive(m_xaxisSpeedSupplier.get(), m_zaxisRotateSupplier.get())
    }

    // Called once the command ends or is interrupted.
    override fun end(interrupted: Boolean) {}

    // Returns true when the command should end.
    override fun isFinished(): Boolean {
        return false
    }
}
