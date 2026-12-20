package org.firstinspires.ftc.teamcode.firstFewPractises;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@TeleOp
public class HelloWorld extends OpMode {

    @Override
    public void init() {
        telemetry.addData("Hello", "Jerry");
        telemetry.addData("Hello", "Jerry");
    }

    @Override
    public void loop() {

    }
}
