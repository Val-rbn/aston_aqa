package lesson8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetRequestTest {

    @Test
    void getRequestTest() {
        given()
                .baseUri("https://postman-echo.com")
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .header("Accept-Encoding", "gzip, br")
                .header("Cache-Control", "no-cache")
                .header("Accept", "*/*")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.cache-control", equalTo("no-cache"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", instanceOf(String.class))
                .body("headers.user-agent", not(emptyString()))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"));
    }
}