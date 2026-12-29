package org.firstinspires.ftc.teamcode.auto;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.RaceAction;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.Robot;

@Autonomous(name="Park Auto High")
public class ShootAndParkAuto extends LinearOpMode {
    @Override

    public void runOpMode() throws InterruptedException {
        Pose2d pose = new Pose2d(-60, 15, 0);
        MecanumDrive mecanumDrive = new MecanumDrive(hardwareMap, pose);
       //THE ROBOT CLASS IS INCOMPLETE HERE. GET IT FROM THE SHOOT BRANCH AND PUT hardwaremap IN THE ROBOT PARAMETERS
        Robot robot = new Robot();


        waitForStart();

        Actions.runBlocking(
                mecanumDrive.actionBuilder(pose)
                        .splineTo(new Vector2d(-15, 46), Math.toRadians(35))
                        .splineTo(new Vector2d(22, 56), 0)
                        .build()
        );

        while (opModeIsActive()){

        }
    }
}
