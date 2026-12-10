package apocalypse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RecoveredCellTest {

    private Cell cell;

    @BeforeEach
    void setUp(){

        cell = new Cell();
        cell.setRandomizer( new RandomizerDouble(false) );
        cell.step(true);
        for (int i=0; i<5; i++) cell.step(false);

    }

    @Test
    void testRecoveredWithInfectedNeighbour(){

        cell.step(true);
        assertEquals( State.RECOVERED , cell.getState() );

    }

    @Test
    void testIgnoresSpontaneousInfection(){

        cell.setRandomizer( new RandomizerDouble(true) );
        cell.step(false);
        assertEquals( State.RECOVERED , cell.getState() );

    }

}
