package Odevler;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static org.testng.Assert.*;

public class Odevler_Odev18_Petstore_RestAssured_Test {

    private long petId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io";
        RestAssured.basePath = "/v2";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        petId = System.currentTimeMillis();
    }

    @Test
    public void pet_CRUD_Test() {

        String createBody = """
                {
                  "id": %d,
                  "category": { "id": 1, "name": "dogs" },
                  "name": "NehirDog",
                  "photoUrls": ["https://example.com/photo1.jpg"],
                  "tags": [{ "id": 10, "name": "cute" }],
                  "status": "available"
                }
                """.formatted(petId);

        Response createResponse =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(createBody)
                        .when()
                        .post("/pet")
                        .then()
                        .statusCode(200)
                        .extract().response();

        Long createdId = createResponse.path("id");
        assertNotNull(createdId);
        assertEquals(createdId.longValue(), petId);
        assertEquals(createResponse.path("name"), "NehirDog");
        assertEquals(createResponse.path("status"), "available");


        Response getResponse =
                given()
                        .accept(ContentType.JSON)
                        .pathParam("petId", petId)
                        .when()
                        .get("/pet/{petId}")
                        .then()
                        .statusCode(200)
                        .extract().response();

        assertEquals(getResponse.path("name"), "NehirDog");


        String updateBody = """
                {
                  "id": %d,
                  "category": { "id": 1, "name": "dogs" },
                  "name": "NehirDogUpdated",
                  "photoUrls": ["https://example.com/photo1.jpg"],
                  "tags": [{ "id": 10, "name": "cute" }],
                  "status": "sold"
                }
                """.formatted(petId);

        Response updateResponse =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(updateBody)
                        .when()
                        .put("/pet")
                        .then()
                        .statusCode(200)
                        .extract().response();

        assertEquals(updateResponse.path("name"), "NehirDogUpdated");
        assertEquals(updateResponse.path("status"), "sold");

        given()
                .accept(ContentType.JSON)
                .pathParam("petId", petId)
                .when()
                .delete("/pet/{petId}")
                .then()
                .statusCode(anyOf(is(200), is(404)));
    }
}
