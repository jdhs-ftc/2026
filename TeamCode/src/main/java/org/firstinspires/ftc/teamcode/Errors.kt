package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp

@TeleOp(name = "Errors", group = "Tests")

class Errors : LinearOpMode() {
    val valor = 4
    val strait = -1
    val forever = "a long time"
    override  fun runOpMode(){
        check(4==2, { "four is not two" })

        check(valor==strait, {"valor is not strait (the code checks this)"})

        check((forever=="a long time"), {"forever is a long time!!"})

        check("katie"=="kt", {"Notice: This line of kode was written in .kt on kate, for Katie. (because she not coding, and should?)"})

        throw Exception("not enough errors here")

        //blue
    }

}
