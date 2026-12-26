package assignment;

import uk.ac.leedsbeckett.oop.*;

public class SlowLocomotive extends Locomotive {

    public SlowLocomotive(GameWorld world, int x, int y) {
        super(world, x, y);
        setAnimationStepPixels(1);
    }
}
