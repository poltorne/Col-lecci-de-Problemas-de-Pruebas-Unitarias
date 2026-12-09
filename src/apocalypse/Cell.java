package apocalypse;

public class Cell {
    private static double PINFECT = 0.00006;
    private static int RECOVERP = 5;
    private int daysInfected = 0;
    private State state;
    private Randomizer randomizer;

    public Cell(){
        this.state = State.SUSCEPTIBLE;
        this.randomizer = new RealRandomizer();
    }

    public State getState(){ return state;}
    public void setRandomizer(Randomizer randomizer){this.randomizer = randomizer;}
    public void step(boolean hasInfectedNeighbour){
        if (state == State.INFECTED){
            daysInfected ++;
            if( daysInfected >= RECOVERP){
                state = State.RECOVERED;
            }
        } else if (state == State.SUSCEPTIBLE) {
            if(hasInfectedNeighbour || randomizer.spontaneousInfect(PINFECT)){
                state = State.INFECTED;
            }
        }
    }
}
