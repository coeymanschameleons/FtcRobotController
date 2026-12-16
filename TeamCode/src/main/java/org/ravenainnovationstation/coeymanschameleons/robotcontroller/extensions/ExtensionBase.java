package org.ravenainnovationstation.coeymanschameleons.robotcontroller.extensions;

import org.firstinspires.ftc.teamcode.R;
import org.firstinspires.ftc.teamcode.RobotOpMode;

public class ExtensionBase {
    private RobotOpMode opMode;
    public String id = "org.ravenainnovationstation.coeymanschameleons.baseextension";
    public String ext_name = "Base Extension";
    public String description = "This is the base of all extensions";

    public ExtensionBase(RobotOpMode opMode1){
        opMode = opMode1;
    }

    public String getTranslation(int resId){
        return opMode.hardwareMap.appContext.getString(resId);
    }

    public String getId(){
        return id;
    }

    public String getExt_name(){
        return ext_name;
    }

    public String getDescription(){
        return description;
    }

    public String getExtensionDisplayText(){
        return String.format(getTranslation(R.string.template_ssns), this.getExt_name(), this.getId(), this.getDescription());
    }

    public void init() {
        opMode.telemetryPrinter.helloWorld(this.getTranslation(R.string.teamname_short));
    }

    public void init_loop() {
        opMode.telemetryPrinter.helloWorld(this.getTranslation(R.string.hello_who_during_init_loop));
    }

    public void start() {
        opMode.telemetryPrinter.print(this.getTranslation(R.string.starting_automode));

    }

    public void loop() {
        opMode.telemetryPrinter.helloWorld(this.getTranslation(R.string.chameleons_on_the_bot));
    }

    public void stop() {
        opMode.telemetryPrinter.print(this.getTranslation(R.string.stopping_automode));
    }
}
