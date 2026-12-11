package frc.robot.subsystems;

import com.ctre.phoenix6.configs.CANdiConfiguration;
import com.ctre.phoenix6.hardware.CANdi;
import com.ctre.phoenix6.signals.S1CloseStateValue;
import com.ctre.phoenix6.signals.S1FloatStateValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class CANdiSensor extends SubsystemBase {
    //Variables =======================================
    //We will call the Sensor here, "CANdi" is the name of the hardware
    private final CANdi candi = new CANdi(6); //Add a CANBus argument here if the CANdi is on a CANivore

    //We will make configs for the CANdi Device
    CANdiConfiguration config = new CANdiConfiguration();

    //Configs =========================================
    public CANdiSensor() {
        //The E18-D80NK is an NPN sensor: its output is pulled LOW when it sees something and is
        //left floating when it sees nothing. So we pull S1 high, and count "low" as detected
        config.DigitalInputs.withS1FloatState(S1FloatStateValue.PullHigh)
                            .withS1CloseState(S1CloseStateValue.CloseWhenNotHigh);
        //Apply the configs
        candi.getConfigurator().apply(config);
    }

    //Functions =======================================
    //IMPORTANT: this sensor can NOT measure distance, it only says "object inside the set range" or "no object".
    //The range (about 3cm to 80cm) is set by the small screw on the back of the sensor, not in code.
    public boolean objectDetected() {
        return candi.getS1Closed().getValue();
    }

    //Periodic runs every 20 milliseconds, this keeps SmartDashboard updated
    @Override
    public void periodic() {
        //Shows if an object is detected within range
        SmartDashboard.putBoolean("Sensor/Object Detected", objectDetected());
        //Shows what the sensor is doing in a distance-like way: detected means closer than the set range
        SmartDashboard.putString("Sensor/Range", objectDetected() ? "Inside set range (<= ~80cm)" : "Nothing in range");
    }
}