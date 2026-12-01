package receipt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

class OpenReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp() throws IsClosedException {

        receipt = new Receipt();

        receipt.addLine(new BigDecimal("10"), 2);
        receipt.addLine(new BigDecimal("5"), 3);
    }

    @Test
    void testGetTotal() {

        // Activació
        BigDecimal result = receipt.getTotal();

        // Comprovació
        assertEquals(new BigDecimal("35"), result);
    }

    @Test
    void testAddAnotherLine() throws IsClosedException {

        // Activació
        receipt.addLine(new BigDecimal("5"), 2);

        // Comprovació
        assertEquals(new BigDecimal("45"),
                receipt.getTotal());
    }

    @Test
    void testAddTaxes() throws IsClosedException {

        // Activació
        receipt.addTaxes(new BigDecimal("21"));

        // Comprovació
        assertEquals(new BigDecimal("42.35"),
                receipt.getTotal());
    }

    @Test
    void testAddZeroTaxes() throws IsClosedException {

        // Activació
        receipt.addTaxes(BigDecimal.ZERO);

        // Comprovació
        assertEquals(new BigDecimal("35"),
                receipt.getTotal());
    }
}