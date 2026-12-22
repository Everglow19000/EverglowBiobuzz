package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class Intake {
    public DcMotorSimple motor;

    public Intake(DcMotorSimple motor){
        this.motor = motor;
    }

    public void start(){
        motor.setPower(0.9);
    }

    public void stop(){
        motor.setPower(0);
    }

    public void reverse(){
        motor.setPower(-0.9);
    }
}
