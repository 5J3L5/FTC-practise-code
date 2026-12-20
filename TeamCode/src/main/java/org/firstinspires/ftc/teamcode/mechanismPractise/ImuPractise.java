package org.firstinspires.ftc.teamcode.mechanismPractise;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchDcMotor;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchImu;

@TeleOp
public class ImuPractise extends OpMode {
    TestBenchImu bench = new TestBenchImu();
    TestBenchDcMotor benchDcMotor = new TestBenchDcMotor();
    double motorSpeed;

    @Override
    public void init() {
        bench.init(hardwareMap);
        benchDcMotor.init(hardwareMap);
        motorSpeed = 1;
    }

    @Override
    public void loop() {
        if (bench.getHeading(AngleUnit.DEGREES) > -0.5 && bench.getHeading(AngleUnit.DEGREES) < 0.5) {
            benchDcMotor.setMotorSpeed(0);
        }
        else if (bench.getHeading(AngleUnit.DEGREES) < -0.5) {
            benchDcMotor.setMotorSpeed(motorSpeed);
        }
        else if (bench.getHeading(AngleUnit.DEGREES) > 0.5) {
            benchDcMotor.setMotorSpeed(-motorSpeed);
        }

        telemetry.addData("Heading", bench.getHeading(AngleUnit.DEGREES));
        telemetry.addData("Heading", bench.getHeading(AngleUnit.RADIANS));
    }
}
