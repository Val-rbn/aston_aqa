package lesson8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.config.RestAssuredConfig.config;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static org.hamcrest.Matchers.*;

public class DeleteRequestTest {

    @Test
    void deleteRequestTest() {
        given()
                .config(config().encoderConfig(encoderConfig()
                        .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                .baseUri("https://postman-echo.com")
                .header("Accept-Encoding", "gzip, br")
                .header("Cache-Control", "no-cache")
                .header("Accept", "*/*")
                .contentType("text/plain")
                .body("This is expected to be sent back as part of response body.")
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("args", anEmptyMap())
                .body("data", equalTo("This is expected to be sent back as part of response body."))
                .body("files", anEmptyMap())
                .body("form", anEmptyMap())
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.accept-encoding", equalTo("gzip, br"))
                .body("headers.cache-control", equalTo("no-cache"))
                .body("headers.content-length", equalTo("58"))
                .body("headers.content-type", equalTo("text/plain"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.user-agent", instanceOf(String.class))
                .body("headers.user-agent", not(emptyString()))
                .body("json", nullValue())
                .body("url", equalTo("https://postman-echo.com/delete"));
    }
}