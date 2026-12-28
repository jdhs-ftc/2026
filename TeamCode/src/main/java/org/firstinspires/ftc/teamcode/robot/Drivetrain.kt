package org.firstinspires.ftc.teamcode.robot

import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotor.*
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.PIDFCoefficients
import kotlin.math.absoluteValue


//should use PIDF control for betterness //note that the theraetical max ticks/sec for 435 rpm is only 2781.1 per documentation
//for PIDF consider roadrunner defaults to @ExpansionHubPIDFVelocityParams(P=2.0, I=0.5, F=11.1)
//USE DcMotorEx to get access to the PIDF control

class Drivetrain {
    val childsafe = false //enables turtle turtle speeds
    val PIDFisTuned = false //change to true once pidf values are tuned
    val kP = 2.0
    val kI = 0.5
    val kD = 0.0
    val kF = 11.1
    val zeroPowerBrake = true //easy toggle in case causing issues //shorts the leads (in a good way) at 0 power to lock the wheels in place
    //val tick= TicksHandler(2781)// was going to use but needed different control over max val
    val maxTicks = 2781.1 //TODO find the real this number
    val frontLeft: DcMotorEx
    val frontRight: DcMotorEx
    val backLeft: DcMotorEx
    val backRight: DcMotorEx
    var speedMultiplier = 0.7
    var frontLeftVel = 0.0
    var frontRightVel = 0.0
    var backLeftVel = 0.0
    var backRightVel = 0.0

    //compile PIDF values
    val PIDF = PIDFCoefficients(kP,kI,kD,kF)
    constructor(hardwareMap: HardwareMap){
        //get motors as an extended dc motor
        frontLeft = hardwareMap.get("frontLeft") as DcMotorEx
        frontRight = hardwareMap.get("frontRight") as DcMotorEx
        backLeft = hardwareMap.get("backLeft") as DcMotorEx
        backRight = hardwareMap.get("backRight") as DcMotorEx
        //set directions //currently bugged
        // TODO:  frontLeft.setDirection(DcMotor.Direction.FORWARD)
        // TODO:  frontRight.setDirection(DcMotor.Direction.FORWARD)
        // TODO:  backLeft.setDirection(DcMotor.Direction.FORWARD)
        // TODO:  backRight.setDirection(DcMotor.Direction.FORWARD)


        //apply new pidf values if they are tuned
        if(PIDFisTuned){
            frontLeft.setPIDFCoefficients(RunMode.RUN_USING_ENCODER, PIDF)
            frontRight.setPIDFCoefficients(RunMode.RUN_USING_ENCODER, PIDF)
            backLeft.setPIDFCoefficients(RunMode.RUN_USING_ENCODER, PIDF)
            backRight.setPIDFCoefficients(RunMode.RUN_USING_ENCODER, PIDF)
        }
        //set to run with encoder
        frontRight.mode = RunMode.RUN_USING_ENCODER
        frontLeft.mode = RunMode.RUN_USING_ENCODER
        backLeft.mode = RunMode.RUN_USING_ENCODER
        backRight.mode = RunMode.RUN_USING_ENCODER
        //set brake behavior if enabled
        if (zeroPowerBrake){
            frontLeft.zeroPowerBehavior = ZeroPowerBehavior.BRAKE
            frontRight.zeroPowerBehavior = ZeroPowerBehavior.BRAKE
            backLeft.zeroPowerBehavior = ZeroPowerBehavior.BRAKE
            backRight.zeroPowerBehavior = ZeroPowerBehavior.BRAKE
        }

    }
    fun setSpeed(newSpeedMult: Double){
        speedMultiplier = if (newSpeedMult>0 && newSpeedMult<=1){newSpeedMult} else {0.7}
    }
    fun setMovementVector(drive: Double, strafe: Double, yaw: Double){
        val longitudal = drive*speedMultiplier
        val lateral = drive*speedMultiplier
        val axial = yaw*speedMultiplier

        //calc each wheel target vel
        frontLeftVel = drive + strafe - yaw;
        frontRightVel = drive - strafe + yaw;
        backLeftVel = drive - strafe - yaw;
        backRightVel = drive + strafe + yaw;

        //find the maximum one
        var max = Math.max(frontLeftVel.absoluteValue, frontRightVel.absoluteValue)
        max = Math.max(max, backLeftVel.absoluteValue)
        max = Math.max(max, backRightVel.absoluteValue)

        //use maximum as scaler to keep all in bounds if too large
        if (max>1) {
            frontLeftVel/=max
            frontRightVel/=max
            backLeftVel/=max
            backRightVel/=max
        }
        if (childsafe){
            frontLeftVel*=0.35
            frontRightVel*=.35
            backLeftVel*= 0.35
            backRightVel*=0.35
        }
        //send target velocity to each motor as ticks/sec, by multiplying by max ticks
        frontLeft.setVelocity(frontLeftVel*maxTicks)
        frontRight.setVelocity(frontRightVel*maxTicks)
        backLeft.setVelocity(backLeftVel*maxTicks)
        backRight.setVelocity(backRightVel*maxTicks)
    }
    fun getWheelSpeeds(): String {
        return (" front left: "+frontLeftVel+" front right: " + frontRightVel + "back left: "+backLeftVel + " back right: " + backRightVel)
    }
    fun getModes(): String {
        return if (childsafe) {("TURTLE MODE ON!!")} else{("zoom zoom")}
    }



}