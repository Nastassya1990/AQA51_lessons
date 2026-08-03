import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostmanEchoTest {
    @Test
    void getTest() {

        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("https://postman-echo.com/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"));
    }

    @Test
    void postTest() {

        given()
                .contentType("application/json")
                .body("""
                    {
                        "name": "Nastassia",
                        "course": "AQA"
                    }
                    """)

                .when()
                .post("https://postman-echo.com/post")

                .then()
                .statusCode(200)
                .body("json.name", equalTo("Nastassia"))
                .body("json.course", equalTo("AQA"));
    }
    @Test
    void putTest() {

        given()
                .contentType("application/json")
                .body("""
                    {
                        "name": "Updated user"
                    }
                    """)

                .when()
                .put("https://postman-echo.com/put")

                .then()
                .statusCode(200)
                .body("json.name", equalTo("Updated user"));
    }
    @Test
    void patchTest() {

        given()
                .contentType("application/json")
                .body("""
                    {
                        "name": "Nastassia"
                    }
                    """)

                .when()
                .patch("https://postman-echo.com/patch")

                .then()
                .statusCode(200)
                .body("json.name", equalTo("Nastassia"));
    }
    @Test
    void deleteTest() {

        given()

                .when()
                .delete("https://postman-echo.com/delete")

                .then()
                .statusCode(200);
    }
}
