package coins.utils;

import lombok.Builder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

/**
 * Perform send http request
 */
public class HttpUtils {
    private boolean isTestMode = false;
    public HttpUtils(boolean isTestMode) {
        this.isTestMode = isTestMode;
    }
    public String doHttpRequest(HttpRequestParams queryParams) {

        HttpClient client = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .build();

        // BUILD HTTP REQUEST
        HttpRequest req;
        if (queryParams.getMethod().equals("GET")) {
            req = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(queryParams.getUrl() + queryParams.getGETMethodParams()))
                .build();
        } else {
            // BUILDER
            var builder= HttpRequest.newBuilder();
            // BUILD HEADER
            Map<String,String> header = queryParams.getHeader();
            header.forEach((k,v) -> {
                builder.setHeader(k,v);
            });
            // BUILD BODY
            var body = queryParams.getBody();
            var bodyPublisher = HttpRequest.BodyPublishers.ofString(body);
            req = builder
                .uri(URI.create(queryParams.getUrl()))
                .POST(bodyPublisher)
                .build();
        }

        // SEND HTTP REQUEST
        try {
            if (! isTestMode) {
                HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
                return res.body();
            } else {
                System.out.println(queryParams.getHeader());
                System.out.println(queryParams.getBody());
                String res = "{\"out\": \"TEST\"}";
                System.out.println(res);
                return res;
            }

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }

    }
}
