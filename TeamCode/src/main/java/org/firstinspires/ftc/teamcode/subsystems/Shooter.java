package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Shooter {
    public MotorEx motor;
    public Shooter(MotorEx motor){
        this.motor = motor;
        motor.setRunMode(Motor.RunMode.VelocityControl);
    }

    public void setSpeed(double speed){
        double fracSpeed = speed / motor.getMaxRPM();
     motor.set(fracSpeed);
    }

    public boolean isAtSpeed(double wantSpeed){
        double fracWantSpeed = wantSpeed / motor.getMaxRPM();
        return(fracWantSpeed == motor.getVelocity());
    }

    public double getSpeed(){
        double rpmSpeed = motor.getVelocity() * motor.getMaxRPM();
        return rpmSpeed;
    }



}