package org.firstinspires.ftc.teamcode;

import android.annotation.SuppressLint;

/**
 * This is where contact info constants go
 */
public class ContactChameleon {
    protected static String teamName = "Coeymans Chameleons";
    protected static int teamNumber = 32497;
    protected static String copyrightInfo = "Licensed under the GNU Affero General Public License version 3";
    protected static String email = "ravenainnovationstation@gmail.com";
    private static RobotOpMode opMode;

    ContactChameleon(RobotOpMode opMode1){
        opMode = opMode1;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getTeamNumber() {
        return teamNumber;
    }

    public String getCopyrightInfo() {
        return String.format("Copyright (c) 2026 FIRST, Ravena Innovation Station, %s. %s.", this.getTeamName(), copyrightInfo);
    }

    public String getEmail() {
        return email;
    }

    @SuppressLint("StringFormatMatches")
    public String getContactInfo(){
        return String.format(opMode.hardwareMap.appContext.getString(R.string.template_s_team_number_s_team_email_s), this.getCopyrightInfo(), this.getTeamNumber(), this.getEmail());
    }

}
