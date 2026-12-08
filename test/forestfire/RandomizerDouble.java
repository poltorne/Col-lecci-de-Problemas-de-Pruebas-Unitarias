package forestfire;

public class RandomizerDouble implements Randomizer{

    private boolean burn;
    private boolean grow;

    public RandomizerDouble(boolean burn, boolean grow){

        this.burn = burn;
        this.grow = grow;

    }

    @Override
    public boolean spontaneousBurn(double probability) {
        return burn;
    }

    @Override
    public boolean spontaneousGrow(double probability) {
        return grow;
    }
}
