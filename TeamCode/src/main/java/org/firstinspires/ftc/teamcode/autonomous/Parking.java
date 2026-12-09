package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.core.Robot;

@Autonomous(name = "Parking", group = "Auto")
public class AutoDepotSide extends LinearOpMode {

    // Tunables (change these, not the logic)
    private static final double DRIVE_POWER = 0.35;  // if you see slip, drop to 0.30
    private static final double BACK_UP_IN = -2.5;
    private static final double BACKUP_TIMEOUT_S = 2.5;

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap, telemetry);

        telemetry.addLine("Auto ready");
        telemetry.update();

        waitForStart();
        if (!opModeIsActive()) return;

        // Always reset references at the start of auto
        robot.drive.resetEncoders();
        robot.drive.resetHeading();

        // Back up with IMU hold + timeout safety
        robot.drive.driveStraightBlocking(this, BACK_UP_IN, DRIVE_POWER, BACKUP_TIMEOUT_S);

        robot.stopAll();
    }
}