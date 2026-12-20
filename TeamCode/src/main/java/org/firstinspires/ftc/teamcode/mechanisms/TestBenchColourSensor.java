package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class TestBenchColourSensor {
    private NormalizedColorSensor colourSensor;

    public enum DetectedColour {
        RED,
        BLUE,
        YELLOW,
        UNKNOWN
    }

    public void init(HardwareMap hwMap) {
        colourSensor = hwMap.get(NormalizedColorSensor.class, "sensor_colour_distance");
        colourSensor.setGain(8); // make the RGB value higher
    }

    public DetectedColour getDetectedColour(Telemetry telemetry) {
        NormalizedRGBA colour = colourSensor.getNormalizedColors(); // return 4 values, fraction of 1.0, RGB values. Last A is alpha, stands for brightness.

        float normRed, normGreen, normBlue;
        normRed = colour.red / colour.alpha;
        normGreen = colour.green / colour.alpha;
        normBlue = colour.blue / colour.alpha;

        telemetry.addData("red", normRed);
        telemetry.addData("Green", normGreen);
        telemetry.addData("blue", normBlue);

        // TODO add if statements for specific colour added
        /*
        RED = >0.35, <0.3, <0.3
        Yellow = >0.5, >0.9, <0.6
        BLUE = <0.2, <0.5, >0.5
        */

        if (normRed > 0.35 && normGreen < 0.3 && normBlue < 0.3) {
            return DetectedColour.RED;
        }
        else if (normRed > 0.5 && normGreen < 0.9 && normBlue < 0.6) {
            return DetectedColour.YELLOW;
        }
        else if (normRed < 0.2 && normGreen < 0.5 && normBlue > 0.5) {
            return DetectedColour.BLUE;
        }
        else {
            return DetectedColour.UNKNOWN;
        }
    }
}
