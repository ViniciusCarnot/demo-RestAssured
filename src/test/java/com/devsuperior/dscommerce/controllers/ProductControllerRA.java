package com.devsuperior.dscommerce.controllers;

import io.restassured.RestAssured;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class ProductControllerRA {

    private Long existingProductId, nonExistingProductId;

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "http://localhost:8081";
        RestAssured.port = 8081;
    }

    @Test
    public void findByIdShouldReturnProductDTOWhenProductIdExists() {
        existingProductId = 2L;


        RestAssured
                .given()
                .get("/products/{id}", existingProductId)
                .then()
                .statusCode(200)
                .body("id", is(2))
                .body("name", equalTo("Smart TV"))
                .body("imgUrl", equalTo("https://raw.githubusercontent.com/devsuperior/dscatalog-resources/master/backend/img/2-big.jpg"))
                .body("price", is(2190.0F));

    }

}
