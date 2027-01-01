package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

// MISSION 1: put your own name between the quotes.
@TeleOp(name = "YOUR NAME")
public class CampStarter extends LinearOpMode {

    @Override
    public void runOpMode() {

        // ===== INIT: find the five motors =====
        DcMotor frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        DcMotor frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        DcMotor backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        DcMotor backRight = hardwareMap.get(DcMotor.class, "backRight");
        DcMotor intake = hardwareMap.get(DcMotor.class, "intake");

        // The left motors face the other way, so they are flipped.
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);
        frontRight.setDirection(DcMotor.Direction.FORWARD);
        backRight.setDirection(DcMotor.Direction.FORWARD);
        intake.setDirection(DcMotor.Direction.FORWARD);

        // Wait here until the driver presses START.
        waitForStart();

        // ===== START: repeat this over and over until STOP =====
        while (opModeIsActive()) {

            // MISSION 2: read the joysticks. Replace each 0.
            double drive = 0;  // left stick, up and down
            double strafe = 0;  // left stick, side to side
            double turn = 0;  // right stick, side to side

            // MISSION 3: pick your speed, from 0.3 (slow) to 0.5 (fast).
            double speed = 0.3;

            // MISSION 4: send power to the wheels. Replace each 0.
            frontLeft.setPower((drive + strafe + turn) * speed);
            frontRight.setPower(0);
            backLeft.setPower(0);
            backRight.setPower(0);

            // MISSION 5: run the intake with a button. Replace the word false.
            if (false) {
                intake.setPower(1);
            } else {
                intake.setPower(0);
            }
        }
    }
}
