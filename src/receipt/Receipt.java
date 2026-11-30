package receipt;
import jdk.jshell.spi.ExecutionControl;
import java.math.BigDecimal;

public class Receipt {

    private BigDecimal total;
    private Boolean closed;

    public Receipt (){
        total = BigDecimal.ZERO;
        closed = false;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {

    }

    public void addTaxes(BigDecimal precent) throws IsClosedException {}

    public BigDecimal getTotal(){

    }


}
