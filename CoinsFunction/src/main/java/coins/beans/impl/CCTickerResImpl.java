package coins.beans.impl;

import coins.beans.TickerRes;
import lombok.Data;

@Data
public class CCTickerResImpl implements TickerRes {
    private int last;
    private int bid;
    private int ask;
    private int high;
    private int low;
    private double volume;
    private double timestamp;
}
