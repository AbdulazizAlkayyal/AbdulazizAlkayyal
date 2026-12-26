package assignment;

import uk.ac.leedsbeckett.oop.*;

public class NewLoco extends Locomotive {

    private int id;

    public NewLoco(GameWorld world, int x, int y, int id) {
        super(world, x, y);
        this.id = id;

        setAnimationStepPixels(1);

        System.out.println("NewLoco ID: " + id +
                " at " + getCellPosition());
    }

    @Override
    public String toString() {
        return "NewLoco ID: " + id +
                " Position: " + getCellPosition();
    }
}
