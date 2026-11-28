package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.TeleOp

//imports:




@TeleOp(name = "Tele Ops we are fire")
class

        //jay makes a pidf controller, i dunno why, also a brake threshold and heading Ks

        //Jay finds and saves the expansion

        //jay saves the start pose and creates drivetrain var, as well as gamepads and speed and heading vars, and bools to decide wither to show various telemetry (do impliment this), and aimMode var and robot.

        //I have idea: have an int that holds index in an array for aimode or whatever, to advance you can go (Val+1)%Max (using modulus) lowkey cooking

        //Jay has runopmode here. (followed by ASExtraLogging start? and april tag  enablement)
        //bulk caching
        //Jay has: telemetry.msTransmissionInterval = 50
//        telemetry =
//            MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry, LogTelemetry())
        //unkonwn direct purpose, look into this

        //init drive classes

        //jay sets light colour using robot.light.color = PoseStorage.currentTeam.color (saved posestorage of current team colour in Auto)


        //val to allow enabling feild centric mode
        val feildCentric = false
        val feildCentricWorks = false

        waitForStart()

        if (isStopRequested) return

        //runing loop
        while (opModeIsActive()){
            //reset loop time, CLEAR BULK CACHE

            currentGamepad1.copy(gamepad1)
            currentGamepad2.copy(gamepad2)
            //init a lot of booleans that define actions to do this turn, also drive modifiers
            //ensure: intake toggles, outake, transfer stop/start, aiming?, firing, shooter reverse, shooter on/off




            //put conditionals to deal with those








            //put vals for major/extra stuff, like dep stuff or switching teams

            //put speed handles (we may want like 70% speed to be default with a super speed mode as well as slow mode, also somewhere have a toggle for slow for little chillens


            if (feildCentric){
                //find vector of rotation and  team specific vector from feild
                //use triggers (only if over like 0.01 ish) to rotate target heading and reset driver turned
                //use jostick heading to modify base heading to get a new target heading, or if in shooting mode set to goal targeting heading using Apriltags
                //send this target heading to the jostickHeadingController pidf controller (angular)
                //jay has it auto turn towards artifacts, insert here
                //update the headign controller
                //pass axis motion controll as the adjusted vector of the inputs

            }
            else{
                //standared robot centric movement
            }
            //jay uses RR for all the controls, passing shoo










        }