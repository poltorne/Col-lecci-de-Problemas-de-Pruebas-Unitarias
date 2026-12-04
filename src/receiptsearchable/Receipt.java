package receiptsearchable;

import java.math.BigDecimal;

public class Receipt {

    private ProductsDB db;
    private BigDecimal total;
    private boolean closed;

    public Receipt(ProductsDB db){
        this.db = db;
        total = BigDecimal.ZERO;
        closed = false;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException
    {
        if (closed) throw new IsClosedException("El Receipt esta cerrado");

        BigDecimal price = db.getPrice(productID);
        //sin acabar

    }

    public void addTaxes(BigDecimal percent) throws IsClosedException
    {

    }

    public BigDecimal getTotal()
    {

    }

}
