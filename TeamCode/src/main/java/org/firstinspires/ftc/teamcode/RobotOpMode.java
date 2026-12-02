package org.firstinspires.ftc.teamcode;

import org.ravenainnovationstation.coeymanschameleons.robotcontroller.extensions.ExtensionBase;

import java.util.ArrayList;
import java.util.List;

public class RobotOpMode extends com.qualcomm.robotcore.eventloop.opmode.OpMode {
    RobotHardware robot;
    public TelemetryPrinter telemetryPrinter;
    public List<ExtensionBase> extensions;
    public RobotOpMode() {
        super();
        robot = new RobotHardware(this);
        telemetryPrinter = new TelemetryPrinter(this);
        extensions.add(new ExtensionBase(this));
    }

    private void print_extension_processing_message(ExtensionBase extension) {
        telemetryPrinter.debug(String.format(hardwareMap.appContext.getString(R.string.processing_extension_s), extension.getExtensionDisplayText()));
    }

    @Override
    public void init() {
        for (ExtensionBase extension: extensions) {
            print_extension_processing_message(extension);
            extension.init();
        }
    }

    @Override
    public void init_loop() {
        for (ExtensionBase extension: extensions) {
            print_extension_processing_message(extension);
            extension.init_loop();
        }
    }

    @Override
    public void start() {
        for (ExtensionBase extension: extensions) {
            print_extension_processing_message(extension);
            extension.start();
        }
    }

    @Override
    public void loop() {
        for (ExtensionBase extension: extensions) {
            print_extension_processing_message(extension);
            extension.loop();
        }
    }

    @Override
    public void stop() {
        for (ExtensionBase extension: extensions) {
            print_extension_processing_message(extension);
            extension.stop();
        }
    }
}
