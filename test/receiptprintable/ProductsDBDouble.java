package receiptprintable;

import java.math.BigDecimal;

public class ProductsDBDouble implements ProductsDB{

    @Override
    public ProductDTO getProduct(String productID) throws DoesNotExistException{

        if("P001".equals(productID)){
            return new ProductDTO("P001", "Seat Ibiza", new BigDecimal(18000));
        }else if("P002".equals(productID)){
            return new ProductDTO("P002", "Renault Clio", new BigDecimal(22000));
        }else if("P003".equals(productID)){
            return new ProductDTO("P003", "Skoda Octavia", new BigDecimal(30000));
        } else {

            throw new DoesNotExistException("Producte amb id: " + productID + "no existeix.");

        }



    }

}
