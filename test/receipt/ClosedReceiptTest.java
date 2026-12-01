package receipt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

class ClosedReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp() throws IsClosedException {

        receipt = new Receipt();

        receipt.addLine(new BigDecimal("10"), 2);
        receipt.addLine(new BigDecimal("5"), 3);

        receipt.addTaxes(new BigDecimal("21"));
    }

    @Test
    void testGetTotalClosed() {

        // Activació
        BigDecimal result = receipt.getTotal();

        // Comprovació
        assertEquals(new BigDecimal("42.35"), result);
    }

    @Test
    void testAddLineClosed() {

        // Activació i comprovació
        assertThrows(IsClosedException.class,
                () -> receipt.addLine(
                        new BigDecimal("10"), 2));
    }

    @Test
    void testAddTaxesClosed() {

        // Activació i comprovació
        assertThrows(IsClosedException.class,
                () -> receipt.addTaxes(
                        new BigDecimal("21")));
    }
}