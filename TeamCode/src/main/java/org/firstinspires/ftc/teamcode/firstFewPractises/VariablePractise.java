package org.firstinspires.ftc.teamcode.firstFewPractises;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class VariablePractise extends OpMode {

    @Override
    public void init() {
        int teamNumber = 32027;
        double motorSpeed =  0.75;
        boolean clawClosed = true;
        telemetry.addData("Team number: ", teamNumber);
        telemetry.addData("Motor Speed: ", motorSpeed);
        telemetry.addData("Claw closed: ", clawClosed);
    }

    @Override
    public void loop() {


    }
}
