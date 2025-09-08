package coins.utils;

import java.math.BigDecimal;

public class CalcUtil {
    public static int getStrategicBidPrice(int bidPrice, int discount) {
        BigDecimal rate = BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100));
        BigDecimal res = BigDecimal.valueOf(bidPrice).multiply(BigDecimal.valueOf(1).subtract(rate));
        return res.intValue();
    }
}
