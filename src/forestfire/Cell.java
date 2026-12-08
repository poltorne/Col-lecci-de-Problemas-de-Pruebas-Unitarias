package forestfire;

public class Cell {
    private static double PBURN = 0.00006;
    private static double PGROWTH = 0.01;
    private State state;
    private Randomizer randomizer;
    public  Cell(){
        this.state = State.EMPTY;
        this.randomizer = new RealRandomizer();
    }

    public State getState(){
        return state;
    }
    public void setRandomizer(Randomizer randomizer) {
        this.randomizer = randomizer;
    }

    public void step(boolean hasBurningNeighbour){
        if(state == State.BURNING){
            state = State.EMPTY;
        } else if (state == State.TREE) {
            if(hasBurningNeighbour || randomizer.spontaneousBurn(PBURN)){
                state = State.BURNING;
            }
        } else if (state == State.EMPTY) {
            if (randomizer.spontaneousGrow(PGROWTH)){
                state = State.TREE;
            }
        }

    }
}
