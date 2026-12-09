package apocalypse;

public class RandomizerDouble implements Randomizer{

    private boolean infect;

    public RandomizerDouble ( boolean infect ) {
        this.infect = infect;
    }

    @Override
    public boolean spontaneousInfect( double probability ) {
        return infect;
    }

}
