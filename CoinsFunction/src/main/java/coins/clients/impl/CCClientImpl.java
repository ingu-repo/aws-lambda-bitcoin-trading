package coins.clients.impl;

import coins.beans.impl.CCOrderParamsImpl;
import coins.beans.impl.CCOrderResImpl;
import coins.beans.impl.CCTickerResImpl;
import coins.clients.APIClient;
import coins.enums.ProductPair;
import coins.utils.AWSUtils;
import coins.utils.HttpRequestParams;
import coins.utils.HttpUtils;
import com.google.gson.Gson;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class CCClientImpl implements APIClient<CCTickerResImpl, CCOrderParamsImpl, CCOrderResImpl> {
    private static final String ccEndpointUrl = "https://coincheck.com";
    private static final String ccTickerAPIUrl = "/api/ticker";
    private static final String ccOrderAPIUrl = "/api/exchange/orders";
    private String apiKey;
    private String apiSecret;
    private boolean isTestMode = false;

    public CCClientImpl() {
        this.isTestMode = false;
    }
    public CCClientImpl(boolean isTestMode) {
        this.isTestMode = isTestMode;
    }
    @Override
    public String getTicker(ProductPair code) {
        // queryParams
        Map<String,String> queryParams = new HashMap<>();
        queryParams.put("pair", code.getPair());
        HttpRequestParams params = new HttpRequestParams(
            "GET"
            , ccEndpointUrl + ccTickerAPIUrl
            , null
            , queryParams
            , null
        );

        // do request
        HttpUtils httpUtils = new HttpUtils(false);
        String res = httpUtils.doHttpRequest(params);
        return res;
    }

    @Override
    public CCOrderResImpl placeOrder(CCOrderParamsImpl orderParams) {
        // COIN CHECK ACCESS KEY STORED IN AWS PARAMETER STORE
        AWSUtils awsUtils = new AWSUtils(this.isTestMode);
        this.apiKey = awsUtils.getApiKey();
        this.apiSecret = awsUtils.getApiSecret();

        // ORDER API URL
        String orderURL = ccEndpointUrl + ccOrderAPIUrl;

        // REQUEST BODY
        String body = getPostBody(orderParams);
//        System.out.println(body);
//        if (1==1) return null;

        // HEADER WITH SIGNATURE
        Map<String,String> header = getHeader(orderURL, body);

        // HTTP REQUEST
        HttpRequestParams params = new HttpRequestParams(
            "POST"
            , orderURL
            , header
            , null
            , body
        );

        // SEND REQUEST
        HttpUtils httpUtils = new HttpUtils(this.isTestMode);
        String res = httpUtils.doHttpRequest(params);

        // SAVE JSON TO OBJECT
        Gson gson = new Gson();
        var orderRes = gson.fromJson(res, CCOrderResImpl.class);

        System.out.println(res);
        return orderRes;
    }
    private String getPostBody(CCOrderParamsImpl orderParams) {
        Gson gson = new Gson();
        String body = gson.toJson(orderParams);
        return body;
    }
    /**
     * 認証が必要なリクエストでは、以下の情報を HTTP Header に含めてリクエストする必要があります。
     *
     * ACCESS-KEYAPI    キー で作成したアクセスキー
     * ACCESS-NONCE     毎リクエストごとに増加する必要のある正の整数。
     * ACCESS-SIGNATURE
     *
     * SIGNATUREの作成
     * ACCESS-NONCE     通常はUNIXタイムスタンプ, リクエスト先URL, リクエストのボディ を全て文字列にし連結したものを、
     * HMAC-SHA256      hash形式でシークレットキーを使って署名した結果です。
     */
    private Map<String,String> getHeader(String path, String body) {
        long now = Instant.now().toEpochMilli();
        String timestamp = String.valueOf(now / 1000L);
        String text = timestamp + path + body;
        String sign = getSign(text);

        Map<String,String> header = new HashMap<>();
        header.put("ACCESS-KEY", this.apiKey);
        header.put("ACCESS-NONCE", timestamp);
        header.put("ACCESS-SIGNATURE", sign);
        header.put("Content-Type", "application/json");
        return header;
    }
    private String getSign(String text) {
        final String ALGO = "hmacSHA256";
        Mac mac = null;
        try {
            mac = Mac.getInstance(ALGO);
            mac.init(new SecretKeySpec(this.apiSecret.getBytes(), ALGO));
            byte[] hash = mac.doFinal(text.getBytes());

            /**
             * java byte is -128 to 127
             * in order to unsigned, 0xff(255) 論理積をする
             * %02x is for hexa decimal 16進数
             */
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b & 0xff));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            e.printStackTrace();
            return "error";
        }
    }


}
