package task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class SequentialTest {

    private Sequential sequential;

    @BeforeEach
    void setUp() {
        sequential = new Sequential();
    }

    @Test
    void testEmptySequential() {
        sequential = new Sequential();
        BigDecimal cost = sequential.costInEuros();
        int duration = sequential.durationInDays();

        BigDecimal expectedCost = BigDecimal.valueOf(0);
        int expectedDuration = 0;

        assertEquals(0, expectedCost.compareTo(cost));
        assertEquals(expectedDuration, duration);

    }

    @Test
    void testOneSubtask() {
        Task simpleTask = new Simple(BigDecimal.valueOf(10.50), 5);
        sequential.addSubtask(simpleTask);

        BigDecimal cost = sequential.costInEuros();
        int duration = sequential.durationInDays();

        BigDecimal expectedCost = BigDecimal.valueOf(10.50);
        int expectedDuration = 5;

        assertEquals(0, expectedCost.compareTo(cost));
        assertEquals(expectedDuration, duration);
    }

    @Test
    void testSeveralSubtasks() {
        Task subtask1 = new Simple(BigDecimal.valueOf(10.5), 4);
        Task subtask2 = new Simple(BigDecimal.valueOf(30.1), 8);
        Task subtask3 = new Simple(BigDecimal.valueOf(15.9), 6);

        sequential.addSubtask(subtask1);
        sequential.addSubtask(subtask2);
        sequential.addSubtask(subtask3);

        BigDecimal cost = sequential.costInEuros();
        int days = sequential.durationInDays();

        BigDecimal expectedCost = BigDecimal.valueOf(56.5);
        int expectedDays = 18;

        assertEquals(0,expectedCost.compareTo(cost));
        assertEquals(expectedDays,days);
    }

    @Test
    void testComposedSubtasks() {
        Parallel parallel = new Parallel();
        parallel.addSubtask(new Simple(BigDecimal.valueOf(20),4));
        parallel.addSubtask(new Simple(BigDecimal.valueOf(19), 6));

        sequential.addSubtask(new Simple(BigDecimal.valueOf(10),3));
        sequential.addSubtask(parallel);

        BigDecimal cost = sequential.costInEuros();
        int days = sequential.durationInDays();

        BigDecimal expectedCost = BigDecimal.valueOf(49);
        int expectedDays = 9;

        assertEquals(0,expectedCost.compareTo(cost));
        assertEquals(expectedDays,days);
    }

    @Test
    void testNullSubtask() {
        assertThrows(IllegalArgumentException.class, () -> sequential.addSubtask(null));
    }
}