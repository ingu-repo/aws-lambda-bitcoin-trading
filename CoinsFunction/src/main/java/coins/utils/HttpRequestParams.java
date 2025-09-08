package coins.utils;

import lombok.Data;

import java.util.Map;

/**
 * HTTP request parameters
 */
@Data
public class HttpRequestParams {
    private String method;
    private String url;
    private Map<String,String> header;
    private Map<String,String> queryParams;
    private String body;

    public HttpRequestParams(String method, String url, Map<String,String> header, Map<String,String> queryParams, String body) {
        this.method = method;
        this.url = url;
        this.header = header;
        this.queryParams = queryParams;
        this.body = body;
    }

    public String getGETMethodParams() {
        if (this.method.equals("POST")) return "";

        StringBuilder sb = new StringBuilder();
        boolean isFirst = true;
        for (Map.Entry<String,String> entry : this.queryParams.entrySet()) {
            if (isFirst) {
                sb.append("?");
                isFirst = false;
            } else {
                sb.append("&");
            }
            sb.append(entry.getKey() + "=" + entry.getValue());
        }
        return sb.toString();
    }
}
