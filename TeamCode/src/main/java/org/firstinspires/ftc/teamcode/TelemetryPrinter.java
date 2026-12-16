package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import java.util.Arrays;

public class TelemetryPrinter {
    private OpMode opMode = null;

    public TelemetryPrinter(OpMode opMode1) {opMode = opMode1;}

    public void print(String input){
        opMode.telemetry.addData(opMode.hardwareMap.appContext.getString(R.string.line_begin), input);
    }

    private void _log(String level, String message) {
        this.print(String.format(opMode.hardwareMap.appContext.getString(R.string.template_ss), level.toUpperCase(), message));
    }

    public void helloWorld(String name) {
        this.print(String.format(opMode.hardwareMap.appContext.getString(R.string.hello_world_s), name));
    }

    public void log(String message) {
        this._log(opMode.hardwareMap.appContext.getString(R.string.log_level), message);
    }

    public void debug(String message) {
        this._log(opMode.hardwareMap.appContext.getString(R.string.debug_loglevel), message);
    }

    /**
     * Used for error handling only
     */
    public void noop(){}

    public void error() {
        error(new Exception(), false);
    }

    public void error(Exception e, boolean fatal) {
        String mainCaptionBase = opMode.hardwareMap.appContext.getString(R.string.bsod_caption_base);
        String mainCaption;

        if (fatal) {
            mainCaption = mainCaptionBase+opMode.hardwareMap.appContext.getString(R.string.bsod_caption_after_fatal);
        } else  {
            mainCaption = mainCaptionBase+opMode.hardwareMap.appContext.getString(R.string.bsod_caption_after_nonfatal);
        }

        this.print(mainCaption);
        String type = e.getClass().getName();
        String cause = e.getMessage();
        String trace = Arrays.toString(e.getStackTrace());
        String message = String.format(opMode.hardwareMap.appContext.getString(R.string.template_ssns), type, cause, trace);
        this._log(opMode.hardwareMap.appContext.getString(R.string.error), message);

        do noop(); while (fatal); // it's fine, this is supposed to make sure it won't start a fire
    }

}
