package quarkus.app.controllers;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class FilmResourceTest {

    @Test
    void testGetFilmFound() {
        given()
            .when()
            .get("/film/1")
            .then()
            .statusCode(200)
            .body(not(emptyOrNullString()));
    }

    @Test
    void testGetFilmNotFound() {
        given()
            .when()
            .get("/film/30000")
            .then()
            .statusCode(200)
            .body(equalTo("No film was found!"));
    }

    @Test
    void testPaged() {
        given()
            .when()
            .get("/pagedFilms/1/100")
            .then()
            .statusCode(200)
            .body(not(emptyOrNullString()))
            .body(containsString("min"));
    }

    @Test
    void testPagedWithMinLength() {
        given()
            .when()
            .get("/pagedFilms/1/150")
            .then()
            .statusCode(200)
            .body(not(emptyOrNullString()));
    }

    @Test
    void testActors() {
        given()
            .when()
            .get("/actors/K/100")
            .then()
            .statusCode(200)
            .body(not(emptyOrNullString()))
            .body(containsString("min"));
    }

    @Test
    void testActorsWithValidData() {
        given()
            .when()
            .get("/actors/A/60")
            .then()
            .statusCode(200)
            .body(not(emptyOrNullString()));
    }

    @Test
    void testUpdate() {
        given()
            .when()
            .get("/update/180/5.99")
            .then()
            .statusCode(200)
            .body(not(emptyOrNullString()))
            .body(containsString("$5.99"));
    }

    @Test
    void testUpdateWithDifferentRate() {
        given()
            .when()
            .get("/update/170/3.99")
            .then()
            .statusCode(200)
            .body(not(emptyOrNullString()))
            .body(containsString("$3.99"));
    }
}
