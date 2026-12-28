package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.everglow_library.Subsystem;

public class Shooter implements Subsystem {
    public MotorEx motor;
    public PIDController controller = new PIDController(0.03, 0.001, 0.01);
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

    @Override
    public void update(int iterationCount) {
        motor.set(-controller.calculate(wantedSpeedTicksPerSec, getSpeedTicksPerSecond()));
    }

    @Override
    public String status() {
        return "";
    }
}