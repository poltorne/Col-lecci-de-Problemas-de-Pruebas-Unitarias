package apocalypse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SusceptibleCellTest {

    private Cell cell;

    @BeforeEach
    void setUp(){
        cell = new Cell();
    }

    @Test
    void testInitialStateSusceptible(){

        assertEquals(State.SUSCEPTIBLE, cell.getState());

    }

    @Test
    void testInfectedByNeighbour(){

        cell.setRandomizer( new RandomizerDouble(false) );
        cell.step(true);
        assertEquals( State.INFECTED , cell.getState() );

    }

    @Test
    void testSpontaneousInfection(){

        cell.setRandomizer( new RandomizerDouble(true) );
        cell.step(false);
        assertEquals( State.INFECTED , cell.getState() );

    }

    @Test
    void testStaysSusceptible(){

        cell.setRandomizer( new RandomizerDouble(false) );
        cell.step(false);
        assertEquals( State.SUSCEPTIBLE , cell.getState() );

    }


}
