package org.firstinspires.ftc.teamcode.firstFewPractises;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class TeamMemberPractise extends OpMode {

    boolean initDone;

    @Override
    public void init() {
        telemetry.addData("Init: ", initDone);
        initDone = true;
    }

    double squareInputWIthSign(double input) {
        double output = input * input;

        if (input < 0) {
            output *= -1;
        }
        return output;
    }

    @Override
    public void loop() {
        telemetry.addData("init: ", initDone);

        double yAxis = gamepad1.left_stick_y;
        telemetry.addData("Left Stick Normal: ", yAxis);
        yAxis = squareInputWIthSign(yAxis);
        telemetry.addData("Left Stick Modified: ", yAxis);

    }
}
