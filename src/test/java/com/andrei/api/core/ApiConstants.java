package com.andrei.api.core;

public final class ApiConstants {

    public static final String BASE_URI = "https://jsonplaceholder.typicode.com";

    public static final String POSTS_ENDPOINT = "/posts";
    public static final String COMMENTS_ENDPOINT = "/comments";

    public static final String POST_ID_QUERY_PARAM = "postId";
    public static final String ROOT_JSON_PATH = "";

    public static final int OK_STATUS_CODE = 200;
    public static final int NOT_FOUND_STATUS_CODE = 404;

    public static final int VALID_POST_ID = 1;
    public static final int INVALID_POST_ID = 999999;

    public static final long MAX_RESPONSE_TIME_MS = 3000L;

    private ApiConstants() {
    }
}