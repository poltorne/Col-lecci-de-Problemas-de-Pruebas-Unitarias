package receipt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AddTaxesTest {

    private Receipt receipt;

    @BeforeEach
    void setUp(){ receipt = new Receipt(); }

    @Test
    void testTaxesCalculateCorrectly() throws IsClosedException
    {
        BigDecimal pricePerUnit = BigDecimal.valueOf(10);
        receipt.addLine(pricePerUnit,10);

        BigDecimal percent = BigDecimal.valueOf(21);
        receipt.addTaxes(percent);

        BigDecimal expectedResult = BigDecimal.valueOf(121);
        BigDecimal total = receipt.getTotal();
        assertEquals(0, expectedResult.compareTo(total));
    }

    @Test
    void testAddTaxesClosesReceipt() throws IsClosedException
    {
        BigDecimal pricePerUnit = BigDecimal.valueOf(100);
        receipt.addLine(pricePerUnit,10);
        pricePerUnit = BigDecimal.valueOf(50);
        receipt.addLine(pricePerUnit,50);

        BigDecimal taxes = BigDecimal.valueOf(10);
        receipt.addTaxes(taxes);

        BigDecimal pricePerUnitFinal = BigDecimal.valueOf(10);
        assertThrows( IsClosedException.class , () -> receipt.addLine(pricePerUnitFinal, 10));
    }

    @Test
    void testAddTaxesTwiceThrowsException() throws IsClosedException
    {
        BigDecimal pricePerUnit = BigDecimal.valueOf(20);
        receipt.addLine(pricePerUnit, 5);

        BigDecimal taxes = BigDecimal.valueOf(21);
        receipt.addTaxes(taxes);
        BigDecimal taxes2 = BigDecimal.valueOf(14);
        assertThrows( IsClosedException.class, () -> receipt.addTaxes(taxes2));
    }
}
