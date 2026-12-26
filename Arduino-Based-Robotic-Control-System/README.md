# Arduino-Based Robotic Control and Automation System

Fischer Technik 3D Robot – Arduino Control

Arduino Uno code for controlling a Fischer Technik 3D Robot 24V using an eight-channel active-LOW relay module and four limit switches.

## Implemented scenarios

- **Scenario 1 – Pick and Place:** picks up a yellow cylinder and places it next to a white cylinder.
- **Scenario 2 – Loading Operation:** moves two cylinders individually to marked positions.

Both scenarios were physically tested five times during the university project. Each completed all five trials. This is a small test sample and does not establish long-term reliability.

## Hardware

- Arduino Uno
- Fischer Technik 3D Robot 24V
- Eight-channel active-LOW relay module
- Four limit switches

## Pin mapping

| Arduino pin | Function |
|---|---|
| D4 | Rotate right |
| D3 | Rotate left |
| D6 | Arm up |
| D7 | Arm down |
| D8 | Gripper support retract |
| D9 | Gripper support extend |
| D2 | Open claw |
| D5 | Close claw |
| D10 | Turntable limit switch |
| D11 | Z-axis limit switch |
| D12 | Arm limit switch |
| D13 | Gripper limit switch |

## Files

- `Scenario1_PickAndPlace.ino`
- `Scenario2_LoadingOperation.ino`

## How it works

The relay module is active-LOW: writing LOW activates a relay, while writing HIGH turns it off. The `stopRobot()` function sets all relay outputs HIGH.

The movement sequences use timed movements with `delay()`. The limit switches are checked before selected movements, but they are not continuously monitored while a delay is running. Movement timings may need adjustment for differences in the robot, power supply or mechanical setup.

## Safety

**Do not run this code on different hardware without checking the wiring and movement timings first.** Keep hands clear of the robot's moving parts. Switch off motor power before changing wiring. Test with the mechanism clear and be ready to disconnect power if movement is unexpected.

## Future work

An HC-SR04 ultrasonic sensor-based third scenario was proposed in the project report but was not physically implemented or tested. It is therefore not included as working code here. Further improvements could include non-blocking control using `millis()`, a state machine and better position feedback.

## Technologies

Arduino C++, Arduino Uno, relay control, digital inputs, limit switches and robotics.

