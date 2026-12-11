package frc.robot.subsystems;

import com.ctre.phoenix6.configs.CANdleConfiguration;
import com.ctre.phoenix6.controls.SolidColor;
import com.ctre.phoenix6.hardware.CANdle;
import com.ctre.phoenix6.signals.RGBWColor;
import com.ctre.phoenix6.signals.StripTypeValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

/** LED subsystem for a CTR Electronics CANdle (CAN bus, Phoenix 6). Replaces the PWM BlinkinLED. */
public class CANdleLED extends SubsystemBase {
    //Variables =======================================
    private static final int CANDLE_ID = 5;       //Set this to the CAN ID of your CANdle (check in Phoenix Tuner X)
    private static final int ONBOARD_LEDS = 8;    //The CANdle itself has 8 LEDs (indexes 0-7)
    private static final int STRIP_LEDS = 0;      //Number of LEDs in an external strip (indexes start at 8). 0 if none.
    private static final int LAST_LED = ONBOARD_LEDS + STRIP_LEDS - 1; //Last index, inclusive

    private final CANdle candle = new CANdle(CANDLE_ID); //Add a CANBus argument here if the CANdle is on a CANivore

    //Control requests are reused instead of creating new ones every time
    private final SolidColor solid = new SolidColor(0, LAST_LED);

    //Create a config request
    CANdleConfiguration config = new CANdleConfiguration();

    //Configs =========================================
    public CANdleLED() {
        config.LED.withStripType(StripTypeValue.GRB) //Most WS2812B strips are GRB
                  .withBrightnessScalar(0.5); //0.0 - 1.0, keep this low to save battery and current
        candle.getConfigurator().apply(config);
    }

    //Functions =======================================
    private void setColor(int r, int g, int b) {
        candle.setControl(solid.withColor(new RGBWColor(r, g, b)));
    }

    public void blue()  { 
        setColor(0, 0, 255); 
    }
    public void red()   { 
        setColor(255, 0, 0); 
    }
    public void green() { 
        setColor(0, 255, 0); 
    }
    public void off()   { 
        setColor(0, 0, 0); 
    }

    //Commands ========================================
    public Command runBlue()    { 
        return runOnce(() -> blue()); 
    }
    public Command runRed()     { 
        return runOnce(() -> red()); 
    }
    public Command runGreen()   { 
        return runOnce(() -> green()); 
    }
    public Command runOff()     { 
        return runOnce(() -> off()); 
    }
}