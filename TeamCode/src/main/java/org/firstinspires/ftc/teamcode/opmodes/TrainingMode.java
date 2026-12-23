package org.firstinspires.ftc.teamcode.opmodes;


import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@TeleOp(name="Testing")
public class TrainingMode extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        MecanumDrive mecanumDrive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, 0));

        waitForStart();
        while (opModeIsActive()) {

            boolean right = gamepad1.right_trigger_pressed;
            boolean left = gamepad1.left_trigger_pressed;

            if (right) {
                // Slow mode
                mecanumDrive.setDrivePowers(new
                        PoseVelocity2d(
                        new Vector2d(-gamepad1.left_stick_y * 0.4, -gamepad1.left_stick_x * 0.4),
                        -gamepad1.right_stick_x * 0.4));
            } else if (left) {
                // Slower turning
                mecanumDrive.setDrivePowers(new PoseVelocity2d(
                        new Vector2d(-gamepad1.left_stick_y, -gamepad1.left_stick_x),
                        -gamepad1.right_stick_x * 0.6));
            } else {
                // Normal driving
                mecanumDrive.setDrivePowers(new PoseVelocity2d(
                        new Vector2d(-gamepad1.left_stick_y, -gamepad1.left_stick_x),
                        -gamepad1.right_stick_x));
            }
        }
    }
}
