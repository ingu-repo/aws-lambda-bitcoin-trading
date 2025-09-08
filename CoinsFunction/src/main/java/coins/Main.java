package coins;

import coins.beans.impl.CCOrderParamsImpl;
import coins.beans.impl.CCTickerResImpl;
import coins.clients.APIClient;
import coins.clients.impl.CCClientImpl;
import coins.enums.OrderType;
import coins.enums.ProductPair;
import coins.enums.impl.CCOrderTypeImpl;
import coins.enums.impl.CCProductPairImpl;
import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        APIClient client = new CCClientImpl(true);

        final String pageContents = client.getTicker(CCProductPairImpl.BTCJPY);
        String output = String.format("{ \"message\": \"%s\" }", pageContents);

        Gson gson = new Gson();
        var tickerRes = gson.fromJson(pageContents, CCTickerResImpl.class);

        System.out.println(output);
        System.out.println("ask=" + tickerRes.getAsk());

        // ORDER PARAM
        OrderType orderType = CCOrderTypeImpl.BUY;
        ProductPair productPair = CCProductPairImpl.BTCJPY;
        int buyPrice = 10000000;
        double buyAmount = 0.001;

        CCOrderParamsImpl orderParams = CCOrderParamsImpl.builder()
            .order_type(orderType.getOrderType())
            .pair(productPair.getPair())
            .rate(buyPrice)
            .amount(buyAmount)
            .build();

        var res = client.placeOrder(orderParams);

    }
}
