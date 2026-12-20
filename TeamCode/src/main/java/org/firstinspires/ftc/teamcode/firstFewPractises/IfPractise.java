package org.firstinspires.ftc.teamcode.firstFewPractises;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class IfPractise extends OpMode {
    @Override
    public void init() {

    }

    @Override
    public void loop() {
        boolean aButton = gamepad1.a; // press true, depress false

        if (aButton) {
            telemetry.addData("A button: ", "Pressed!");
        }
        else {
            telemetry.addData("A button: ", "Not pressed");
        }

        telemetry.addData("A button state: ", aButton);
    }
}
