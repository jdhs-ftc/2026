package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.Disabled
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.DcMotorEx

@TeleOp(name = "Errors", group = "Tests")

class Errors : LinearOpMode() {
    val valor = 4
    val strait = -1
    val forever = "a long time"
    override  fun runOpMode(){
        check(4==2, { "four is not two" })

        check(valor==strait) {"valor is not strait"}

        check(false, {"blue"})
        throw Exception("not enough errors here")
        error("Katie isnt coding")

    }

}
