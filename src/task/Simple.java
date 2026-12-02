package task;

import java.math.BigDecimal;

public class Simple implements Task {

    private final BigDecimal euros;
    private final int days;

    public Simple(BigDecimal euros, int days) {
        if (euros == null || euros.compareTo(BigDecimal.ZERO) < 0 || days < 0) {
            throw new IllegalArgumentException("El coste y la duración no pueden ser negativos");
        }
        this.euros = euros;
        this.days = days;
    }

    @Override
    public BigDecimal costInEuros() {
        return euros;
    }

    @Override
    public int durationInDays() {
        return days;
    }
}