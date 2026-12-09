package apocalypse;

import java.util.Random;

public class RealRandomizer implements Randomizer{

    private Random random = new Random();

    @Override
    public boolean spontaneousInfect(double probability){ return random.nextDouble() < probability;}
}
