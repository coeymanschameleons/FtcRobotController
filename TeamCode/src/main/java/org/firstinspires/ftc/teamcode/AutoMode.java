package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.RobotHardware;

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
        telemetryPrinter.helloWorld(hardwareMap.appContext.getString(R.string.chameleons_on_the_bot));
    }

    @Override
    public void stop() {
        super.stop();
        telemetryPrinter.print(hardwareMap.appContext.getString(R.string.stopping_automode));
    }

}
