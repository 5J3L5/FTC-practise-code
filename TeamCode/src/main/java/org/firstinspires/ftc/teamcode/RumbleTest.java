package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class RumbleTest extends OpMode {
    boolean wasA, isA; //these variables can make the rumbleBlips rumble only the assigned value of counts
    double endGameStart;
    boolean isEndGame;

    @Override
    public void init() {

    }

    @Override
    public void start() {
        endGameStart = getRuntime() + 90;
    }

    @Override
    public void loop() {
        isA = gamepad1.a;
        if (isA && !wasA) {
            gamepad1.rumble(100); // this variable's unit is millisecond
            gamepad1.rumbleBlips(3); //rumble 3 times
        }
        wasA = isA;
        // end game check
        if (endGameStart >= getRuntime() && !isEndGame) {
            gamepad1.rumbleBlips(3);
            isEndGame = true;
        }
    }
}
