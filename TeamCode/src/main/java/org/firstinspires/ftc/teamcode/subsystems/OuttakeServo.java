package org.firstinspires.ftc.teamcode.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.hardware.AbsoluteAnalogEncoder;
import com.seattlesolvers.solverslib.hardware.motors.CRServoEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;

import org.firstinspires.ftc.teamcode.everglow_library.Subsystem;

@Config
public class OuttakeServo implements Subsystem {
    public final double p = 0.4;
    public final double i = 0.002;
    public final double d = 0.15;
    public final double f = 0;

    public static double startingPosition = 0;
    public static double deltaPosition = (2.9*Math.PI)/3;
    public double currentWantedPosition = startingPosition;

    CRServoEx servo;

    public OuttakeServo(CRServoEx servo) {
        this.servo = servo;
        servo.setInverted(true);
        servo.setPIDF(new PIDFCoefficients(p, i, d, f));
        currentWantedPosition = startingPosition;
    }

    public void setPosition(double pos) {
        currentWantedPosition = pos;
        currentWantedPosition = currentWantedPosition % (Math.PI*2);
        servo.set(currentWantedPosition);
    }

    public double cycleNextPosition() {
        setPosition(currentWantedPosition + deltaPosition);
        return currentWantedPosition;
    }

    public double getCurrentPosition() {
        return servo.getAbsoluteEncoder().getCurrentPosition();
    }

    @Override
    public void update(int iterationCount) {
        servo.set(currentWantedPosition);
    }

    @Override
    public String status() {
        return "";
    }
}
