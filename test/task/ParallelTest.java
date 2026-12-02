package task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParallelTest {

    private Parallel parallel;

    @BeforeEach
    void setUp(){
        parallel = new Parallel();
    }

    @Test
    void testDurationInDays() {

        BigDecimal cost = BigDecimal.valueOf(1);

        Simple simple1 = new Simple(cost,5);
        Simple simple2 = new Simple(cost,10);
        Simple simple3 = new Simple(cost,20);

        parallel.addSubtask(simple1);
        parallel.addSubtask(simple3);
        parallel.addSubtask(simple2);

        int durationInDays = parallel.durationInDays();

        assertEquals(20, durationInDays);
    }

    @Test
    void testDurationInDaysNoSubTasks(){

        int durationInDays = parallel.durationInDays();
        assertEquals(0,durationInDays);

    }

    @Test
    void testCostInEuros(){

        BigDecimal cost1 = BigDecimal.valueOf(10);
        BigDecimal cost2 = BigDecimal.valueOf(100);
        BigDecimal cost3 = BigDecimal.valueOf(3);

        Simple simple1 = new Simple(cost1,5);
        Simple simple2 = new Simple(cost2, 15);
        Simple simple3 = new Simple(cost3, 1);

        parallel.addSubtask(simple1);
        parallel.addSubtask(simple2);
        parallel.addSubtask(simple3);

        BigDecimal totalCost = parallel.costInEuros();
        BigDecimal expectedCost = BigDecimal.valueOf(10 + 100 + 3);

        assertEquals(0, expectedCost.compareTo(totalCost));

    }

    @Test
    void testSequentialInParallel(){

        BigDecimal cost1 = BigDecimal.valueOf(15);
        BigDecimal cost2 = BigDecimal.valueOf(55);
        BigDecimal cost3 = BigDecimal.valueOf(10);

        Simple simple1 = new Simple(cost1,40);
        Simple simple2 = new Simple(cost2, 60);
        Simple simple3 = new Simple(cost3, 81);

        Sequential sequential = new Sequential();

        sequential.addSubtask(simple2);
        sequential.addSubtask(simple3);

        parallel.addSubtask(simple1);
        parallel.addSubtask(sequential);

        int durationInDays = parallel.durationInDays();
        int expectedDurationInDays = 81 + 60;

        assertEquals( expectedDurationInDays, durationInDays );
    }

}
