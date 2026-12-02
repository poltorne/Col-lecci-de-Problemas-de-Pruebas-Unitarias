package task;

import java.math.BigDecimal;

public class Simple implements Task {

    private BigDecimal Euros;
    private int Days;

    public Simple(BigDecimal euros, int days){
        Euros = euros;
        Days = days;
    }
    public BigDecimal costInEuros(){
        return Euros;
    }
    public int durationInDays(){
        return Days;
    }
}
