package org.firstinspires.ftc.teamcode
//imports:
import com.qualcomm.hardware.lynx.LynxModule
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.util.ElapsedTime
import org.firstinspires.ftc.teamcode.robot.Drivetrain
import org.firstinspires.ftc.teamcode.robot.Intake
import org.firstinspires.ftc.teamcode.robot.Launcher


@TeleOp(name = "Tele Ops we are fire")
class TeleOp : LinearOpMode() {

    //jay makes a PIDF controller, also a brake threshold and heading Ks



    //jay saves the start pose and creates drivetrain var, as well as gamepads and speed and heading vars, and bools to decide wither to show various telemetry (do impliment this), and aimMode var and robot.
    //varois booleans to toggle showing/hiding various telemetries, turniong off not used ones hides cluttery unnescisary data, and minor perf boost
    val showDriverTel = true //important notices that are not nessicary when things are set up right.
    val showLoopTime = true
    val showWheelTel = true //cluttery
    val showStateTel = true
    val showIntakeTel = true
    val showFlywheelDebug = true
    val showExtraFlywheelDebug = true //not helpfull unless tuning and cluttery

    // have an int that holds index in an array for aimode or whatever, to advance you can go (Val+1)%Max (using modulus) perhaps
    var aiming = false
    //continual variables
    var rightTriggerHoldover = false //holds if it was triggered last iteration


    override fun runOpMode() {
        val time = ElapsedTime()
        telemetry.addData("State", "Preparing")
        telemetry.update()

        //Jay finds and saves the expansion and drive hub, I just making it quick, no distinction
        // Important Step 2: Get access to a list of Expansion Hub Modules to enable changing caching methods.
        val allHubs: List<LynxModule?>? = hardwareMap.getAll<LynxModule?>(LynxModule::class.java)

        //( by ASExtraLogging start? and april tag  enablement)

        //bulk caching enablement of manual mode (extra efficient)
        if (allHubs != null) {
            for (module in allHubs) {
                module?.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL)
            }
        }
        //Jay has: telemetry.msTransmissionInterval = 50
//        telemetry =
//            MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry, LogTelemetry())
        //unkonwn direct purpose, look into this

        //init drive classes
        val drivetrain = Drivetrain(hardwareMap)
        val launcher = Launcher(hardwareMap)
        val intake = Intake(hardwareMap)


        //jay sets light colour using robot.light.color = PoseStorage.currentTeam.color (saved posestorage of current team colour in Auto)


        //val to allow enabling feild centric mode
        var feildCentric = false
        //not ready yet, dont ever enable untill it does something

        //vars to use
        telemetry.addData("State", "Ready")
        telemetry.update()
        waitForStart()

        if (isStopRequested) return

        //runing loop
        while (opModeIsActive()) {
            //reset loop time, CLEAR BULK CACHEing

            // Important Step  using MANUAL mode, you must clear the BulkCache once per control cycle
            for (module in allHubs!!) {
                module!!.clearBulkCache()
            }


            //init a lot of booleans that define actions to do this turn, also drive modifiers
            //ensure: intake toggles, outake, transfer stop/start, aiming?, firing, shooter reverse, shooter on/off
            //mods
            val driveModeSnail = gamepad1.rightStickButtonWasPressed()
            val driveModeTurbo = false //not yet mapped - max speed
            val driveModeZoom = gamepad1.rightStickButtonWasReleased() //normal speed again


            //intake
            val intakeOn = gamepad1.right_bumper
            val outake = gamepad1.left_bumper

            //shooter
            val rightTriggerClicked: Boolean
            if (gamepad1.right_trigger > 0.6 && !rightTriggerHoldover) {rightTriggerClicked = true; rightTriggerHoldover = true} else {rightTriggerHoldover = false; rightTriggerClicked = false}
            val increase = gamepad1.dpadUpWasPressed()
            val decrease = gamepad1.dpadDownWasPressed()
            val smallIncrease = gamepad1.dpadRightWasPressed()
            val smallDecrease = gamepad1.dpadLeftWasPressed()

            //movement
            val vertical = gamepad1.left_stick_y.toDouble()
            val horizontal = gamepad1.left_stick_x.toDouble()
            val rotational = gamepad1.right_stick_x.toDouble()
            val startAim = gamepad1.aWasPressed()
            val stopaim = gamepad1.aWasReleased()//I do not like this
            //Y shall be used for other aiming function
            //gamepad1.start shall be used for a spec function, like change team, same with the
            //gamepad1.back also shall
            //dpad used for fine tunign functions like minor rev adjustments



            //put conditionals to deal with those


            //put vals for major/extra stuff, like dep stuff or switching teams

            //put speed handles (we may want like 70% speed to be default with a super speed mode as well as slow mode, also somewhere have a toggle for slow for little chillens
            if (driveModeZoom){drivetrain.setSpeed(0.7)}
            else if (driveModeSnail){drivetrain.setSpeed(0.3)}




            //Conditional Movement Code
            if (feildCentric) {
                //find vector of rotation and  team specific vector from feild
                //use triggers (only if over like 0.01 ish) to rotate target heading and reset driver turned
                //use jostick heading to modify base heading to get a new target heading, or if in shooting mode set to goal targeting heading using Apriltags
                //send this target heading to the jostickHeadingController pidf controller (angular)
                //jay has it auto turn towards artifacts, insert here
                //update the headign controller
                //pass axis motion controll as the adjusted vector of the inputs

            } else {
                //standared robot centric movement passed through directly to Drivetrain
                drivetrain.setMovementVector(vertical,horizontal, rotational)

            }

            //jay uses RR for all the controls, passing shooter spin up and spin down as run functions using RR
            //deal with shooter spinup/down, and speed, using the PIDF built into the motors!

            //PRIMARY SHOOTER/etc Code:
            if (intakeOn){
                if(outake){ intake.intake(-0.7) }
                else{intake.intake(1.0)}
            }
            if (rightTriggerClicked){launcher.setSpeed(0.255)}
            if (increase) {launcher.incrementSpeed(100)}
            else if (decrease) {launcher.incrementSpeed(-100)}
            else if (smallIncrease) {launcher.incrementSpeed(20)}
            else if (smallDecrease) {launcher.incrementSpeed(-20)}

            //TELEMETTRY
            //jay uses drawing to draw the field and robot, maybe make this work.
            //add to list of avg loop time used to find avg loop time, .removeFirst() if over a set size. (1000)
            telemetry.addData("Current State", "Running, Elapsed Time: $runtime")
            //add conditional telemetry outputs
            if (showDriverTel) {
                telemetry.addData("Drivetrain Mode", drivetrain.getModes())
            }
            if (showLoopTime) {

            }
            if (showWheelTel) {
                telemetry.addData("Wheel Vels in Ticks/sec", drivetrain.getWheelSpeeds())
            }
            if (showStateTel) {

            }
            if (showIntakeTel) {

            }
            if (showFlywheelDebug) {
                telemetry.addData("Flywheel Target in Ticks", launcher.targetSpeed)
                telemetry.addData("Flywheel % Target", ((launcher.targetSpeed/launcher.tick.maxTicks)*1000).toInt().toDouble()/10)
            }
            if (showExtraFlywheelDebug){
                telemetry.addData("Flywheel In Range", launcher.isAtTarget(launcher.targetSpeed.toInt()))
                telemetry.addData("Actual Flywheel Speed", launcher.getVelVel())
            }
            telemetry.update()

        }

    }

}
//adb connect 192.168.43.1