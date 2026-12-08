package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.configs.TalonFXSConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFXS;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorArrangementValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.Velocity;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Turret extends SubsystemBase {
    //We will be using FXS as this is a controller we are using for the Minion Motor
    TalonFXS turretMotor = new TalonFXS(21);
    //We want to use positioning for this motor, 
    //The positioning request is called "MotionMagicVoltage" and not "VelocityVoltage"
    MotionMagicVoltage PositionRequest = new MotionMagicVoltage(0);
    
    private double STEP_DEG = 20.0; //Amount of rotation to spin the motor by, set to degrees later in the code by gear ratio.
    private double MIN_DEG = -90.0; //Minimum degrees its allowed to rotate, soft limit.
    private double MAX_DEG =  90.0; //Maximum degrees its allowed to rotate, soft limit.
    private double targetDeg = 0.0; //Dynamic number, this will be changed later for a new target position.
    private double GEAR_RATIO = 200 / 50; //This is the gear ratio of the turrer over motor gears (Turret Teeth / Motor Teeth = Gear Ratio).

    //Setting up motor configs, this is standard for all TalonFX and TalonFXS motors.
    //Minions use the "FXS Controller" to control it, so we will use it for configs.
    TalonFXSConfiguration config = new TalonFXSConfiguration();

    public Turret(){
        //Because this is a FXS we need to tell it what motor we are using.
        //This cade its a Minion motor, this is a requirement for FXS!
        config.Commutation.MotorArrangement = MotorArrangementValue.Minion_JST;

        //Next is PID setup
        config.Slot0.kP = 10; //Set this to 0.1 to start and work your way up, in this case 10 is a number for this example.
        config.Slot0.kI = 0; //Dont Touch!!!
        config.Slot0.kD = 0; //If the turret overshoots then turn this value up by 0.1 at a time.
        
        //Cruise Velocity = Max speed it can hit per second.
        config.MotionMagic.MotionMagicCruiseVelocity = 4;
        //Acceleration = The speed it gets to the Cruise Velocity.
        config.MotionMagic.MotionMagicAcceleration = 2;
        //Jerk = Sudden jolt of Volts to help acceleration get to Cruise Velocity, not needed for this example so its 0.
        config.MotionMagic.MotionMagicJerk = 0;
        
        //Breakmode is set to break so when the value is 0, it will remain stopped.
        config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        //Motor rotation is COUNTER-Clockwise Forward
        config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        //We have a gear ratio and we can set that with the External Feedback build in function, 
        //otherwise we can do this by hand.
        config.ExternalFeedback.SensorToMechanismRatio = GEAR_RATIO;

        //Apply the configs to the motor.
        turretMotor.getConfigurator().apply(config);
        //Set the motors rotation to 0 on startup.
        turretMotor.setPosition(0); 
    }
    
    //This Function sets the min and max values the target rotation can be and sends the motor to that position.
    //Thats only when its called by the "Command" later in this code, which is also called by the RobotContainer.
    private void moveBy(double deltaDeg) {
        //Sets the target position to a new position, relative to where it currently is.
        //If its less than the Min_Deg then set it to Min_Deg, same with the Max_Deg.
        targetDeg = MathUtil.clamp(targetDeg + deltaDeg, MIN_DEG, MAX_DEG);
        //Move the motor to the new target position by rotations, called from "Units" function by WPILib.
        turretMotor.setControl(PositionRequest.withPosition(Units.degreesToRotations(targetDeg)));
    }

    //Commands are called from the RobotContainer, these then call the functions we made above.
    //This function gives a positive number that rotates it in a positive direction.
    public Command runRightTurn() {
        //Running this once to turn by 20 degrees.
        return runOnce(() -> moveBy(+STEP_DEG));
    }

    //Same as the runRightTurn() but negitive, turning it left.
    public Command runLeftTurn() {
        //Running this once to turn the motor -20 deg.
        return runOnce(() -> moveBy(-STEP_DEG));
    }

    //if this file is called in RobotContainer then this will run every loop cycle.
    //Robot Container "private final Turret turret = new Turret();" will make this file start and work.
    @Override
    public void periodic(){
        //This is to show the current turret position in Elstic_Dashboard. Very good for debugging specific things.
        SmartDashboard.putNumber("Turret Position", turretMotor.getPosition().getValueAsDouble());
    }
}
