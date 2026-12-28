package org.firstinspires.ftc.teamcode.assistants

//i dunno why i wrote this, help

//this is a handling class to make using ticks for velocity easy, made Gobuilda Yellowjacket (it will work for whatever motor but max ticks and stuff are values defined for yellow jackets and would need to be changed)
//this goes up here to be top level (like static keyword in java)

class TicksHandler {
    //no constructor stuff need
    public val max_ticks: Int

    constructor(){max_ticks = 2800}
    constructor(newmax_ticks:Int){
        max_ticks = newmax_ticks
    }
    //this is a handling class for ticks per second and stuff
     public fun toticks(float: Double): Double {
        if (float>= -1.00 && float <= 1.00){
            return (float * max_ticks)
        }
        else if (float<-1){return ((-max_ticks).toDouble())}
        else {return (max_ticks.toDouble())}
    }
    public fun tofloat(ticks: Int): Double {
        if (ticks>=(0-max_ticks)&& ticks <= max_ticks) {
            return (ticks.toDouble() / max_ticks)
        }
        else if (ticks<max_ticks){return (-1.00)}
        else {return (1.00)}
    }


}