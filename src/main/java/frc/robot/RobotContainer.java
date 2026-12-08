// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.ExampleCommand;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.flywheel;
import frc.robot.subsystems.hoodcontroller;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.Turret;



/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
    
  private final CommandXboxController driver = new CommandXboxController(0);
  private final flywheel Fly = new flywheel();
  private final hoodcontroller hood = new hoodcontroller();
  private final Turret turret = new Turret();
  public RobotContainer() {
      configureBindings();
  }

  private void configureBindings() {
      //Press a button on the controller to spin the motor
      driver.a().onTrue(Commands.run(() -> Fly.runSpinMotor(), Fly));
      driver.a().onFalse(Commands.run(() -> Fly.runStopSpinMotor(), Fly));

      driver.x().onTrue(hood.stepUp());
      driver.b().onTrue(hood.stepDown());

      driver.rightBumper().onTrue(turret.runRightTurn());
      driver.leftBumper().onTrue(turret.runLeftTurn());
  }

}
