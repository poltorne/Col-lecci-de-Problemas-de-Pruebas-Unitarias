package receipt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GetTotalTest {

    private Receipt receipt;

    @BeforeEach
    void setUp(){
        receipt = new Receipt();
    }

    @Test
    void testEmptyReceipt() throws IsClosedException {
        BigDecimal total = receipt.getTotal();
        BigDecimal expectedResult = BigDecimal.valueOf(0);
        assertEquals(0,total.compareTo(expectedResult));
    }

    @Test
    void testGetTotalAddLine() throws IsClosedException {

        BigDecimal pricePerUnit = BigDecimal.valueOf(20);
        receipt.addLine(pricePerUnit,3);

        BigDecimal total = receipt.getTotal();
        BigDecimal expectedResult = BigDecimal.valueOf(60);
        assertEquals(0,total.compareTo(expectedResult));
    }

    @Test
    void testAddTaxes() throws IsClosedException {

        BigDecimal pricePerUnit = BigDecimal.valueOf(10);
        receipt.addLine(pricePerUnit,5);

        BigDecimal taxes = BigDecimal.valueOf(21);
        receipt.addTaxes(taxes);

        BigDecimal total = receipt.getTotal();
        BigDecimal expectedResult = new BigDecimal("60.5");
        assertEquals(0,total.compareTo(expectedResult));
    }





}
