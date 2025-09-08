package coins.beans.impl;

import coins.beans.OrderRes;
import lombok.Data;

/**
 * RESPONSE ITEMS
 * {
 *   "success": true,
 *   "id": 12345,
 *   "rate": "30010.0",
 *   "amount": "1.3",
 *   "order_type": "sell",
 *   "time_in_force": "good_til_cancelled",
 *   "stop_loss_rate": null,
 *   "pair": "btc_jpy",
 *   "created_at": "2015-01-10T05:55:38.000Z"
 * }
 */
@Data
 public class CCOrderResImpl implements OrderRes {
    private boolean success;
    private String id;
    private double rate;
    private double amount;
    private String order_type;
    private String time_in_force;
    private String stop_loss_rate;
    private String pair;
    private String created_at;

}
