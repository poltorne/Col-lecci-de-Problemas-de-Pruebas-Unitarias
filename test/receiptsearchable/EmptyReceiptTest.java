package receiptsearchable;

import java.lang.reflect.Executable;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmptyReceiptTest {
    private Receipt receipt;
    private ProductsDB productsDB;

    @BeforeEach
    public void setUp(){
        productsDB = new ProductsDBDouble();
        receipt = new Receipt(productsDB);
    }


    @Test
    public void testEmptyReceipt(){
        BigDecimal result = receipt.getTotal();
        assertEquals(result, BigDecimal.valueOf(0));
    }

    @Test
    public void testAddLine() throws IsClosedException, DoesNotExistException{
        receipt.addLine("P001", 10);
        receipt.addLine("P002", 3);
        BigDecimal total = receipt.getTotal();
        assertEquals(BigDecimal.valueOf(115), total);
    }

    @Test
    public void testAddTaxes() throws IsClosedException{
        receipt.addTaxes(BigDecimal.valueOf(21));
        BigDecimal total = receipt.getTotal();
        assertEquals(BigDecimal.valueOf(0), total);
    }

}
