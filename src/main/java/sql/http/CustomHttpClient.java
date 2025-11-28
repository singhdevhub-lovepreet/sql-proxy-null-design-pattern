package sql.http;

import java.util.HashMap;
import java.util.Map;

public class CustomHttpClient {

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public CustomHttpMethod getMethod() {
        return method;
    }

    public void setMethod(CustomHttpMethod method) {
        this.method = method;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    private String url;
    private CustomHttpMethod method = CustomHttpMethod.GET;
    private Map<String, String> headers = new HashMap<>();
    private String body;

}
