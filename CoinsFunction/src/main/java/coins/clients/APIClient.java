package coins.clients;

import coins.enums.ProductPair;

public interface APIClient<T, P, R> {
    public String getTicker(ProductPair code);
    public R placeOrder(P p);
}
