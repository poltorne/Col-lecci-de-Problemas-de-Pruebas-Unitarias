package receiptsearchable;

import java.math.BigDecimal;

public interface ProductsDB {

    BigDecimal getPrice(String productId) throws DoesNotExistException;

}
