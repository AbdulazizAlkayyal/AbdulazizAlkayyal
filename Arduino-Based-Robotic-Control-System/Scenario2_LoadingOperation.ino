// Scenario 2 - Loading Operation
// Fischer Technik 3D Robot 24V controlled by Arduino Uno.
// Relay module is active-LOW.

// Relay pins
int Relay_1 = 4; // Right
int Relay_2 = 3; // Left
int Relay_3 = 6; // Up
int Relay_4 = 7; // Down
int Relay_5 = 8; // Gripper backward
int Relay_6 = 9; // Gripper forward
int Relay_7 = 2; // Open claw
int Relay_8 = 5; // Close claw

// Limit switches
int TT_Limit = 10;
int Z_Limit = 11;
int Arm_Limit = 12;
int Grip_Limit = 13;

void setup() {
  pinMode(Relay_1, OUTPUT);
  pinMode(Relay_2, OUTPUT);
  pinMode(Relay_3, OUTPUT);
  pinMode(Relay_4, OUTPUT);
  pinMode(Relay_5, OUTPUT);
  pinMode(Relay_6, OUTPUT);
  pinMode(Relay_7, OUTPUT);
  pinMode(Relay_8, OUTPUT);

  pinMode(TT_Limit, INPUT);
  pinMode(Z_Limit, INPUT);
  pinMode(Arm_Limit, INPUT);
  pinMode(Grip_Limit, INPUT);

  stopRobot();

  Serial.begin(9600);
  Serial.println("Scenario 2 - Loading Operation");

  delay(2000);

  // FIRST CYLINDER

  // Step 1: Move down to first cylinder
  if (digitalRead(Z_Limit) == LOW) {
    digitalWrite(Relay_4, LOW);
    delay(7600);
    stopRobot();
  }

  delay(500);

  // Step 2: Close claw
  digitalWrite(Relay_8, LOW);
  delay(1180);
  stopRobot();

  delay(500);

  // Step 3: Move up
  if (digitalRead(Z_Limit) == LOW) {
    digitalWrite(Relay_3, LOW);
    delay(7880);
    stopRobot();
  }

  delay(500);

  // Step 4: Rotate right
  if (digitalRead(TT_Limit) == LOW) {
    digitalWrite(Relay_1, LOW);
    delay(9640);
    stopRobot();
  }

  delay(500);

  // Step 5: Gripper support forward
  if (digitalRead(Arm_Limit) == LOW) {
    digitalWrite(Relay_6, LOW);
    delay(3220);
    stopRobot();
  }

  delay(500);

  // Step 6: Move down to first tray position
  if (digitalRead(Z_Limit) == LOW) {
    digitalWrite(Relay_4, LOW);
    delay(1500);
    stopRobot();
  }

  delay(500);

  // Step 7: Open claw
  if (digitalRead(Grip_Limit) == LOW) {
    digitalWrite(Relay_7, LOW);
    delay(1240);
    stopRobot();
  }

  delay(500);

  // Step 8: Move up
  digitalWrite(Relay_3, LOW);
  delay(1500);
  stopRobot();

  delay(500);

  // Step 9: Gripper support backward
  digitalWrite(Relay_5, LOW);
  delay(3220);
  stopRobot();

  delay(500);

  // Step 10: Rotate left
  digitalWrite(Relay_2, LOW);
  delay(9640);
  stopRobot();

  delay(500);

  // SECOND CYLINDER

  // Step 11: Move down to second cylinder
  if (digitalRead(Z_Limit) == LOW) {
    digitalWrite(Relay_4, LOW);
    delay(7600);
    stopRobot();
  }

  delay(500);

  // Step 12: Close claw
  digitalWrite(Relay_8, LOW);
  delay(1180);
  stopRobot();

  delay(500);

  // Step 13: Move up
  if (digitalRead(Z_Limit) == LOW) {
    digitalWrite(Relay_3, LOW);
    delay(7880);
    stopRobot();
  }

  delay(500);

  // Step 14: Rotate right
  if (digitalRead(TT_Limit) == LOW) {
    digitalWrite(Relay_1, LOW);
    delay(9640);
    stopRobot();
  }

  delay(500);

  // Step 15: Gripper support forward
  if (digitalRead(Arm_Limit) == LOW) {
    digitalWrite(Relay_6, LOW);
    delay(3220);
    stopRobot();
  }

  delay(500);

  // Step 16: Move down to second tray position
  if (digitalRead(Z_Limit) == LOW) {
    digitalWrite(Relay_4, LOW);
    delay(1500);
    stopRobot();
  }

  delay(500);

  // Step 17: Open claw
  if (digitalRead(Grip_Limit) == LOW) {
    digitalWrite(Relay_7, LOW);
    delay(1240);
    stopRobot();
  }

  delay(500);

  // Step 18: Move up
  digitalWrite(Relay_3, LOW);
  delay(1500);
  stopRobot();

  delay(500);

  // Step 19: Gripper support backward
  digitalWrite(Relay_5, LOW);
  delay(3220);
  stopRobot();

  delay(500);

  // Step 20: Rotate left
  digitalWrite(Relay_2, LOW);
  delay(9640);
  stopRobot();

  Serial.println("Scenario 2 completed!");
}

// Stop all relays (active-LOW module)
void stopRobot() {
  digitalWrite(Relay_1, HIGH);
  digitalWrite(Relay_2, HIGH);
  digitalWrite(Relay_3, HIGH);
  digitalWrite(Relay_4, HIGH);
  digitalWrite(Relay_5, HIGH);
  digitalWrite(Relay_6, HIGH);
  digitalWrite(Relay_7, HIGH);
  digitalWrite(Relay_8, HIGH);
}

void loop() {
}
