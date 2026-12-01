package receipt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

class EmptyReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp() {
        receipt = new Receipt();
    }

    @Test
    void testEmptyTotal() {

        // Activació
        BigDecimal result = receipt.getTotal();

        // Comprovació
        assertEquals(BigDecimal.ZERO, result);
    }

    @Test
    void testAddFirstLine() throws IsClosedException {

        // Activació
        receipt.addLine(new BigDecimal("10"), 2);

        // Comprovació
        assertEquals(new BigDecimal("20"),
                receipt.getTotal());
    }

    @Test
    void testAddTaxesToEmptyReceipt()
            throws IsClosedException {

        // Activació
        receipt.addTaxes(new BigDecimal("21"));

        // Comprovació
        assertEquals(BigDecimal.ZERO,
                receipt.getTotal());
    }
}