package org.firstinspires.ftc.teamcode.mechanismPractise;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchTouchSensor;

@TeleOp
public class TouchSensorPractise extends OpMode {
    TestBenchTouchSensor bench = new TestBenchTouchSensor();

    @Override
    public void init() {
        bench.init(hardwareMap);
    }

    @Override
    public void loop() {
        telemetry.addData("Touch sensor state: ", bench.isTouchSensorPressed());

        if (bench.isTouchSensorReleased()) {
            telemetry.addData("Touch sensor: ", "Pressed");
        }
        else {
            telemetry.addData("Touch sensor: ", "Not pressed");
        }
    }
}
