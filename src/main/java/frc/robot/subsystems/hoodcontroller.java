package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class hoodcontroller extends SubsystemBase {
    //Variable Setups =============================================================================
    private static final double STEP = 0.25; //How far to move the hood by rotations
    private static final double MIN_POSITION = 0; // lower limit of rotations
    private static final double MAX_POSITION = 4; // upper limit of rotations

    private final TalonFX motor = new TalonFX(37); //The kraken id number is 37 for this example
    
    //Create a request to move the motor to a position, we will use MotionMagicVoltage
    private final MotionMagicVoltage request = new MotionMagicVoltage(0);

    private double target = 0; // where we want the hood to be, this variable will change later!

    // Configs ======================================================================================
    public hoodcontroller() {
        TalonFXConfiguration config = new TalonFXConfiguration();

        config.Slot0.kP = 2; //kP = how strongly the motor pushes toward the target.
        config.Slot0.kD = 0; //kD = if the motor shakes then tuen this by 0.1

        //Which way is forward? This may need to change depending how the motor is setup!
        config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        //Apply the config changes we made to the motor
        motor.getConfigurator().apply(config);

        //Set the motor to its first position before starting, here we call that position 0 rotations on startup
        motor.setPosition(0);
    }

    // Functions ======================================================================================
    // This function moves the target by an 'amount' (clamped to the limits) and drive there.
    private void moveBy(double amount) {
        //Find its new position and add it to is current position.
        target = MathUtil.clamp(target + amount, MIN_POSITION, MAX_POSITION);
        //Move the motor to its new position
        motor.setControl(request.withPosition(target));
    }

    // Commands =======================================================================================
    // This applies a positive step/rotation to the "moveby" function
    public Command stepUp()   { 
        return runOnce(() -> moveBy(STEP)); 
    }
    //This applies a negetive step/rotation to the "moveby" function
    public Command stepDown() { 
        return runOnce(() -> moveBy(-STEP)); 
    }
}
