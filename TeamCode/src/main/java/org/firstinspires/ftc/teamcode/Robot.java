package org.firstinspires.ftc.teamcode;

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

public class Robot extends RobotBase
{
    //The motor that does the shoot shoot
    public Shooter shooter;
    //The motor that takes the in
    public Intake intake;
    OuttakeServo outtakeServo;

    public Robot(HardwareMap hardwareMap) {
        shooter = new Shooter(new MotorEx(hardwareMap, "shooter", Motor.GoBILDA.BARE));
        intake = new Intake(hardwareMap.get(DcMotorSimple.class, "intake"));
        AbsoluteAnalogEncoder encoder = new AbsoluteAnalogEncoder(hardwareMap, "outtakeEncoder");

        outtakeServo = new OuttakeServo(new CRServoEx(hardwareMap, "outtakeServo", encoder, CRServoEx.RunMode.OptimizedPositionalControl));
        subsystems = new Subsystem[1];
        subsystems[0] = outtakeServo;
    }
    public void startIntake() {

    }
    public void cycleNextShot() {
        outtakeServo.cycleNextPosition();
    }

    @Override
    public void update() {
        updateSubsystems();
    }
}
