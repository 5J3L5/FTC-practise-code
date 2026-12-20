package org.firstinspires.ftc.teamcode.mechanismPractise;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchDistance;

@TeleOp
public class DistanceSensorPractise extends OpMode {

    TestBenchDistance bench = new TestBenchDistance();

    @Override
    public void init() {
        bench.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (bench.getDistance() < 10) {
            telemetry.addLine("Too closed!");
        }
        telemetry.addData("Distance: ", bench.getDistance());
    }
}
