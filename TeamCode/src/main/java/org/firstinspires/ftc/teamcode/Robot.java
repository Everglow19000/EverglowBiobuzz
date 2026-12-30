package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.hardware.AbsoluteAnalogEncoder;
import com.seattlesolvers.solverslib.hardware.motors.CRServoEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.everglow_library.RobotBase;
import org.firstinspires.ftc.teamcode.everglow_library.Subsystem;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.OuttakeServo;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

@Config
public class Robot extends RobotBase {
    public static double shooterSpeed = -1150;
    boolean shooterWorking = false;
    //The motor that does the shoot shoot
    public Shooter shooter;
    //The motor that takes the in
    public Intake intake;
    OuttakeServo outtakeServo;

    public Robot(HardwareMap hardwareMap) {
        drive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, 0));
        shooter = new Shooter(new MotorEx(hardwareMap, "shooter", Motor.GoBILDA.BARE));
        intake = new Intake(hardwareMap.get(DcMotorSimple.class, "intake"));
        AbsoluteAnalogEncoder encoder = new AbsoluteAnalogEncoder(hardwareMap, "outtakeEncoder");

        outtakeServo = new OuttakeServo(new CRServoEx(hardwareMap, "outtakeServo", encoder, CRServoEx.RunMode.OptimizedPositionalControl));
        subsystems = new Subsystem[2];
        subsystems[0] = outtakeServo;
        subsystems[1] = shooter;
    }

    // toggles shooter, returns whether it is NOW running.
    public boolean toggleShooter() {
        if (shooterWorking) {
            stopShooter();
            return false;
        }
        else {
            startShooter();
            return true;
        }
    }
    public void startShooter() {
        shooter.setSpeedTicksPerSecond(shooterSpeed);
        shooterWorking = true;
    }
    public void stopShooter() {
        shooter.setSpeedTicksPerSecond(0);
        shooterWorking = false;
    }
    // toggles intake, returns whether it is NOW running.
    public boolean toggleIntake() {
        if (Math.abs(intake.motor.getPower()) < 0.001) {
            startIntake();
            return true;
        }
        else {
            stopIntake();
            return false;
        }
    }
    public void stopIntake() {
        intake.stop();
    }
    public void startIntake() {
        intake.start();
    }
    public void reverseIntake() {
        intake.reverse();
    }
    public void cycleNextShot() {
        outtakeServo.cycleNextPosition();
    }

    @Override
    public void update() {
        updateSubsystems();
    }

//    public Action shoot(){
//        return null;
//    }
}
