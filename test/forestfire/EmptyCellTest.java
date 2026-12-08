package forestfire;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmptyCellTest {

    private Cell cell;

    @BeforeEach
    public void setUp(){
        cell = new Cell();
    }

    @Test
    public void testInitialStateEmpty(){
        assertEquals(State.EMPTY,cell.getState());
    }

    @Test
    public void testEmptyCellBecomeTree(){
        cell.setRandomizer(new RandomizerDouble(false,true));
        cell.step(false);
        assertEquals(State.TREE,cell.getState());
    }

    @Test
    public void testEmptyCellNotGrow(){
        cell.setRandomizer(new RandomizerDouble(false, false));
        cell.step(true);
        assertEquals(State.EMPTY, cell.getState());
    }
}
