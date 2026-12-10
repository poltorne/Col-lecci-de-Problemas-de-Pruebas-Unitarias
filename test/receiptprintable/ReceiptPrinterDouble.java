package receiptprintable;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ReceiptPrinterDouble extends ReceiptPrinter{

    private boolean initCalled;
    private List<String> descriptions;
    private List<Integer> quantities;
    private List<BigDecimal> prices;
    private BigDecimal taxes;
    private BigDecimal total;

    public ReceiptPrinterDouble(){
        initCalled = false;
        descriptions = new ArrayList<>();
        quantities = new ArrayList<>();
        prices = new ArrayList<>();
    }

    @Override
    public void addProduct(String description, int quantity, BigDecimal price){

        descriptions.add(description);
        quantities.add(quantity);
        prices.add(price);

    }

    @Override
    public void addTaxes(BigDecimal taxes){
        this.taxes = taxes;
    }

    @Override
    public void init(){
        initCalled = true;
    }

    @Override
    public void print(BigDecimal total){
        this.total = total;
    }

    public boolean isInitCalled() {
        return initCalled;
    }

    public List<String> getDescriptions() {
        return descriptions;
    }

    public List<Integer> getQuantities() {
        return quantities;
    }

    public List<BigDecimal> getPrices() {
        return prices;
    }

    public BigDecimal getTaxes() {
        return taxes;
    }

    public BigDecimal getTotal() {
        return total;
    }

}
