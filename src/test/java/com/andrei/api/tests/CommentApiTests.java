package com.andrei.api.tests;

import com.andrei.api.core.BaseApiTest;
import com.andrei.api.domain.Comment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import java.util.List;

import static com.andrei.api.core.ApiConstants.*;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class CommentApiTests extends BaseApiTest {
    private static final Logger logger = LogManager.getLogger(CommentApiTests.class);

    @Test
    void getCommentsByPostIdShouldReturnComments() {
        logger.info("Sending GET request to {} with {}={}",
                COMMENTS_ENDPOINT, POST_ID_QUERY_PARAM, VALID_POST_ID);
        List<Comment> comments = given()
                .queryParam(POST_ID_QUERY_PARAM, VALID_POST_ID)
                .when()
                .get(COMMENTS_ENDPOINT)
                .then()
                .statusCode(OK_STATUS_CODE)
                .extract()
                .jsonPath()
                .getList(ROOT_JSON_PATH, Comment.class);
        logger.info("Received {} comments for postId={}", comments.size(), VALID_POST_ID);
        assertFalse(comments.isEmpty());
        for (Comment comment : comments) {
            assertEquals(VALID_POST_ID, comment.getPostId());
            assertTrue(comment.getId() > 0);
            assertNotNull(comment.getEmail());
            assertFalse(comment.getEmail().isBlank());
            assertNotNull(comment.getBody());
            assertFalse(comment.getBody().isBlank());
        }
    }

    @Test
    void getCommentsByInvalidPostIdShouldReturnEmptyList() {
        logger.info("Sending GET request to {} with invalid {}={}",
                COMMENTS_ENDPOINT, POST_ID_QUERY_PARAM, INVALID_POST_ID);
        List<Comment> comments = given()
                .queryParam(POST_ID_QUERY_PARAM, INVALID_POST_ID)
                .when()
                .get(COMMENTS_ENDPOINT)
                .then()
                .statusCode(OK_STATUS_CODE)
                .extract()
                .jsonPath()
                .getList(ROOT_JSON_PATH, Comment.class);
        logger.info("Received {} comments for invalid postId={}",
                comments.size(), INVALID_POST_ID);
        assertTrue(comments.isEmpty());
    }
}