package receiptprintable;

import java.math.BigDecimal;

public class ProductDTO {

    private String productID;
    private String description;
    private BigDecimal price;

    public ProductDTO(String productID, String description, BigDecimal price){

        this.productID = productID;
        this.description = description;
        this.price = price;

    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getProductID() {
        return productID;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }
}
