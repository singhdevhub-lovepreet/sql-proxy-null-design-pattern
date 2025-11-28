package sql.http;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CustomHttpClientBuilder {

    private CustomHttpClient httpClient = null;


    private CustomHttpClient getInstance(){
        if(Objects.isNull(httpClient)){
            httpClient = new CustomHttpClient();
        }
        return httpClient;
    }

    public static CustomHttpClientBuilder getBuilder(){
        return new CustomHttpClientBuilder();
    }

    public CustomHttpClientBuilder url(String url){
        getInstance().setUrl(url);
        return this;
    }

    public CustomHttpClientBuilder method(CustomHttpMethod method){
        getInstance().setMethod(method);
        return this;
    }

    public CustomHttpClientBuilder headers(Map<String, String> headers){
        getInstance().setHeaders(headers);
        return this;
    }

    public CustomHttpClient build(){
        return getInstance();
    }

    // CustomHttpClientBuilder
    // .getBuilder()
    // .url()
    // .method()
    // .headers().build();

}
