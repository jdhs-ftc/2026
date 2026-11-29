package org.firstinspires.ftc.teamcode
//imports:
import com.qualcomm.hardware.lynx.LynxModule
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.util.ElapsedTime
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.HardwareMap





@TeleOp(name = "Tele Ops we are fire")
class TeleOp : LinearOpMode() {

    //jay makes a pidf controller,, also a brake threshold and heading Ks

    //Jay finds and saves the expansion and drive hub, I just making it quick, no distinction
    // Important Step 2: Get access to a list of Expansion Hub Modules to enable changing caching methods.
    val allHubs: List<LynxModule?>? = hardwareMap.getAll<LynxModule?>(LynxModule::class.java)

    //jay saves the start pose and creates drivetrain var, as well as gamepads and speed and heading vars, and bools to decide wither to show various telemetry (do impliment this), and aimMode var and robot.
    //varois booleans to toggle showing/hiding various telemetries, turniong off not used ones hides cluttery unnescisary data, and minor perf boost
    val showDriverTel = true
    val showLoopTime = true
    val showWheelTel = true
    val showStateTel = true
    val showIntakeTel = true
    val showShooterTel = true

    // have an int that holds index in an array for aimode or whatever, to advance you can go (Val+1)%Max (using modulus) lowkey cooking
    var Aiming = false



    override fun runOpMode() {

        val time = ElapsedTime()

        //( by ASExtraLogging start? and april tag  enablement)

        //bulk caching enablement of manual mode (extra efficient)
        for (module in allHubs) {
            module.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL)
        }
        //Jay has: telemetry.msTransmissionInterval = 50
//        telemetry =
//            MultipleTelemetry(telemetry, FtcDashboard.getInstance().telemetry, LogTelemetry())
        //unkonwn direct purpose, look into this

        //init drive classes

        //jay sets light colour using robot.light.color = PoseStorage.currentTeam.color (saved posestorage of current team colour in Auto)


        //val to allow enabling feild centric mode
        val feildCentric = false
        val feildCentricToggleable = false

        //vars to use
        var speed = 1.00

        waitForStart()

        if (isStopRequested) return

        //runing loop
        while (opModeIsActive()) {
            //reset loop time, CLEAR BULK CACHEing


            // Important Step  using MANUAL mode, you must clear the BulkCache once per control cycle
            for (module in allHubs!!) {
                module!!.clearBulkCache()
            }

            currentGamepad1.copy(gamepad1)
            currentGamepad2.copy(gamepad2)
            //init a lot of booleans that define actions to do this turn, also drive modifiers
            //ensure: intake toggles, outake, transfer stop/start, aiming?, firing, shooter reverse, shooter on/off
            val driveModeSnail = false //not yet mapped
            val driveModeTurbo = false //not yet mapped
            val driveModeZoom = true //not yet mapped
            val driveModeLocalOvveride = false //not yet mapped
            val IntakeToggled = gamepad1.xWasPressed()
            val IntakeOn = gamepad1.leftBumperWasPressed()
            val IntakeOff = gamepad1.leftBumperWasReleased()
            val Outake = gamepad1.b
            val drive = gamepad1.left_stick_y
            val strafe = gamepad1.left_stick_x
            val axial = gamepad1.right_stick_x
            val startAim = gamepad1.aWasPressed()
            val stopaim = gamepad1.aWasReleased()//I do not like this
            //Y shall be used for other aiming function
            //gamepad1.start shall be used for a spec function, like change team, same with the
            //gamepad1.back also shall
            //dpad used for fine tunign functions like minor rev adjustments



            //put conditionals to deal with those


            //put vals for major/extra stuff, like dep stuff or switching teams

            //put speed handles (we may want like 70% speed to be default with a super speed mode as well as slow mode, also somewhere have a toggle for slow for little chillens


            if (feildCentric) {
                //find vector of rotation and  team specific vector from feild
                //use triggers (only if over like 0.01 ish) to rotate target heading and reset driver turned
                //use jostick heading to modify base heading to get a new target heading, or if in shooting mode set to goal targeting heading using Apriltags
                //send this target heading to the jostickHeadingController pidf controller (angular)
                //jay has it auto turn towards artifacts, insert here
                //update the headign controller
                //pass axis motion controll as the adjusted vector of the inputs

            } else {
                //standared robot centric movement
            }
            //jay uses RR for all the controls, passing shooter spin up and spin down as run functions using RR
            //deal with shooter spinup/down, and speed, using the PIDF built into the motors!

            //TELEMETTRY
            //jay uses drawing to draw the feild and robot, maybye make this work.
            //add to list of avg loop time used to find avg loop time, .removeFirst() if over a set size. (1000)

            //add conditional telemetry outputs


        }

    }

}