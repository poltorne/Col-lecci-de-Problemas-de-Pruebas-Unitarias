package receipt;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class AddLineTest {

    private Receipt receipt;

    @BeforeEach
    void setUp(){
        receipt = new Receipt();
    }

    @Test
    void testOneLine() throws IsClosedException {

        BigDecimal pricePerUnit = BigDecimal.valueOf(10);
        receipt.addLine(pricePerUnit,5);
        BigDecimal total = receipt.getTotal();

        BigDecimal expectedResult = BigDecimal.valueOf(50);
        assertEquals(0,expectedResult.compareTo(total));
    }

    @Test
    void testSeveralLines() throws IsClosedException {
        BigDecimal pricePerUnit;

        pricePerUnit = BigDecimal.valueOf(5);
        receipt.addLine(pricePerUnit,4); // 20

        pricePerUnit = BigDecimal.valueOf(1);
        receipt.addLine(pricePerUnit,10); // 20 + 10 = 30

        pricePerUnit = BigDecimal.valueOf(100);
        receipt.addLine(pricePerUnit,1); // 30 + 100 = 130

        BigDecimal expectedResult = BigDecimal.valueOf(130);
        BigDecimal total = receipt.getTotal();
        assertEquals(0, expectedResult.compareTo(total));
    }

    @Test
    void testClosedReceipt() throws IsClosedException {

        BigDecimal pricePerUnit = BigDecimal.valueOf(200);
        receipt.addLine(pricePerUnit,5);

        BigDecimal percent = BigDecimal.valueOf(21);
        receipt.addTaxes(percent);

        final BigDecimal pricePerUnitFinal = BigDecimal.valueOf(1000);
        assertThrows( IsClosedException.class , () -> receipt.addLine(pricePerUnitFinal, 2) );

    }
}
