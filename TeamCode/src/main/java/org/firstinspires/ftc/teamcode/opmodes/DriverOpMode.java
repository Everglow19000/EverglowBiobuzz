package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot;

@TeleOp(name="Driver OpMode")
public class DriverOpMode extends LinearOpMode {
    Robot robot;
    @Override
    public void runOpMode() throws InterruptedException {
        robot = new Robot(hardwareMap);

        waitForStart();

        robot.cycleNextShot();

        while (opModeIsActive()) {
            robot.calculateDrivePowers(gamepad1);

            if (Math.abs(robot.shooter.wantedSpeedTicksPerSec - robot.shooter.getSpeedTicksPerSecond()) < 100 && robot.shooter.getSpeedTicksPerSecond() > 100) {
                gamepad1.rumble(1, 1, 50);
            }

            if (gamepad1.rightBumperWasPressed()) {
                robot.toggleIntake();
            }
            if (gamepad1.leftBumperWasPressed()) {
                robot.toggleShooter();
            }
            if (gamepad1.squareWasPressed()) {
                robot.cycleNextShot();
            }

            robot.update();
        }
    }
}
