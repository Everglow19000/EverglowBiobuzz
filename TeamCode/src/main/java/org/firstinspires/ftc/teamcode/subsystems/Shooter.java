package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.everglow_library.Subsystem;

public class Shooter implements Subsystem {
    public MotorEx motor;
    public PIDController controller = new PIDController(0.03, 0.001, 0.015);
    public double wantedSpeedTicksPerSec = 0;
    public Shooter(MotorEx motor){
        this.motor = motor;
        motor.setRunMode(Motor.RunMode.RawPower);
    }

    public void setSpeedTicksPerSecond(double speed) {
        wantedSpeedTicksPerSec = speed;
    }

    public boolean isAtSpeed(){
        return wantedSpeedTicksPerSec == getSpeedTicksPerSecond();
    }

    public int getSpeedRPM(){
        return (int)(motor.getCorrectedVelocity() / motor.getCPR()) * 60;
    }
    public double getSpeedTicksPerSecond() {
        return motor.getCorrectedVelocity();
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

    @Override
    public void update(int iterationCount) {
        if (wantedSpeedTicksPerSec == 0) {
            motor.set(0);
        }
        else {
            motor.set(-controller.calculate(wantedSpeedTicksPerSec, getSpeedTicksPerSecond()));
        }
    }

    @Override
    public String status() {
        return "";
    }
}