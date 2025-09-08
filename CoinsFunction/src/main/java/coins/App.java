package coins;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import coins.beans.impl.CCOrderParamsImpl;
import coins.beans.impl.CCOrderResImpl;
import coins.beans.impl.CCTickerResImpl;
import coins.clients.APIClient;
import coins.clients.impl.CCClientImpl;
import coins.enums.OrderType;
import coins.enums.ProductPair;
import coins.enums.impl.CCOrderTypeImpl;
import coins.enums.impl.CCProductPairImpl;
import coins.utils.CalcUtil;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.google.gson.Gson;

/**
 * Handler for requests to Lambda function.
 */
public class App implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    public APIGatewayProxyResponseEvent handleRequest(final APIGatewayProxyRequestEvent input, final Context context) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("X-Custom-Header", "application/json");

        APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent()
                .withHeaders(headers);
        try {
            // BID PRICE
            int bidPrice = getBidPrice(CCProductPairImpl.BTCJPY);

            // ORDER PARAM
            ProductPair productPair = CCProductPairImpl.BTCJPY;
            OrderType orderType = CCOrderTypeImpl.BUY;
            double buyAmount = 0.001;

            // BUY STRATEGY to buy 15% discounted price
            int bidStrategy = 15;
            int strategicBidPrice = CalcUtil.getStrategicBidPrice(bidPrice, bidStrategy);

            // LOG
            System.out.println("bid price=" + bidPrice);
            System.out.println("buy price=" + strategicBidPrice);
            System.out.println("buy amount=" + buyAmount);

            // 指値 ORDER
            CCOrderParamsImpl orderParams = CCOrderParamsImpl.builder()
                .pair(productPair.getPair())
                .order_type(orderType.getOrderType())
                .rate(strategicBidPrice)
                .amount(buyAmount)
                .build();

            // EXECUTE
            APIClient<CCTickerResImpl, CCOrderParamsImpl, CCOrderResImpl> client = new CCClientImpl();
            var orderRes = client.placeOrder(orderParams);

            String output = String.format("{ \"results\": \"success=%s|order_id=%s\" }", orderRes.isSuccess(), orderRes.getId());
            return response
                    .withStatusCode(200)
                    .withBody(output);

        } catch (Exception e) {
            return response
                    .withBody("{}")
                    .withStatusCode(500);
        }
    }

    private int getBidPrice(ProductPair code) {
        // TICKER
        APIClient<CCTickerResImpl, CCOrderParamsImpl, CCOrderResImpl> client = new CCClientImpl();
        final String res = client.getTicker(CCProductPairImpl.BTCJPY);
//        String output = String.format("{ \"message\": \"%s\" }", res);
//        System.out.println(output);

        // JSON TO OBJECT
        Gson gson = new Gson();
        var tickerRes = gson.fromJson(res, CCTickerResImpl.class);
//        System.out.println("bid=" + tickerRes.getBid());
        return tickerRes.getBid();
    }

    private String orderMarket() {
        // 成行
//            int MARKET_BUY_JPY_AMOUNT = 17000;
//            CCOrderParamsImpl marketOrder = CCOrderParamsImpl.builder()
//                .order_type(CCOrderTypeImpl.MARKET_BUY.getOrderType())
//                .pair(productPair.getPair())
//                .market_buy_amount(MARKET_BUY_JPY_AMOUNT)
//                .rate(strategicBidPrice)
//                .build();
//            System.out.println(marketOrder);
//            var res = client.placeOrder(marketOrder);
//
//            StringBuilder sb = new StringBuilder();
//            sb.append(output);
//            sb.append("id=" + res.getId());
        return null;
    }

    private String getPageContents(String address) throws IOException{
        URL url = new URL(address);
        try(BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()))) {
            return br.lines().collect(Collectors.joining(System.lineSeparator()));
        }
    }
}
