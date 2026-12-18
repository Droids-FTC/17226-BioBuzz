package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "TeleOp with Power Curve")
public class PowerCurveOpMode extends OpMode {

    private Follower follower;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
    }

    @Override
    public void loop() {
        double drive = applyPowerCurve(-gamepad1.left_stick_y, 2.0, 0.05, 0.05);
        double strafe = applyPowerCurve(gamepad1.left_stick_x, 2.0, 0.05, 0.08);
        double turn = applyPowerCurve(gamepad1.right_stick_x, 2.0, 0.05, 0.15);

        ManualDrive.driveOrHold(
                follower,
                drive,
                strafe,
                turn
        );

        follower.update();
    }

    private double applyPowerCurve(double input, double exponent, double deadband, double minPower)
    {
        double abs = Math.abs(input);
        if (abs < deadband) return 0.0;

        // map to [0, 1] where "0" is deadband
        double norm = (abs - deadband) / (1.0 - deadband);
        double curved = Math.pow(norm, exponent);

        // map to [minPower, 1]
        return Math.signum(input) * (minPower + (1.0 - minPower) * curved);
    }
}