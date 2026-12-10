package receiptprintable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClosedReceiptTest {

    private ProductsDBDouble productsDB;
    private ReceiptPrinterDouble printer;
    private Receipt receipt;

    @BeforeEach
    void setUp() throws DoesNotExistException, IsClosedException {

        productsDB = new ProductsDBDouble();
        printer = new ReceiptPrinterDouble();
        receipt = new Receipt(productsDB,printer);
        receipt.addLine("P001",2);
        receipt.addLine("P002", 1);
        receipt.addTaxes(BigDecimal.valueOf(21));

    }

    @Test
    void testPrintsHeader() throws DoesNotExistException, IsNotClosedException{

        receipt.printReceipt();
        assertTrue( printer.isInitCalled() );

    }

    @Test
    void testPrintsProducts() throws IsNotClosedException, DoesNotExistException {

        receipt.printReceipt();

        assertEquals( "Seat Ibiza" , printer.getDescriptions().get(0) );
        assertEquals( 2 , printer.getQuantities().get(0) );
        assertEquals( 0 , new BigDecimal("18000").compareTo( printer.getPrices().get(0) ));

        assertEquals( "Renault Clio" , printer.getDescriptions().get(1) );
        assertEquals( 1 , printer.getQuantities().get(1) );
        assertEquals( 0 , new BigDecimal("22000").compareTo( printer.getPrices().get(1) ));


    }

    @Test
    void testPrintsTaxes() throws IsNotClosedException, DoesNotExistException {

        receipt.printReceipt();
        assertEquals( 0 , new BigDecimal("12180").compareTo( printer.getTaxes() ));

    }

    @Test
    void testPrintsTotal() throws IsNotClosedException, DoesNotExistException {

        receipt.printReceipt();
        assertEquals( 0 , new BigDecimal("70180").compareTo( printer.getTotal() ));

    }

}
