package coins.enums.impl;

import coins.beans.impl.CCOrderParamsImpl;
import coins.enums.OrderType;

public enum CCOrderTypeImpl implements OrderType {
    BUY("buy")
    , SELL("sell")
    , MARKET_BUY("market_buy")
    , MARKET_SELL("market_sell");
    private String orderType;
    CCOrderTypeImpl(String orderType) {
        this.orderType = orderType;
    }
    @Override
    public String getOrderType() {
        return this.orderType;
    }
}
