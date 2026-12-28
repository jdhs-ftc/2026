package org.firstinspires.ftc.teamcode.robot
import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.PIDFCoefficients
import org.firstinspires.ftc.teamcode.assistants.TicksHandler
import kotlin.math.absoluteValue

//LAUNCHER MOTORS MUST MUST MUST BE PLUGGED INTO PORTS 0 AND 3 OR IT WHILL HAVE PROBLEMS PERHAPS SAME WITH ANY OTHER ENCODER REQUIRED IDEALLY

//USE DcMotorEx to get access to the PIDF control

class Launcher {

    val PIDF_is_tuned = false //change to true once pidf values are tuned
    val tick= TicksHandler()

    val nectar = 67 //found nectar ticks
    val pollen = 67 //found pollen ticks

    //for reference
    val pollenrpm = 98 //nectar rpm = (nectar/2800)*6000
    val nectarrpm = 98 //pollen rpm = (pollen/2800)*6000
    val leftFlywheel: DcMotorEx
    val rightFlywheel: DcMotorEx
    var speed = 0.00 //changing variable holding target speed in ticks/sec
    //
    val acceptable_target_range = 25 //range in ticks/sec that flywheel is considered At Target
    val right_Flywheel_offset = 0.00
    val right_Flywheel_multiplyer = 1.00
    //new pidf vals for left flywheel
    val lP = 0.0
    val lI = 0.0
    val lD = 0.0
    val lF = 0.0
    //new pidf for right flywheel
    val rP = 0.0
    val rI = 0.0
    val rD = 0.0
    val rF = 0.0
    //compile PIDF values
    val leftPIDF = PIDFCoefficients(lP, lI, lD, lF);
    val rightPIDF = PIDFCoefficients(rP, rI, rD, rF);
    constructor(hardwareMap: HardwareMap){
        //get motors as an extended dc motor
        leftFlywheel = hardwareMap.get("LeftSpin") as DcMotorEx
        rightFlywheel = hardwareMap.get("RightSpin") as DcMotorEx
        //apply new pidf values if they are tuned
        if(PIDF_is_tuned){
            leftFlywheel.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, leftPIDF)
            rightFlywheel.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, rightPIDF)
        }
        //set to run with encoder
        leftFlywheel.mode = DcMotor.RunMode.RUN_USING_ENCODER
        rightFlywheel.mode = DcMotor.RunMode.RUN_USING_ENCODER

    }
    //note: overspeed is handled inside tickshandler only for setspeed and could murder the bot because of that. valor can fix if valor starts coding, otherwise i not touch
    private fun ApplySpeed(){
        @Suppress("UsePropertyAccessSyntax")
        leftFlywheel.setVelocity(speed)
        @Suppress("UsePropertyAccessSyntax")
        rightFlywheel.setVelocity((speed*right_Flywheel_multiplyer)+right_Flywheel_offset)
    }
    fun SetSpeed(newspeed: Double){
        speed = tick.toticks(newspeed)
        ApplySpeed()
    }
    fun incrementSpeed(increment: Int){
        speed += increment
        ApplySpeed()
    }
    fun spinPollen(){
        speed = pollen.toDouble()
        ApplySpeed()
    }
    fun spinNectar(){
        speed = nectar.toDouble()
        ApplySpeed()
    }
    fun isPollenSpeed(): Boolean{
        return isAtTarget(pollen)
    }
    fun isNectarSpeed(): Boolean{
        return isAtTarget(nectar)
    }
    fun isAtTarget(target: Int):Boolean {
        @Suppress("UsePropertyAccessSyntax")
        return ((leftFlywheel.getVelocity() - target).absoluteValue< acceptable_target_range && (rightFlywheel.getVelocity() - target).absoluteValue< acceptable_target_range)
    }


}