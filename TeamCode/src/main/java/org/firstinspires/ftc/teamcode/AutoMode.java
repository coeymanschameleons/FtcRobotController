package org.firstinspires.ftc.teamcode;
import static java.lang.String.format;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

/**
 * Autonomous mode code goes here
 */
@Autonomous(name="Autonomous Mode", group="Robot")
public class AutoMode extends RobotOpMode {
    double drive = 0;
    double drive2 = 0;
    double turn = 0;
    double heading = 0;
    double side=0;

    @Override
    public void init() {
        try {
            robot.init();
        } catch (RobotHardwareInitializationFailed e) {
            telemetryPrinter.error(e, true);
        }
        super.init();
        telemetryPrinter.helloWorld(hardwareMap.appContext.getString(R.string.teamname_short));
    }

    @Override
    public void init_loop() {
        super.init_loop();
        if (gamepad1.left_stick_x > 0) {
            side = 1;
        } else {
            side = -1;
        }
    }

    @Override
    public void start() {
        super.start();
        telemetryPrinter.print(hardwareMap.appContext.getString(R.string.starting_automode));
    }

    @Override
    public void loop() {
        super.loop();
        boolean resetYaw = false;
        if (resetYaw) {
            telemetryPrinter.log(hardwareMap.appContext.getString(R.string.resetting_imu));
            robot.imu.resetYaw();
        }
        teleopEmu(0, 0, 0, false, false);
        telemetryPrinter.helloWorld(hardwareMap.appContext.getString(R.string.chameleons_on_the_bot));
    }


    public void teleopEmu(double lx, double ly, double rx, boolean shouldIndex, boolean circle) {
        heading = robot.getHeading();

        if (shouldIndex && !robot.isSpendexerIndexing) {
            robot.isSpendexerIndexing = true;
            robot.timer.reset();
            robot.setPollenWheelPosition(90);
            telemetryPrinter.log(hardwareMap.appContext.getString(R.string.pollen_intake_msg));
        }

        if (circle) {
            if (robot.getImuYaw() != -35) {
                if (robot.getImuYaw() < -35) {
                    while (!(robot.getImuYaw() >= -35)) {
                        telemetryPrinter.debug(String.format(hardwareMap.appContext.getString(R.string.yaw_s), String.valueOf(robot.getImuYaw())));
                        robot.circle(RobotHardware.CIRCLE_DIRECTIONS.LEFT);
                    }
                } else {
                    while (!(robot.getImuYaw() <= -35)) {
                        telemetryPrinter.debug(String.format(hardwareMap.appContext.getString(R.string.yaw_s), String.valueOf(robot.getImuYaw())));
                        robot.circle(RobotHardware.CIRCLE_DIRECTIONS.RIGHT);
                    }
                    robot.circle(RobotHardware.CIRCLE_DIRECTIONS.NONE);
                }
            }
        }

        if (Math.abs(ly) > 0.1) {
            this.drive = ly;
            telemetryPrinter.debug(String.format(hardwareMap.appContext.getString(R.string.drive_equals_s), String.valueOf(this.drive)));
        } else {
            telemetryPrinter.debug(hardwareMap.appContext.getString(R.string.not_enough_push_to_move_fwd_back));
            this.drive = 0;
        }
        if (Math.abs(lx) > 0.5) {
            this.drive2 = lx;
            telemetryPrinter.debug(format(hardwareMap.appContext.getString(R.string.drive2_equals_s), String.valueOf(this.turn)));
        } else {
            telemetryPrinter.debug(hardwareMap.appContext.getString(R.string.not_enough_push_to_move_left_to_right));
            this.drive2 = 0;
        }
        if (Math.abs(rx) > 0.5) {
            this.turn = rx;
            telemetryPrinter.debug(format(hardwareMap.appContext.getString(R.string.turn_equals_s), String.valueOf(this.turn)));
        } else {
            telemetryPrinter.debug(hardwareMap.appContext.getString(R.string.not_enough_push_to_turn));
            this.turn = 0;
        }

        if (robot.isSpendexerIndexing) {
            if (robot.timer.seconds() >= SharedConstants.ROTATION_DURATION_SEC) {
                // Stop spinning exactly at 90 degrees
                robot.isSpendexerIndexing = false;
            }
        }

        telemetryPrinter.print(String.format(hardwareMap.appContext.getString(R.string.indexing_status_s), robot.isSpendexerIndexing ? hardwareMap.appContext.getString(R.string.moving): hardwareMap.appContext.getString(R.string.ready)));

        robot.driveField(this.drive, this.drive2, this.turn, heading);
    }

    @Override
    public void stop() {
        super.stop();
        telemetryPrinter.print(hardwareMap.appContext.getString(R.string.stopping_automode));
    }

}
