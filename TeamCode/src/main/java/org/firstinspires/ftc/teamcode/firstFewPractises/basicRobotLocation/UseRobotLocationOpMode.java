package org.firstinspires.ftc.teamcode.firstFewPractises.basicRobotLocation;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled 
@TeleOp
public class UseRobotLocationOpMode extends OpMode {
    RobotLocationPractise robotLocationPractise = new RobotLocationPractise(0);

    @Override
    public void init() {
        robotLocationPractise.setAngle(0);
        robotLocationPractise.setX(0);
    }

    @Override
    public void loop() {
        if (gamepad1.a) {
            robotLocationPractise.turnRobot(0.1);
        }
        else if (gamepad1.b) {
            robotLocationPractise.turnRobot(-0.1);
        }

        if (gamepad1.dpad_left) {
             robotLocationPractise.changX(0.1);
        }
        else if (gamepad1.dpad_right) {
            robotLocationPractise.changX(-0.1);
        }

        if (gamepad1.dpad_up) {
            robotLocationPractise.changY(-0.1);
        }
        else if (gamepad1.dpad_down) {
            robotLocationPractise.changY( 0.1);
        }

        telemetry.addData("Heading", robotLocationPractise.getHeading());
        telemetry.addData("Angle: ", robotLocationPractise.getAngle());
        telemetry.addData("X value: ", robotLocationPractise.getX());
    }
}
