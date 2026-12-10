package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class BlinkinLED extends SubsystemBase{
    //Variables =======================================
    //We tell the code we will use a Spark Device, device id from Phoenix
    public Spark sparky = new Spark(0);

    //Configs =========================================
    //Configs may be needed for other setups
    public BlinkinLED (){
    }

    //Colors are set by a value from -1 to 1

    //Functions =======================================
    public void blue(){
        sparky.set(-.01);
    }
    public void red(){
        sparky.set(0.61);
    }
    public void green(){
        sparky.set(0.77);
    }

    //Commands ========================================
    public Command runBlue(){
        return runOnce(() -> blue());
    }
    public Command runRed(){
        return runOnce(() -> red());
    }
    public Command runGreen(){
        return runOnce(() -> green());
    }
}
