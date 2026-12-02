package task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimpleTest {

    private Simple simple;

    @BeforeEach
    public void setUp() {
        simple = new Simple(BigDecimal.valueOf(0), 0);
    }

    @Test
    public void testZeroValues() {
        BigDecimal cost = simple.costInEuros();
        int duration = simple.durationInDays();

        BigDecimal expectedCost = BigDecimal.valueOf(0);
        int expectedDuration = 0;

        assertEquals(0, expectedCost.compareTo(cost));
        assertEquals(expectedDuration, duration);
    }

    @Test
    public void testPositiveValues() {
        // Crear una Simple con un coste positivo (por ejemplo con decimales) y comprobar costInEuros()
        simple = new Simple(BigDecimal.valueOf(10.50), 5);

        BigDecimal cost = simple.costInEuros();
        int duration = simple.durationInDays();

        BigDecimal expectedCost = BigDecimal.valueOf(10.50);
        int expectedDuration = 5;

        assertEquals(0, expectedCost.compareTo(cost));
        assertEquals(expectedDuration, duration);
    }
    @Test
    void testNegativeValues() {
        final BigDecimal negativeCost = BigDecimal.valueOf(-5.75);
        final BigDecimal validCost = BigDecimal.valueOf(5.75);

        assertThrows(IllegalArgumentException.class, () -> new Simple(negativeCost, 3));
        assertThrows(IllegalArgumentException.class, () -> new Simple(validCost, -3));
        assertThrows(IllegalArgumentException.class, () -> new Simple(negativeCost, -3));
    }
}