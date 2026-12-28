package org.firstinspires.ftc.teamcode.assistants

//i dunno why i wrote this, help

//this is a handling class to make using ticks for velocity easy,
// currently set to Gobuilda Yellowjacket
// (it will work for whatever motor but max ticks and stuff are values defined for yellow jackets and would need to be changed)
//this goes up here to be top level (like static keyword in java)

class TicksHandler {
    //no constructor stuff need
     val maxTicks: Int

    constructor(){maxTicks = 2800}
    constructor(newMaxTicks:Int){
        maxTicks = newMaxTicks
    }
    //this is a handling class for ticks per second and stuff
      fun toticks(float: Double): Double {
        return if (float>= -1.00 && float <= 1.00){
            (float * maxTicks)
        } else if (float<-1){
            ((-maxTicks).toDouble())
        } else {
            (maxTicks.toDouble())
        }
    }
     fun tofloat(ticks: Int): Double {
         return if (ticks>=(0-maxTicks)&& ticks <= maxTicks) {
             (ticks.toDouble() / maxTicks)
         } else if (ticks<maxTicks){
             (-1.00)
         } else {
             (1.00)
         }
    }


}