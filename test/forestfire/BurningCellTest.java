package forestfire;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BurningCellTest {

    private Cell cell;

    @BeforeEach
    void setUp(){
        cell = new Cell();
        cell.setRandomizer( new RandomizerDouble(false, true));
        cell.step(false);
        cell.setRandomizer( new RandomizerDouble(true, false));
        cell.step(false);
    }

    @Test
    void testBurningCellBecomesEmpty()
    {
        cell.step(false);
        assertEquals( State.EMPTY , cell.getState() );
    }

    @Test
    void testBurningCellBecomesEmptyWithBurningNeighbors(){
        cell.step(true);
        assertEquals( State.EMPTY , cell.getState() );
    }

}
