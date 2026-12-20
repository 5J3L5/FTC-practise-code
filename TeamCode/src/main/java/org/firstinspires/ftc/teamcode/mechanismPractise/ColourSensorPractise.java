package org.firstinspires.ftc.teamcode.mechanismPractise;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchColourSensor;

@TeleOp
public class ColourSensorPractise extends OpMode {
    TestBenchColourSensor bench = new TestBenchColourSensor();
    TestBenchColourSensor.DetectedColour detectedColour;

    @Override
    public void init() {
        bench.init(hardwareMap);
    }

    @Override
    public void loop() {
        detectedColour = bench.getDetectedColour(telemetry);
        telemetry.addData("Colour detected: ", detectedColour);
    }
}
