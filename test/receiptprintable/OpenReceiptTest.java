package receiptprintable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OpenReceiptTest {

    private ProductsDBDouble productsDB;
    private ReceiptPrinterDouble printer;
    private Receipt receipt;

    @BeforeEach
    void setUp() throws DoesNotExistException, IsClosedException {

        productsDB = new ProductsDBDouble();
        printer = new ReceiptPrinterDouble();
        receipt = new Receipt(productsDB,printer);
        receipt.addLine("P001",2);

    }

    @Test
    void testPrintOpenReceiptThrows(){

        assertThrows( IsNotClosedException.class , () -> receipt.printReceipt());

    }

    @Test
    void testPrintOpenReceiptPrintsNothing(){

        assertThrows( IsNotClosedException.class , () -> receipt.printReceipt());
        assertFalse( printer.isInitCalled() );

    }

}
