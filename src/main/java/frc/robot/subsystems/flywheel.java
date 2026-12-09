package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class flywheel extends SubsystemBase {
    // Variables ==================================================================================
    //We are using a talonFX/Kraken motor with an id of 27 for this example
    TalonFX Flywheel = new TalonFX(27);
  
    //We will need a continous rotation request to a set speed, we will use VelocityVoltage
    VelocityVoltage VoltRequest = new VelocityVoltage(0);
    //We will need to change a few config options so we will make a reference to it
    TalonFXConfiguration config = new TalonFXConfiguration();

    //Configs =====================================================================================
    public flywheel(){
        //This motor does not need to stop/slow when given 0 velocity, so we will make it coast out
        config.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        //This is best described as the amount of push/power to get to the velocity
        config.Slot0.kP = 1;
        //Apply the configs changes to the motor
        Flywheel.getConfigurator().apply(config);
    }

    //Functions ===================================================================================
    //Here we will set the speed to 10 rotations per second when called upon
    public void runSpinMotor(){
        Flywheel.setControl(VoltRequest.withVelocity(10));
    }
    //Here we will set the speed to 0 so it can coast out when called upon
    public void runStopSpinMotor(){
        Flywheel.setControl(VoltRequest.withVelocity(0));
    }

    //Commands ====================================================================================
    //This command is called from the RobotContainer, we set a sqeuence that we want the functions to run in order.
    public Command SpinFlyMotor (){
        //return: Returns a set of functions in this case, could be values as well!
        //run: Keeps running the first item in the sequence until another thing acts upon it, which will be the "onTrue"/"whileTrue" in RobotContainer
        //finallyDo: After the the rest of sequence is completed, run the final function of the sequence
        //Notes: The "() -> Function()" is required, it make an empty function, we then give it the function we want to run.
        return run(() -> runSpinMotor()).finallyDo(() -> runStopSpinMotor());
    }
}
