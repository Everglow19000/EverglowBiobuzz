package org.firstinspires.ftc.teamcode.auto;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@Autonomous(name="Park Auto High")
public class JustParkAuto extends LinearOpMode {
    @Override

    public void runOpMode() throws InterruptedException {
        Pose2d pose = new Pose2d(62, 62, Math.toRadians(-90));
        MecanumDrive mecanumDrive = new MecanumDrive(hardwareMap, pose);


        waitForStart();

        Actions.runBlocking(
                mecanumDrive.actionBuilder(pose)
                .strafeTo(new Vector2d(48, 55))
                .build()
        );

        while (opModeIsActive()){

        }
    }
}
