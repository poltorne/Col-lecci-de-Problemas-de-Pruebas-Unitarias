package receiptsearchable;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OpenReceiptTest {

    private Receipt receipt;
    private ProductsDB productsDB;

    @BeforeEach
    public void setUp() throws IsClosedException, DoesNotExistException {
        productsDB = new ProductsDBDouble();
        receipt = new Receipt(productsDB);

        receipt.addLine("P001", 2);
        receipt.addLine("P002", 3);
    }

    @Test
    public void testGetTotal(){
        BigDecimal total = receipt.getTotal();
        assertEquals(total, BigDecimal.valueOf(35));
    }

    @Test
    public void testAddLine() throws IsClosedException, DoesNotExistException{
        receipt.addLine("P003",1);
        BigDecimal total = receipt.getTotal();
        assertEquals(total, BigDecimal.valueOf(55));
    }

    @Test
    public void testAddTaxes() throws IsClosedException, DoesNotExistException{
        receipt.addTaxes(BigDecimal.valueOf(21));
        BigDecimal total = receipt.getTotal();
        assertEquals(total, BigDecimal.valueOf(42.35));
    }
}