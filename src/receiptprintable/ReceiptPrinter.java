package receiptprintable;

import receiptsearchable.Receipt;

import java.math.BigDecimal;

import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;

public class ReceiptPrinter {

    //DECLARAR ATRIBUTS
    private BigDecimal total;
    private boolean closed;
    private ProductsDB productsDB;
    private String cabecera;
    private String taxes;

    private final StringBuilder output = new StringBuilder();

    public void init(){
        output.append("Acne S.A" + System.lineSeparator());
    }

    public void addProduct(String description, int quantity, BigDecimal price){
        output.append(String.format(
                "%s\t%d\t%s%n",
                description,
                quantity,
                price
        ));
    }

    public void addTaxes(BigDecimal taxes) throws DoesNotExistException, IsClosedException{
        output.append("TAXES");
        output.append(System.lineSeparator());
        output.append(taxes.toString());
        output.append(System.lineSeparator());
    }
    public void print(BigDecimal total){
        output.append("TOTAL:");
        output.append(System.lineSeparator());
        output.append(total.toString());
    }

    public String getOutput(){
        return output.toString();
    }
}
