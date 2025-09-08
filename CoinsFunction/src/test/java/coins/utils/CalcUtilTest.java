package coins.utils;

import static org.junit.jupiter.api.Assertions.*;

public class CalcUtilTest {
    public void run() {
        test_getStrategicBidPrice();
    }
    public void test_getStrategicBidPrice() {
        double res = CalcUtil.getStrategicBidPrice(100, 15);
        System.out.println("res=" + res);
        assertEquals(res, 85);
    }
}