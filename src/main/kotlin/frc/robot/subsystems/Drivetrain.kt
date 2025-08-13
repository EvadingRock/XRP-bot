// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
package frc.robot.subsystems

import edu.wpi.first.util.sendable.SendableRegistry
import edu.wpi.first.wpilibj.BuiltInAccelerometer
import edu.wpi.first.wpilibj.Encoder
import edu.wpi.first.wpilibj.drive.DifferentialDrive
import edu.wpi.first.wpilibj.xrp.XRPGyro
import edu.wpi.first.wpilibj.xrp.XRPMotor
import edu.wpi.first.wpilibj2.command.SubsystemBase

class Drivetrain : SubsystemBase() {
    // The XRP has the left and right motors set to
    // channels 0 and 1 respectively
    private val m_leftMotor = XRPMotor(0)
    private val m_rightMotor = XRPMotor(1)

    // The XRP has onboard encoders that are hardcoded
    // to use DIO pins 4/5 and 6/7 for the left and right
    private val m_leftEncoder = Encoder(4, 5)
    private val m_rightEncoder = Encoder(6, 7)

    // Set up the differential drive controller
    private val m_diffDrive = DifferentialDrive(
        { speed: Double -> m_leftMotor.set(speed) },
        { speed: Double -> m_rightMotor.set(speed) })

    // Set up the XRPGyro
    private val m_gyro = XRPGyro()

    // Set up the BuiltInAccelerometer
    private val m_accelerometer = BuiltInAccelerometer()

    /** Creates a new Drivetrain.  */
    init {
        SendableRegistry.addChild(m_diffDrive, m_leftMotor)
        SendableRegistry.addChild(m_diffDrive, m_rightMotor)

        // We need to invert one side of the drivetrain so that positive voltages
        // result in both sides moving forward. Depending on how your robot's
        // gearbox is constructed, you might have to invert the left side instead.
        m_rightMotor.inverted = true

        // Use inches as unit for encoder distances
        m_leftEncoder.distancePerPulse =
            (Math.PI * kWheelDiameterInch) / kCountsPerRevolution
        m_rightEncoder.distancePerPulse =
            (Math.PI * kWheelDiameterInch) / kCountsPerRevolution
        resetEncoders()
    }

    fun arcadeDrive(xaxisSpeed: Double, zaxisRotate: Double) {
        m_diffDrive.arcadeDrive(xaxisSpeed, zaxisRotate)
    }

    fun resetEncoders() {
        m_leftEncoder.reset()
        m_rightEncoder.reset()
    }

    val leftEncoderCount: Int
        get() = m_leftEncoder.get()

    val rightEncoderCount: Int
        get() = m_rightEncoder.get()

    val leftDistanceInch: Double
        get() = m_leftEncoder.distance

    val rightDistanceInch: Double
        get() = m_rightEncoder.distance

    val averageDistanceInch: Double
        get() = (leftDistanceInch + rightDistanceInch) / 2.0

    val accelX: Double
        /**
         * The acceleration in the X-axis.
         *
         * @return The acceleration of the XRP along the X-axis in Gs
         */
        get() = m_accelerometer.x

    val accelY: Double
        /**
         * The acceleration in the Y-axis.
         *
         * @return The acceleration of the XRP along the Y-axis in Gs
         */
        get() = m_accelerometer.y

    val accelZ: Double
        /**
         * The acceleration in the Z-axis.
         *
         * @return The acceleration of the XRP along the Z-axis in Gs
         */
        get() = m_accelerometer.z

    val gyroAngleX: Double
        /**
         * Current angle of the XRP around the X-axis.
         *
         * @return The current angle of the XRP in degrees
         */
        get() = m_gyro.angleX

    val gyroAngleY: Double
        /**
         * Current angle of the XRP around the Y-axis.
         *
         * @return The current angle of the XRP in degrees
         */
        get() = m_gyro.angleY

    val gyroAngleZ: Double
        /**
         * Current angle of the XRP around the Z-axis.
         *
         * @return The current angle of the XRP in degrees
         */
        get() = m_gyro.angleZ

    /** Reset the gyro.  */
    fun resetGyro() {
        m_gyro.reset()
    }

    override fun periodic() {
        // This method will be called once per scheduler run
    }

    companion object {
        private const val kGearRatio = (30.0 / 14.0) * (28.0 / 16.0) * (36.0 / 9.0) * (26.0 / 8.0) // 48.75:1
        private const val kCountsPerMotorShaftRev = 12.0
        private const val kCountsPerRevolution = kCountsPerMotorShaftRev * kGearRatio // 585.0
        private const val kWheelDiameterInch = 2.3622 // 60 mm
    }
}
