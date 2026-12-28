package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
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
//    public class WaitUntilShooterSpinupAction implements Action {
//        private
//        WaitUntilShooterSpinupAction() {
//        }
//
//        @Override
//        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
//            //CHANGE THIS TO HAVE NOTHING IN ISATSPEED WHEN YOU HAVE THE UPDATES FROM SHOOTER
//            return !isAtSpeed();
//        }
//
//    }



}