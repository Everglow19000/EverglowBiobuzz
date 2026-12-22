package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;


public class ShooterPIDFTuning extends LinearOpMode {
    public static double p;
    public static double i;
    public static double d;
    public static double wantedVelocity;
    public Shooter myShooter;




    @Override
    public void runOpMode() throws InterruptedException {
        MotorEx myMotor = new MotorEx(hardwareMap, "shooter", Motor.GoBILDA.BARE);
        myShooter= new Shooter(myMotor);

        waitForStart();
        while (opModeIsActive() ){

            myShooter.motor.setVeloCoefficients(p,i,d);
            telemetry.addData("So the velocity I want is like",wantedVelocity);
            telemetry.addData("And like the velocity rn is like", myMotor.getVelocity());

        }
        }
    }

