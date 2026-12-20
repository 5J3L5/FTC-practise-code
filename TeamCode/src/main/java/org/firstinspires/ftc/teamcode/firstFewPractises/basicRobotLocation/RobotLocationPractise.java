package org.firstinspires.ftc.teamcode.firstFewPractises.basicRobotLocation;

public class RobotLocationPractise {
    double angle;
    double x;
    double y;

    // constructor method
    public RobotLocationPractise(double angle) {
        this.angle = angle;
    }

    public double getHeading() {
        // this angle normalizes robots heading between -180 and 180
        // this is useful for calculating turn angles, especially when crossing the 0, 360 boundary

        double angle = this.angle; // copy the raw angle
        while (angle > 180) { // subtract until in target range
            angle -= 360;
        }
        while (angle <= -180) {// add until in target range
            angle += 360;
        }
        return angle;
    }

    public void turnRobot(double angleChange) {
        angle += angleChange;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public double getAngle() {
        return this.angle;
    }

    public void changX(double xChange) {
        x += xChange;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return this.x;
    }

    public void changY(double yChange) {
        y += yChange;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getY() {
        return this.y;
    }
}
