package forestfire;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TreeCellTest {

    private Cell cell;

    @BeforeEach
    public void setUp(){
        cell = new Cell();
        cell.setRandomizer(new RandomizerDouble(false, true));
        cell.step(false);
    }

    @Test
    public void testTreeStaysTree(){
        cell.setRandomizer(new RandomizerDouble(false,false));
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
    }

    @Test
    public void testTreeBurnsWithBurningNeighbour(){
        cell.setRandomizer(new RandomizerDouble(false,false));
        cell.step(true);
        assertEquals(State.BURNING, cell.getState());
    }

    @Test
    public void testTreeBrunsSpontaneously(){
        cell.setRandomizer(new RandomizerDouble(true,false));
        cell.step(false);
        assertEquals(State.BURNING,cell.getState());

    }
}
