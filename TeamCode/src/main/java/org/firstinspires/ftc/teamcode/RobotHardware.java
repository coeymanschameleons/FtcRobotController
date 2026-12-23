package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.Rev9AxisImuOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import java.util.Arrays;

/**
 * See org.firstinspires.ftc.robotcontroller.external.samples.externalhardware.RobotHardware for the FTC example
 */
public class RobotHardware {
    private RobotOpMode opMode = null;
    private DcMotor frontLeftDrive   = null;
    private DcMotor frontRightDrive  = null;
    private DcMotor backLeftDrive   = null;
    private DcMotor backRightDrive  = null;
    private Servo spinner1 = null;
    private NormalizedColorSensor colorSensor = null;
    public boolean isSpendexerIndexing = false;
    IMU imu = null;
    private IMU.Parameters parameters = null;
    private ElapsedTime uptime = new ElapsedTime();
    public ElapsedTime timer = new ElapsedTime();
    
    public enum CIRCLE_DIRECTIONS {
        LEFT,
        RIGHT,
        NONE
    }
    

    public RobotHardware(RobotOpMode opMode1) {
        opMode = opMode1;
    }

    private DcMotor getDcMotor(String id) {
        DcMotor motor = opMode.hardwareMap.get(DcMotor.class, id);
        return motor;
    }

    private Servo getServo(String id) {
        Servo servo = opMode.hardwareMap.get(Servo.class, id);
        return servo;
    }

    private IMU getImu(String id) {
        final IMU imu2 = opMode.hardwareMap.get(IMU.class, id);
        return imu2;
    }

    private NormalizedColorSensor getColorSensor(String id) {
        final NormalizedColorSensor sensor = opMode.hardwareMap.get(NormalizedColorSensor.class, id);
        return sensor;
    }

    private void _init() throws Exception {
        // set up motors
        frontLeftDrive = this.getDcMotor(opMode.hardwareMap.appContext.getString(R.string.hw_frontleftdrive));
        frontRightDrive = this.getDcMotor(opMode.hardwareMap.appContext.getString(R.string.frontrightdrive));
        backLeftDrive = this.getDcMotor(opMode.hardwareMap.appContext.getString(R.string.backleftdrive));
        backRightDrive = this.getDcMotor(opMode.hardwareMap.appContext.getString(R.string.backrightdrive));
        boolean initColorSensor = opMode.hardwareMap.appContext.getString(R.string.enableColorSensor).equals("true");
        if (initColorSensor){
            colorSensor = this.getColorSensor(opMode.hardwareMap.appContext.getString(R.string.colorsensor_hw));
        }
        spinner1 = this.getServo(opMode.hardwareMap.appContext.getString(R.string.spinner1));

        // set up imu
        imu = getImu(opMode.hardwareMap.appContext.getString(R.string.imuname));
        parameters = new IMU.Parameters(new Rev9AxisImuOrientationOnRobot(
                Rev9AxisImuOrientationOnRobot.LogoFacingDirection.UP,
                Rev9AxisImuOrientationOnRobot.I2cPortFacingDirection.RIGHT
        ));
        imu.initialize(parameters);

        // set directions

        frontLeftDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotorSimple.Direction.FORWARD);
        backRightDrive.setDirection(DcMotorSimple.Direction.FORWARD);
        backRightDrive.setDirection(DcMotorSimple.Direction.FORWARD);
        spinner1.setDirection(Servo.Direction.FORWARD);

        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        uptime.reset(); // do not reset after
        timer.reset();
    }

    public double getHeading(){
        return -imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
    }

    public void setDrivePowerOnAllFours(double frontLeft, double frontRight, double backLeft, double backRight) {
        // set left drive
        frontLeftDrive.setPower(frontLeft);
        backLeftDrive.setPower(backLeft);

        // set right drive
        frontRightDrive.setPower(frontRight);
        backRightDrive.setPower(backRight);
    }

    public void setDrivePower(double left, double right) {
        setDrivePowerOnAllFours(left, right, left, right);
    }

    public void setArmPower(double power) {
        // stub, fill in later
        this.setPollenWheelPosition(power);
    }

    public void setPollenWheelPosition(double angle) {
        spinner1.setPosition(angle);
    }

    public double getPollenWheelPosition(){
        return (double)spinner1.getPosition();
    }

    public void driveRobot(double drive, double turn) {
        double left = drive + turn;
        double right = drive - turn;

        double max = Math.max(Math.abs(left), Math.abs(right));

        if (max > 1.0) {
            left /= max;
            right /= max;
        }

        setDrivePower(left, right);
    }

    public void driveField(double lx, double ly, double rx, double heading) {
        double rotx = (lx*Math.cos(heading))+(ly*Math.sin(heading));
        double roty = (-(lx*Math.sin(heading)))+(ly*Math.cos(heading));
        // Normalize motor powers
        double denominator = Math.max(
                Math.abs(roty) +
                        Math.abs(rotx) +
                        Math.abs(rx), 1.0
        );

        double frontLeft = ((roty+rotx)+rx) / denominator;
        double backLeft = ((roty-rotx)+rx) / denominator;
        double frontRight = ((roty-rotx)-rx) / denominator;
        double backRight = ((roty+rotx)-rx) / denominator;

        setDrivePowerOnAllFours(frontLeft,frontRight,backLeft,backRight);
    }
    
    public double getImuYaw(){
        return this.imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }
    
    public void circle(CIRCLE_DIRECTIONS direction) {
        if (direction == CIRCLE_DIRECTIONS.LEFT) {
            backLeftDrive.setPower(0.3);
            frontLeftDrive.setPower(0.3);
            backRightDrive.setPower(-0.3);
            frontRightDrive.setPower(-0.3);
        } else if (direction == CIRCLE_DIRECTIONS.RIGHT) {
            frontRightDrive.setPower(0.3);
            backRightDrive.setPower(0.3);
            backLeftDrive.setPower(-0.3);
            frontLeftDrive.setPower(-0.3);
        } else if (direction == CIRCLE_DIRECTIONS.NONE) {
            frontLeftDrive.setPower(0);
            backLeftDrive.setPower(0);
            backRightDrive.setPower(0);
            frontRightDrive.setPower(0);
        }
    }

    public NormalizedRGBA senseColor(){
        final NormalizedRGBA color = this.colorSensor.getNormalizedColors();
        return color;
    }

    /**
     *
     * @param offset offset
     */
    public void setHandPositions (double offset) {
//        offset = Range.clip(offset, -0.5, 0.5);
        // set positions, here is the ftc sample code
        /*
         leftHand.setPosition(MID_SERVO + offset);
        rightHand.setPosition(MID_SERVO - offset);
         */
    }

    public void init() throws RobotHardwareInitializationFailed{
        opMode.telemetryPrinter.print(opMode.hardwareMap.appContext.getString(R.string.initializing_hardware_message));
        try {
            this._init();
        } catch (Exception e) {
            opMode.telemetryPrinter.print(opMode.hardwareMap.appContext.getString(R.string.hardware_initialization_failed));
            throw new RobotHardwareInitializationFailed(e.getMessage() + "\n" + Arrays.toString(e.getStackTrace()));
        }
    }
}
