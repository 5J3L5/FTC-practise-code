package org.firstinspires.ftc.teamcode.firstFewPractises;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class GamePadPractise extends OpMode {

    @Override
    public void init() {

    }

    @Override
    public void loop() {
        double speedForward = -gamepad1.left_stick_y / 2.0;
        double diffJoysticks = gamepad1.left_stick_x - gamepad1.right_stick_x;

        telemetry.addData("left x: ", gamepad1.left_stick_x);
        telemetry.addData("left y: ", gamepad1.left_stick_y);
        telemetry.addData("right x", gamepad1.right_stick_x);
        telemetry.addData("right y: ", gamepad1.right_stick_y);

        telemetry.addData("y2: ", speedForward);

        telemetry.addData("a button: ", gamepad1.a);
        telemetry.addData("b button: ", gamepad1.b);

        telemetry.addData("Joystick difference: ", diffJoysticks);
    }
}
