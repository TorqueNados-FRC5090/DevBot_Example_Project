package frc.robot.subsystems;

import java.time.Period;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorArrangementValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.Velocity;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class hoodcontroller extends SubsystemBase {
    private static final int CAN_ID = 37;

    // Positions are in motor ROTATIONS. Step = how far one press moves.
    private static final double STEP = 0.25;
    private static final double MIN_POSITION = 0; // lower limit
    private static final double MAX_POSITION = -4; // upper limit

    private final TalonFX motor = new TalonFX(CAN_ID);

    //Degubbing Var
    public boolean HitThisPoint = false;

    // "Go to this position" request.
    private final PositionVoltage request = new PositionVoltage(0);

    private double target = 0; // where we want the hood to be

    public hoodcontroller() {
        TalonFXConfiguration config = new TalonFXConfiguration();

        // kP = how strongly the motor pushes toward the target.
        // Too low = slow/weak. Too high = shaky. Tune in small steps.
        config.Slot0.kP = 2;

        motor.getConfigurator().apply(config);

        // Treat wherever the hood is at boot as position 0.
        // (Start the robot with the hood at its lowest position!)
        motor.setPosition(0);
    }

    /** Move the target by 'amount' (clamped to the limits) and drive there. */
    private void moveBy(double amount) {
        HitThisPoint = true;
        target = MathUtil.clamp(target + amount, MAX_POSITION, MIN_POSITION);
        motor.setControl(request.withPosition(target));
        if (motor.getPosition().isNear(target, 0.2)){
            HitThisPoint = false;
        }
    }

    public Command stepUp()   { return runOnce(() -> moveBy(STEP)); }
    public Command stepDown() { return runOnce(() -> moveBy(-STEP)); }
    
    /*
    //What kind of motor are we using? This case its a Talon motor (Kraken x44 or x60)
    TalonFX hoodMotor = new TalonFX(37);
    //We want to use positioning for this motor, 
    //The positioning request is called "MotionMagicVoltage" and not "VelocityVoltage"
    MotionMagicVoltage PositionRequest = new MotionMagicVoltage(0);

    //How far should the motor move in rotations
    private double StepAmount = 0.25;
    //Minimum rotation amount
    private double MinRot = 0;
    //Maximum roation amount
    private double MaxRot = 4;
    //Temp number that will be changed later, we will use this dynamicly to set the target rotation position
    private double TargetPos = 0;
    //Here we will set up a variable to start the config process for the motor.
    TalonFXConfiguration config = new TalonFXConfiguration();
    
    public hoodcontroller (){
        //setting up the mandatory configs for this motor
        config.MotionMagic.MotionMagicCruiseVelocity = 1;
        config.MotionMagic.MotionMagicAcceleration = 1;
        config.MotionMagic.MotionMagicJerk = 0;

        //Motor direction, clockwise is set to forward
        config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        
        //PID setup, setarting low, go by 0.1 to start until 1, then go from whole intagers
        config.Slot0.kP = 0.2; // Proportional
        config.Slot0.kI = 0.0; // Integral
        config.Slot0.kD = 0.0; // Derivative

        //Apply the configs to the motor
        hoodMotor.getConfigurator().apply(config);

        //Set the motors position to 0
        hoodMotor.setPosition(0);
    }

    public void MoveHoodePosition(double DegreeAmount){
        TargetPos = MathUtil.clamp(DegreeAmount + TargetPos, MinRot, MaxRot);
        hoodMotor.setControl(PositionRequest.withPosition(TargetPos).withSlot(0));
    }

    public Command RightTurn(){
        return runOnce(() -> MoveHoodePosition(StepAmount));
    }
    public Command LeftTurn(){
        return runOnce(() -> MoveHoodePosition(-StepAmount));
    }
    */
    @Override
    public void periodic(){
        SmartDashboard.putNumber("Hood Position", motor.getPosition().getValueAsDouble());
        SmartDashboard.putBoolean("HitPoint", HitThisPoint);
    }
       
}
