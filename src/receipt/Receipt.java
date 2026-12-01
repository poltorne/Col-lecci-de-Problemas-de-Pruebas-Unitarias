package receipt;
import java.math.BigDecimal;

public class Receipt {

    private BigDecimal total;
    private boolean closed;

    public Receipt (){
        total = BigDecimal.ZERO;
        closed = false;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {

        if(closed) throw new IsClosedException("Can't add line because ticket is closed");

        BigDecimal numUnitsB = BigDecimal.valueOf(numUnits);
        total = total.add(pricePerUnit.multiply(numUnitsB));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {

        if(closed) throw new IsClosedException("Can't add taxes because ticket is closed");

        percent = percent.divide(BigDecimal.valueOf(100));
        closed = true;
        BigDecimal totalTaxes = total.multiply(percent);
        total = total.add(totalTaxes);


    }

    public BigDecimal getTotal(){
        return total;
    }


}
