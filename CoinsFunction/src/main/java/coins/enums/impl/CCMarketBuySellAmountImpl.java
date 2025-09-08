package coins.enums.impl;

import coins.enums.MarketBuySellAmount;

public enum CCMarketBuySellAmountImpl implements MarketBuySellAmount {
    MARKET_BUY_JPY_AMT("market_buy_amount")
    , MARKET_SELL_JPY_AMT("market_sell_amount");
    private String market_buy_sell_jpy_amount;
    CCMarketBuySellAmountImpl(String market_buy_sell_jpy_amount) {
        this.market_buy_sell_jpy_amount = market_buy_sell_jpy_amount;
    }
    @Override
    public String getMarketBuySellAmount() {
        return market_buy_sell_jpy_amount;
    }
}
