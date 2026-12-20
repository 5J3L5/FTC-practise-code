package org.firstinspires.ftc.teamcode.mechanismPractise;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchTouchSensor;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchDcMotor;

@TeleOp
public class DcMotorPractise extends OpMode {
    TestBenchTouchSensor bench = new TestBenchTouchSensor();
    TestBenchDcMotor bench1 = new TestBenchDcMotor();

    @Override
    public void init() {
        bench.init(hardwareMap);
        bench1.init(hardwareMap);
    }

    @Override
    public void loop() {
        double motorSpeed = gamepad1.left_stick_y;
//        if (bench.isTouchSensorPressed()) {
//            bench1.setMotorSpeed(0.5);
//        }
//        else {
//            bench1.setMotorSpeed(0.0);
//        }
        bench1.setMotorSpeed(motorSpeed);

        if (gamepad1.a) {
            bench1.setMotorZeroBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
        else if (gamepad1.b) {
            bench1.setMotorZeroBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        }

        bench1.setMotorSpeed(0.5);
        telemetry.addData("Motor revs: ", bench1.getMotorRevs());
    }
}
