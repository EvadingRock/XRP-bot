// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package frc.robot.subsystems

import edu.wpi.first.wpilibj.xrp.XRPServo
import edu.wpi.first.wpilibj2.command.SubsystemBase

class Arm : SubsystemBase() {
    // Device number 4 maps to the physical Servo 1 port on the XRP
    private val m_armServo = XRPServo(4)

    override fun periodic() {
        // This method will be called once per scheduler run
    }

    /**
     * Set the current angle of the arm (0 - 180 degrees).
     *
     * @param angleDeg Desired arm angle in degrees
     */
    fun setAngle(angleDeg: Double) {
        m_armServo.angle = angleDeg
    }
}
