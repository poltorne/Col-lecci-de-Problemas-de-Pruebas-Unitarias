package receiptsearchable;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import static org.junit.jupiter.api.Assertions.*;

public class ClosedReceiptTest {

    private Receipt receipt;
    private ProductsDB productsDB;

    @BeforeEach
    public void setUp() throws IsClosedException, DoesNotExistException {
        productsDB = new ProductsDBDouble();
        receipt = new Receipt(productsDB);

        receipt.addLine("P001", 2);
        receipt.addLine("P002", 3);
        receipt.addTaxes(BigDecimal.valueOf(21));
    }

    @Test
    public void testGetTotal(){
        BigDecimal total = receipt.getTotal();
        assertEquals(BigDecimal.valueOf(42.35), total);
    }

    @Test
    public void testAddLine(){
        assertThrows(IsClosedException.class, new Executable(){
            @Override
            public void execute() throws Throwable{
                receipt.addLine("P001", 2);
            }
        });
    }

    @Test
    public void testAddTaxes(){
        assertThrows(IsClosedException.class, new Executable(){
            @Override
            public void execute() throws Throwable{
                receipt.addTaxes(BigDecimal.valueOf(21));
            }
        });
    }
}