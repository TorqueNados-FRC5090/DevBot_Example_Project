// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.flywheel;
import frc.robot.subsystems.hoodcontroller;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.BlinkinLED;
import frc.robot.subsystems.Turret;

public class RobotContainer {
  
  //The driver will always be in port 0, this also needs to be true in DriverStation! Operator will be Port 1!
  private final CommandXboxController driver = new CommandXboxController(0);

  //Subsystem Setup References: This calls and sets up all the subsystem configs for the motors, along with beginning periodic functions
  private final flywheel Fly = new flywheel();  //Flywheel Subsystem File
  private final hoodcontroller hood = new hoodcontroller(); //HoodController Subsystem File
  private final Turret turret = new Turret(); //Turret Subsystem FIle
  private final BlinkinLED blinken = new BlinkinLED(); //LED Subsystem File

  //This function is the core of the robot, this is called every 20 milliseconds
  public RobotContainer() {
    //We will make a function to store out button inputs, this is done for cleaner code only.
    configureBindings();
  }

  //All button inputs are kept here!
  private void configureBindings() {
      //A button calls the Flywheel subsystem Command we made before, the sequence will continue until the "whileTrue" turns false
      driver.a().whileTrue(Fly.SpinFlyMotor());

      //X Button calls the Hood sybsystem Command, it will change by the step ammount in a pos direction
      driver.x().onTrue(hood.stepUp());
      //B Button calls the Hood sybsystem Command, it will change by the step ammount in a neg direction
      driver.b().onTrue(hood.stepDown());

      //When Right Bumper is Pressed (not held), turn the robot to the right
      driver.rightBumper().onTrue(turret.runRightTurn());
      //When Left Bumper is Pressed (not held), turn the robot to the left
      driver.leftBumper().onTrue(turret.runLeftTurn());
    
      //LED Lights Up by the Up Dpad
      driver.povUp().onTrue(blinken.runRed());
      //LED Lights Left by the Up Dpad
      driver.povLeft().onTrue(blinken.runGreen());
      //LED Lights Right by the Up Dpad
      driver.povRight().onTrue(blinken.runBlue());
  }

}
