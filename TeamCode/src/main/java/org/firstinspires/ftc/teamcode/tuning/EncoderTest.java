package org.firstinspires.ftc.teamcode.tuning;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.hardware.AbsoluteAnalogEncoder;
import com.seattlesolvers.solverslib.hardware.motors.CRServoEx;

import org.firstinspires.ftc.teamcode.subsystems.OuttakeServo;

@TeleOp(name="encoder test")
@Config
public class EncoderTest extends LinearOpMode {
    double lastValue = 0;
    @Override
    public void runOpMode() throws InterruptedException {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        AbsoluteAnalogEncoder encoder = new AbsoluteAnalogEncoder(hardwareMap, "outtakeEncoder");

        OuttakeServo servoEx = new OuttakeServo(new CRServoEx(hardwareMap, "outtakeServo", encoder, CRServoEx.RunMode.OptimizedPositionalControl));

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.rightBumperWasPressed()) {
                servoEx.cycleNextPosition();
            }
            servoEx.update(0);
            telemetry.addData("curr pos", servoEx.getCurrentPosition());
            telemetry.addData("target pos", servoEx.currentWantedPosition);
            telemetry.update();
        }
    }
}
