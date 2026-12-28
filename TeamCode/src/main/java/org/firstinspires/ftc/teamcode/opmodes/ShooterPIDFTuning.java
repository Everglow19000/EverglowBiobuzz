package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;


@TeleOp(name="shooter PIDF")
@Config
public class ShooterPIDFTuning extends LinearOpMode {
    public static double p = 0;
    public static double i = 0;
    public static double d = 0;
    public static double wantedVelocity;
    public Shooter myShooter;




    @Override
    public void runOpMode() throws InterruptedException {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        MotorEx myMotor = new MotorEx(hardwareMap, "shooter", Motor.GoBILDA.BARE);
        myShooter= new Shooter(myMotor);

        waitForStart();
        while (opModeIsActive()) {

            myShooter.controller.setPID(p,i,d);
            myShooter.setSpeedTicksPerSecond(wantedVelocity);
            myShooter.update(0);
            telemetry.addData("target",wantedVelocity);
            telemetry.addData("curr", myShooter.getSpeedTicksPerSecond());
            telemetry.update();
            }
        }
    }

