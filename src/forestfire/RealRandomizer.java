package forestfire;

import java.util.Random;

public class RealRandomizer implements Randomizer {

    private Random random = new Random();


    @Override
    public boolean spontaneousBurn(double probability) {
        return random.nextDouble() < probability;
    }

    @Override
    public boolean spontaneousGrow(double probability) {
        return random.nextDouble() < probability;
    }
}
