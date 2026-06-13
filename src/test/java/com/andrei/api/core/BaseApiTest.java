package com.andrei.api.core;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

import static com.andrei.api.core.ApiConstants.BASE_URI;

public class BaseApiTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = BASE_URI;
    }
}