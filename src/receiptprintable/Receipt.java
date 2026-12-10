package receiptprintable;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private BigDecimal total;
    private boolean closed;
    private ProductsDB productsDB;
    private ReceiptPrinter printer;
    private List<ProductDTO> products;
    private List<Integer> quantities;
    private BigDecimal taxes;

    public Receipt(ProductsDB productsDB, ReceiptPrinter printer){
        total = BigDecimal.ZERO;
        closed = false;
        this.productsDB = productsDB;
        this.printer = printer;
        products = new ArrayList<>();
        quantities = new ArrayList<>();
        taxes = BigDecimal.ZERO;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException{

        if (closed) throw new IsClosedException("El rebut està tancat");

        ProductDTO product = productsDB.getProduct(productID);

        BigDecimal numUnitsB = BigDecimal.valueOf(numUnits);
        BigDecimal productPrice = product.getPrice();
        total = total.add( productPrice.multiply(numUnitsB) );

        products.add(product);
        quantities.add(numUnits);

    }

    public void addTaxes(BigDecimal percent) throws IsClosedException{

        if (closed) throw new IsClosedException("El rebut està tancat");

        taxes = total.multiply(  percent.divide(BigDecimal.valueOf(100))  );
        total = total.add(taxes);

        closed = true;
    }

    public void printReceipt() throws DoesNotExistException, IsNotClosedException{

        if (!closed) throw new IsNotClosedException("El rebut no està tancat");

        printer.init();

        for ( int i = 0; i < products.size(); i++){
            printer.addProduct(
                    products.get(i).getDescription(),
                    quantities.get(i),
                    products.get(i).getPrice()
            );
        }

        printer.addTaxes(taxes);
        printer.print(total);

    }

}
