```java
package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.Rev9AxisImuOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.ImuOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.JavaUtil;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.vision.VisionPortal;

@TeleOp(name = "CCTeleop (Blocks to Java)")
public class CCTeleop extends LinearOpMode {

private IMU imu;
private DcMotor spinner;
private DcMotor frontRight;
private DcMotor frontLeft;
private DcMotor backLeft;
private DcMotor backRight;

/**
* This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
* Comment Blocks show where to place Initialization code (runs once, after touching the
* DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
* touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
* Stopped).
  */
  @Override
  public void runOpMode() {
  VisionPortal.Builder myVisionPortalBuilder;
  ImuOrientationOnRobot orientationOnRobot;
  boolean USE_WEBCAM;
  YawPitchRollAngles orientation;
  float y;
  float x;
  double Degrees;
  double rotx;
  double roty;
  double rx;

    imu = hardwareMap.get(IMU.class, "imu");
    spinner = hardwareMap.get(DcMotor.class, "spinner");
    frontRight = hardwareMap.get(DcMotor.class, "frontRight");
    frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
    backLeft = hardwareMap.get(DcMotor.class, "backLeft");
    backRight = hardwareMap.get(DcMotor.class, "backRight");

    // Put initialization blocks here.
    // Create a Rev9AxisImuOrientationOnRobot object for use with a REV 9-Axis IMU,
    // specifying the IMU's orientation on the robot via the direction that the REV logo
    // on the IMU is facing and the direction that the I2C port on the IMU is facing.
    orientationOnRobot = new Rev9AxisImuOrientationOnRobot(Rev9AxisImuOrientationOnRobot.LogoFacingDirection.UP, Rev9AxisImuOrientationOnRobot.I2cPortFacingDirection.RIGHT);
    imu.initialize(new IMU.Parameters(orientationOnRobot));
    spinner.setDirection(DcMotor.Direction.REVERSE);
    spinner.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    ((DcMotorEx) frontRight).setVelocityPIDFCoefficients(100, 0, 0, 16.6);
    frontLeft.setDirection(DcMotor.Direction.REVERSE);
    backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    telemetry.addData("DS Preview on/off", "3 dots, Camera Stream");
    telemetry.addData(">", "Touch START to start OpMode");
    telemetry.update();
    waitForStart();
    if (opModeIsActive()) {
      // Put run blocks here.
      while (opModeIsActive()) {
        if (gamepad2.leftBumperWasPressed()) {
          ((DcMotorEx) spinner).setVelocity(7500);
        }
        if (gamepad2.rightBumperWasPressed()) {
          ((DcMotorEx) spinner).setVelocity(0);
        }
        if (gamepad1.y) {
          telemetry.addData("Yaw", "Resetting");
          imu.resetYaw();
        } else {
          telemetry.addData("Yaw", "Press Y on Gamepad to reset");
        }
        telemetry.addLine("");
        orientation = imu.getRobotYawPitchRollAngles();
        telemetry.addData("Velocity ", JavaUtil.formatNumber(((DcMotorEx) spinner).getVelocity(), 2) + "RPM");
        telemetry.addData("Yaw", JavaUtil.formatNumber(orientation.getYaw(AngleUnit.DEGREES), 2) + "Degrees (Heading)");
        telemetry.addLine("");
        telemetry.update();
        y = gamepad1.left_stick_y;
        x = -gamepad1.left_stick_x;
        Degrees = orientation.getYaw(AngleUnit.DEGREES);
        rotx = x * Math.cos(Degrees / 180 * Math.PI) + y * Math.sin(Degrees / 180 * Math.PI);
        roty = -x * Math.sin(Degrees / 180 * Math.PI) + y * Math.cos(Degrees / 180 * Math.PI);
        rx = -gamepad1.right_stick_x * 0.5;
        frontLeft.setPower(roty + rotx + rx);
        backLeft.setPower((roty - rotx) + rx);
        backRight.setPower((roty - rotx) - rx);
        backRight.setPower((roty + rotx) - rx);
        if (gamepad1.circleWasPressed() == true) {
          if (imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES) != -35) {
            if (imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES) < -35) {
              while (!(imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES) >= -35)) {
                telemetry.addData("Yaw", JavaUtil.formatNumber(imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES), 2) + "Shooting Degrees (Heading)");
                telemetry.update();
                backLeft.setPower(0.3);
                frontLeft.setPower(0.3);
                backRight.setPower(-0.3);
                frontRight.setPower(-0.3);
                telemetry.update();
              }
            } else {
              while (!(imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES) <= -35)) {
                telemetry.addData("Yaw", JavaUtil.formatNumber(imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES), 2) + "Shooting Degrees (Heading)");
                frontRight.setPower(0.3);
                backRight.setPower(0.3);
                backLeft.setPower(-0.3);
                frontLeft.setPower(-0.3);
                telemetry.update();
              }
              telemetry.update();
              backRight.setPower(0);
              frontRight.setPower(0);
              backLeft.setPower(0);
              frontLeft.setPower(0);
              telemetry.addData("Yaw", JavaUtil.formatNumber(imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES), 2) + "Shooting Degrees (Heading)");
              telemetry.update();
            }
            telemetry.update();
          } else {
            break;
          }
        }
      }
    }
}
}
```
