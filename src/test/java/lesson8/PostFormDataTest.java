package lesson8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.config.RestAssuredConfig.config;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static org.hamcrest.Matchers.*;

public class PostFormDataTest {

    @Test
    void postFormDataTest() {
        given()
                .config(config().encoderConfig(encoderConfig()
                        .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                .baseUri("https://postman-echo.com")
                .header("Accept-Encoding", "gzip, br")
                .header("Cache-Control", "no-cache")
                .header("Accept", "*/*")
                .contentType("application/x-www-form-urlencoded")
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("args", anEmptyMap())
                .body("data", equalTo(""))
                .body("files", anEmptyMap())
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.cache-control", equalTo("no-cache"))
                .body("headers.content-length", equalTo("19"))
                .body("headers.content-type", equalTo("application/x-www-form-urlencoded"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", instanceOf(String.class))
                .body("headers.user-agent", not(emptyString()))
                .body("json.foo1", equalTo("bar1"))
                .body("json.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/post"));
    }
}