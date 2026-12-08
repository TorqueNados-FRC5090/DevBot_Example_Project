package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class flywheel extends SubsystemBase {
    TalonFX Flywheel = new TalonFX(27);
  
    VelocityVoltage VoltRequest = new VelocityVoltage(0);
    TalonFXConfiguration config = new TalonFXConfiguration();

    public flywheel(){
        config.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        config.Slot0.kP = 1;
        Flywheel.getConfigurator().apply(config);
    }

    public void runSpinMotor(){
        Flywheel.setControl(VoltRequest.withVelocity(10));
    }
    public void runStopSpinMotor(){
        Flywheel.setControl(VoltRequest.withVelocity(0));
    }
}
