package sql;

import sql.attributes.RedColor;
import sql.http.CustomHttpClient;
import sql.http.CustomHttpClientBuilder;
import sql.http.CustomHttpMethod;
import sql.shape.Circle;
import sql.shape.Shape;

import java.util.Map;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
//        CustomHttpClient client = CustomHttpClientBuilder.getBuilder()
//                .url("http://www.google.com").method(CustomHttpMethod.GET).build();
//
//        CustomHttpClient client1 = CustomHttpClientBuilder.getBuilder()
//                .url("http://www.yahoo.com").method(CustomHttpMethod.POST)
//                .headers(Map.of("X-API-KEY", "abc")).build();
//
//        System.out.println(client == client1);
        Shape shape = new Circle(new RedColor());

    }
}
