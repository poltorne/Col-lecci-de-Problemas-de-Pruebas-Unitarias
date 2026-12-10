package receiptprintable;

import java.math.BigDecimal;


public class ReceiptPrinter {

    private final StringBuilder output = new StringBuilder();

    public void init(){
        output.append("Acme S.A.\n");
    }

    public void addProduct(String description, int quantity, BigDecimal price){
        output.append(String.format(
                "%s\t%d\t%s\n",
                description,
                quantity,
                price
        ));
    }

    public void addTaxes(BigDecimal taxes){
        output.append("TAXES");
        output.append("\t");
        output.append(taxes.toString());
        output.append("\n");
    }

    public void print(BigDecimal total){
        output.append("----------\n");
        output.append("TOTAL");
        output.append("\t");
        output.append(total.toString());

    }

    public String getOutput(){
        return output.toString();
    }
}
