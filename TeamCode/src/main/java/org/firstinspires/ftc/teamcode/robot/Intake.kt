package org.firstinspires.ftc.teamcode.robot

import com.qualcomm.robotcore.hardware.HardwareMap

class Intake {

    constructor(hardwareMap: HardwareMap){
        val intake = hardwareMap.get("Intake") as DcMotor
        
    }
    fun intake(speed: Double) {
        intake.setVelocity(speed)
    }
}