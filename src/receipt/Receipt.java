package receipt;

import java.math.BigDecimal;

public class Receipt {

    private BigDecimal total;
    private boolean closed;

    public Receipt() {
        total = BigDecimal.ZERO;
        closed = false;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits)
            throws IsClosedException {

        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }

        BigDecimal lineTotal = pricePerUnit.multiply(
                BigDecimal.valueOf(numUnits));

        total = total.add(lineTotal);
    }

    public void addTaxes(BigDecimal percent)
            throws IsClosedException {

        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }

        BigDecimal taxes = total.multiply(percent)
                .divide(BigDecimal.valueOf(100));

        total = total.add(taxes);
        closed = true;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
