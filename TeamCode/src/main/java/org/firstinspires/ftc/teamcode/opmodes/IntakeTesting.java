package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@TeleOp(name="Intake Test")
@Config
public class IntakeTesting extends LinearOpMode {
    MecanumDrive drive;
    public double squareKeepingSymbol(double num) {
        if (num > 0) {
            return num*num;
        }
        return -num*num;
    }

    // moves the robot according to the gamepad input
    public void calculateDrivePowers(Gamepad gamepad) {
        drive.setDrivePowers(new PoseVelocity2d(
                new Vector2d(
                        squareKeepingSymbol(-gamepad.left_stick_y)*(1.0/Math.pow(4.5, gamepad.right_trigger)),
                        squareKeepingSymbol(-gamepad.left_stick_x)*(1.0/Math.pow(4, gamepad.right_trigger))
                ),
                squareKeepingSymbol(-gamepad.right_stick_x)*(1.0/Math.pow(5, gamepad.right_trigger))
        ));
        drive.updatePoseEstimate();
    }

    public double INTAKE_POWER = 1.0;
    public double SHOOTER_POWER = 0.6;
    public static double allowServoPosition = 0.7;

    public static double blockServoPosition = 0.5;

    @Override
    public void runOpMode() throws InterruptedException {
        drive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, 0));
        DcMotorSimple intake = hardwareMap.get(DcMotorSimple.class, "intake");
        boolean intakeFlag = false;
        DcMotorSimple shooter = hardwareMap.get(DcMotorSimple.class, "shooter");
        boolean shooterFlag = false;
        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        Servo outtakeControlServo = hardwareMap.get(Servo.class, "outtakeControlServo");
        outtakeControlServo.setDirection(Servo.Direction.REVERSE);
        boolean outtakeFlag = false;
        outtakeControlServo.setPosition(blockServoPosition);

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        waitForStart();

        while (opModeIsActive()) {
            calculateDrivePowers(gamepad1);
            if (gamepad1.rightBumperWasPressed()) {
                if (intakeFlag) {
                    intake.setPower(0);
                }
                else {
                    intake.setPower(INTAKE_POWER);
                }
                intakeFlag = !intakeFlag;
            }

            if (gamepad1.leftBumperWasPressed()) {
                if (shooterFlag) {
                    shooter.setPower(0);
                }
                else {
                    shooter.setPower(SHOOTER_POWER);
                }
                shooterFlag = !shooterFlag;
            }

            if (gamepad1.crossWasPressed()) {
                if (outtakeFlag) {
                    outtakeControlServo.setPosition(allowServoPosition);
                }
                else {
                    outtakeControlServo.setPosition(blockServoPosition);
                }
                outtakeFlag = !outtakeFlag;
            }
        }
    }
}
