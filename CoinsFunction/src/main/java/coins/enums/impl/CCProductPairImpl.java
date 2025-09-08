package coins.enums.impl;

import coins.enums.ProductPair;

public enum CCProductPairImpl implements ProductPair {
    BTCJPY("btc_jpy")
    , ETHJPY("eth_jpy");
    private String pair;
    CCProductPairImpl(String pair) {
        this.pair = pair;
    }
    @Override
    public String getPair() {
        return this.pair;
    }
}
