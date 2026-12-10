package apocalypse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InfectedCellTest {

    private Cell cell;

   @BeforeEach
   void setUp(){
       // fem que s'infecta per el vei ja que el randomizer pot molestar
       cell = new Cell();
       cell.setRandomizer( new RandomizerDouble(false) );
       cell.step(true);
   }

   @Test
    void testInfectedAfter4Days(){

       for(int i=0; i<4; i++) cell.step(false);
       assertEquals( State.INFECTED , cell.getState() );

   }

   @Test
    void testRecoveredAfter5Days(){

       for(int i=0; i<5; i++) cell.step(false);
       assertEquals( State.RECOVERED , cell.getState() );

   }

   @Test
    void testRecoveredWithInfectedNeighbour(){

       for(int i=0; i<5; i++) cell.step(false);
       cell.step(true);
       assertEquals( State.RECOVERED , cell.getState() );

   }

   @Test
    void testIgnoresSpontaneousInfection(){

       for(int i=0; i<5; i++) cell.step(false);
       cell.setRandomizer( new RandomizerDouble(true) );
       cell.step(false);
       assertEquals( State.RECOVERED , cell.getState() );

   }

}
