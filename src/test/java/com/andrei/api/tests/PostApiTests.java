package com.andrei.api.tests;

import com.andrei.api.core.BaseApiTest;
import com.andrei.api.domain.Post;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;

import static com.andrei.api.core.ApiConstants.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.junit.jupiter.api.Assertions.*;

public class PostApiTests extends BaseApiTest {

    private static final Logger logger = LogManager.getLogger(PostApiTests.class);

    @Test
    void getPostByIdShouldReturnPost() {
        logger.info("Sending GET request to {}/{}", POSTS_ENDPOINT, VALID_POST_ID);

        Post post = given()
                .when()
                .get(POSTS_ENDPOINT + "/" + VALID_POST_ID)
                .then()
                .statusCode(OK_STATUS_CODE)
                .extract()
                .as(Post.class);

        logger.info("Received post id={}, userId={}",
                post.getId(), post.getUserId());

        assertEquals(VALID_POST_ID, post.getId());
        assertEquals(VALID_POST_ID, post.getUserId());
        assertNotNull(post.getTitle());
        assertFalse(post.getTitle().isBlank());
        assertNotNull(post.getBody());
        assertFalse(post.getBody().isBlank());

        logger.info("Post validation completed successfully");
    }

    @Test
    void getPostByInvalidIdShouldReturnNotFound() {
        logger.info("Sending GET request to invalid post id={}",
                INVALID_POST_ID);

        given()
                .when()
                .get(POSTS_ENDPOINT + "/" + INVALID_POST_ID)
                .then()
                .statusCode(NOT_FOUND_STATUS_CODE)
                .body(equalTo("{}"));

        logger.info("404 response validated successfully");
    }

    @Test
    void getPostShouldContainJsonContentType() {
        logger.info("Checking content type for post {}",
                VALID_POST_ID);

        given()
                .when()
                .get(POSTS_ENDPOINT + "/" + VALID_POST_ID)
                .then()
                .statusCode(OK_STATUS_CODE)
                .contentType("application/json; charset=utf-8");

        logger.info("Content type validated successfully");
    }

    @Test
    void responseTimeShouldBeLessThanThreeSeconds() {
        logger.info("Checking response time for post {}",
                VALID_POST_ID);

        given()
                .when()
                .get(POSTS_ENDPOINT + "/" + VALID_POST_ID)
                .then()
                .statusCode(OK_STATUS_CODE)
                .time(lessThan(MAX_RESPONSE_TIME_MS));

        logger.info("Response time validation completed successfully");
    }
}