package assignment;

import uk.ac.leedsbeckett.oop.*;

public class MyRailway extends OOPrailwaySim {

    private GameWorld world;

    private Locomotive[] locos = new Locomotive[20];
    private int locoIndex = 0;

    private final int MAX_LOCOS = 3;

    private final String[] VALID_COMMANDS = {
            "about","start","stop","addloco","addslowloco",
            "addnewloco","attachcarriage","detachcarriage",
            "speed","reset"
    };

    public MyRailway() {
        super();
        world = getWorld();
        setVisible(true);
    }

    @Override
    public void processCommand(String command) {

        String[] parts = command.split(" ");
        String cmd = parts[0].toLowerCase();

        if (!isCommandValid(cmd)) {
            displayMessage(cmd + " is an invalid command", ERROR);
            return;
        }

        try {
            switch (cmd) {

                case "about": {
                    about();
                    break;
                }

                case "start": {
                    startSimulation();
                    break;
                }

                case "stop": {
                    stopSimulation();
                    break;
                }

                case "reset": {
                    stopSimulation();
                    world = getWorld();
                    locoIndex = 0;
                    displayMessage("Simulation reset", INFO);
                    break;
                }

                case "addloco": {

                    if (locoIndex >= MAX_LOCOS) {
                        displayMessage("Maximum number of locomotives reached", ERROR);
                        break;
                    }

                    int x = 4, y = 3;

                    if (parts.length >= 3) {
                        try {
                            x = Integer.parseInt(parts[1]);
                            y = Integer.parseInt(parts[2]);
                        } catch (NumberFormatException e) {
                            displayMessage("Coordinates must be numbers", ERROR);
                            break;
                        }
                    } else {
                        displayMessage("Using default position (4,3)", INFO);
                    }

                    if (x < 0 || y < 0) {
                        displayMessage("Invalid position", ERROR);
                        break;
                    }

                    try {
                        Locomotive loco = new Locomotive(world, x, y);
                        addLocomotive(loco);
                        locos[locoIndex++] = loco;
                    } catch (Exception e) {
                        displayMessage("Invalid track position", ERROR);
                    }

                    break;
                }

                case "addslowloco": {

                    if (parts.length < 3) {
                        displayMessage("Usage: addslowloco x y", ERROR);
                        break;
                    }

                    int x = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);

                    SlowLocomotive slow = new SlowLocomotive(world, x, y);
                    addLocomotive(slow);
                    locos[locoIndex++] = slow;

                    break;
                }

                case "addnewloco": {

                    if (parts.length < 3) {
                        displayMessage("Usage: addnewloco x y", ERROR);
                        break;
                    }

                    int x = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);

                    NewLoco newLoco = new NewLoco(world, x, y, locoIndex + 1);
                    addLocomotive(newLoco);
                    locos[locoIndex++] = newLoco;

                    break;
                }

                case "attachcarriage": {

                    int id = 1;

                    if (parts.length >= 2) {
                        id = Integer.parseInt(parts[1]);
                    } else {
                        displayMessage("Default loco ID = 1", INFO);
                    }

                    addCarriageToLocomotive(id, new Carriage(world));
                    break;
                }

                case "detachcarriage": {

                    int detachId = 1;

                    if (parts.length >= 2) {
                        detachId = Integer.parseInt(parts[1]);
                    }

                    if (detachId <= 0 || detachId > locoIndex) {
                        displayMessage("Invalid locomotive ID", ERROR);
                        break;
                    }


                    displayMessage("Detach command executed for loco " + detachId, INFO);

                    break;
                }

                case "speed": {

                    if (parts.length < 3) {
                        displayMessage("Usage: speed id value", ERROR);
                        break;
                    }

                    int id = Integer.parseInt(parts[1]);
                    int speed = Integer.parseInt(parts[2]);

                    if (id <= 0 || id > locoIndex) {
                        displayMessage("Invalid locomotive ID", ERROR);
                        break;
                    }

                    if (speed < 0) {
                        displayMessage("Speed must be positive", ERROR);
                        break;
                    }

                    locos[id - 1].setAnimationStepPixels(speed);
                    break;
                }
            }

        } catch (NumberFormatException e) {
            displayMessage("Invalid input: numbers only", ERROR);
        } catch (Exception e) {
            displayMessage("Error: " + e.getMessage(), ERROR);
        }
    }

    private boolean isCommandValid(String command) {
        for (String valid : VALID_COMMANDS) {
            if (valid.equals(command)) return true;
        }
        return false;
    }

    @Override
    public void about() {
        super.about("Extended Railway System - Abdulaziz Alkayyal");
    }


    @Override
        public void onTick() {
            super.onTick();

            for (int i = 0; i < locoIndex; i++) {
                if (locos[i] != null) {
                    System.out.println(locos[i]);
                }
            }
        }

    }
