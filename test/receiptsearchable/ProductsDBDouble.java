package receiptsearchable;

import java.math.BigDecimal;

public class ProductsDBDouble implements ProductsDB{
    @Override
    public BigDecimal getPrice(String productID) throws DoesNotExistException{
        //EXCEPCIONS
        if (productID == null) throw new DoesNotExistException("El producte que has introduit no existeix");

        if ("P001".equals(productID)){
            return new BigDecimal("10");
        }else if ("P002".equals(productID)){
            return new BigDecimal("5");
        }else if ("P003".equals(productID)) {
            return new BigDecimal("20");
        }else {
        throw new DoesNotExistException("El producte no existeix");}
    }
}