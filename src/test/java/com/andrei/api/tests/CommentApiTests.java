package com.andrei.api.tests;

import com.andrei.api.core.BaseApiTest;
import com.andrei.api.domain.Comment;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class CommentApiTests extends BaseApiTest {

    @Test
    void getCommentsByPostIdShouldReturnComments() {
        List<Comment> comments = given()
                .queryParam("postId", 1)
                .when()
                .get("/comments")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getList("", Comment.class);

        assertFalse(comments.isEmpty());

        for (Comment comment : comments) {
            assertEquals(1, comment.getPostId());
            assertTrue(comment.getId() > 0);
            assertNotNull(comment.getEmail());
            assertFalse(comment.getEmail().isBlank());
            assertNotNull(comment.getBody());
            assertFalse(comment.getBody().isBlank());
        }
    }

    @Test
    void getCommentsByInvalidPostIdShouldReturnEmptyList() {
        List<Comment> comments = given()
                .queryParam("postId", 999999)
                .when()
                .get("/comments")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getList("", Comment.class);

        assertTrue(comments.isEmpty());
    }
}