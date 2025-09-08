package coins.beans.impl;

import coins.beans.OrderParams;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;

/**
 * たとえば、10 BTC を 30000 JPY/BTC で買いたい場合は、以下のように指定します。
 * rate: 30000, amount: 10, order_type: "buy", pair: "btc_jpy"
 *
 * PARAMETERS
 * *pair
 *      取引ペア。現在は btc_jpy, eth_jpy
 *      order_type は全部で4つあります。
 *      "buy"           指値注文 現物取引 買い
 *      "sell"          指値注文 現物取引 売り
 *      "market_buy"    成行注文 現物取引 買い
 *      "market_sell"   成行注文 現物取引 売り
 *
 * *order_type
 *      注文方法
 * rate
 *      注文のレート。（例）28000
 * amount
 *      注文での量。（例）0.1
 * market_buy_amount
 *      成行買で利用する日本円の金額。（例）10000
 * stop_loss_rate
 *      逆指値レート ( 逆指値とは？ )
 * time_in_force
 *      注文有効期間(optional)。"good_til_cancelled"(キャンセルされるまで有効。デフォルト)
 *      あるいは "post_only"( postonlyとは？ )が指定できます。
 *
 * e.g. CCOrderParamsImpl(rate=0.0, market_buy_amount=10000.0, amount=0.0, order_type=market_buy, pair=btc_jpy, timeInForce=null)
 * e.g. CCOrderParamsImpl(rate=10000000, market_buy_amount=10000, amount=0.001, order_type=market_buy, pair=btc_jpy, timeInForce=null)
 */
@Data
@Builder
public class CCOrderParamsImpl implements OrderParams {
    private int rate;                // 指値価格 LIMITED PRICE
    private int market_buy_amount;   // 成行数量 JPY AMOUNT TO BUY BT MARKET PRICE
    private double amount;
    @SerializedName("order_type")
    private String order_type;
    @SerializedName("pair")
    private String pair;
    @SerializedName("time_in_force")
    private String timeInForce;

}
