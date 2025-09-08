package coins.utils;

import com.amazonaws.services.simplesystemsmanagement.AWSSimpleSystemsManagementClientBuilder;
import com.amazonaws.services.simplesystemsmanagement.model.GetParameterRequest;
import lombok.Getter;

@Getter
public class AWSUtils {
    private static final String apiKeyName = "coincheck_apikey";
    private static final String apiSecretName = "coincheck_apisecret";
    private String apiKey;
    private String apiSecret;

    public AWSUtils(boolean isTestMode) {
        if (isTestMode) {
            this.apiKey = "test_key";
            this.apiSecret = "test_secret";

        } else {
            var ssmclient = AWSSimpleSystemsManagementClientBuilder.defaultClient();

            var apiKeyReq = new GetParameterRequest().withName(apiKeyName).withWithDecryption(true);
            var apiSecretReq = new GetParameterRequest().withName(apiSecretName).withWithDecryption(true);

            var apiKeyParam = ssmclient.getParameter(apiKeyReq);
            var apiSecretParam = ssmclient.getParameter(apiSecretReq);

            this.apiKey = apiKeyParam.getParameter().getValue();
            this.apiSecret = apiSecretParam.getParameter().getValue();
        }
    }
}
