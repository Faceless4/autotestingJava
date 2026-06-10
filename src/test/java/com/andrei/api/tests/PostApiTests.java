package com.andrei.api.tests;

import com.andrei.api.core.BaseApiTest;
import com.andrei.api.domain.Post;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;
import static org.hamcrest.Matchers.lessThan;

public class PostApiTests extends BaseApiTest {

    @Test
    void getPostByIdShouldReturnPost() {
        Post post = given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .extract()
                .as(Post.class);

        assertEquals(1, post.getId());
        assertEquals(1, post.getUserId());
        assertNotNull(post.getTitle());
        assertFalse(post.getTitle().isBlank());
        assertNotNull(post.getBody());
        assertFalse(post.getBody().isBlank());
    }

    @Test
    void getPostByInvalidIdShouldReturnNotFound() {
        given()
                .when()
                .get("/posts/999999")
                .then()
                .statusCode(404)
                .body(equalTo("{}"));
    }
    @Test
    void getPostShouldContainJsonContentType() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .contentType("application/json; charset=utf-8");
    }
    @Test
    void responseTimeShouldBeLessThanThreeSeconds() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .time(lessThan(3000L));
    }
}