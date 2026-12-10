package receiptprintable;

import receiptsearchable.DoesNotExistException;
import receiptsearchable.IsClosedException;
import receiptsearchable.ProductsDB;

import java.math.BigDecimal;

import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;

public class Receipt {

    //DECLARAR ATRIBUTS
    private BigDecimal total;
    private boolean closed;
    private receiptsearchable.ProductsDB productsDB;

    //CONSTRUCTOR
    public Receipt(ProductsDB productsDB) {
        // Inicialitzar total
        total = BigDecimal.ZERO;
        // Inicialitzar closed
        closed = FALSE;
        // Assignar productsDB
        this.productsDB = productsDB;
    }

    public void addLine(String productID, int numUnits) throws receiptsearchable.IsClosedException, DoesNotExistException {
        //DECLAREM EXCEPCIONS
        if (closed) throw new receiptsearchable.IsClosedException("El rebut está tancat");

        BigDecimal productPrice = productsDB.getPrice(productID);
        BigDecimal toAdd =BigDecimal.valueOf(numUnits).multiply(productPrice);
        //BigDecimal és immutable i per tant hem de reassignar el valor
        total = total.add(toAdd);
    }

    public void addTaxes(BigDecimal percent) throws receiptsearchable.IsClosedException {
        //DECLAREM EXCEPCIONS
        if (closed) throw new IsClosedException("El rebut está tancat");

        BigDecimal toAdd = percent.multiply(total).divide(BigDecimal.valueOf(100));
        total = total.add(toAdd);
        closed = TRUE;
    }

    public BigDecimal getTotal(){
        return total;
    }
}
