package com.rest;

import com.rest.pojo.simple.SimplePojo;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeTest;
import tools.jackson.databind.ObjectMapper;
import utils.ConfigLoader;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;

public class SimplePojoTest {
    @BeforeTest
    public void beforeClass(){

        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder().
                setBaseUri(ConfigLoader.getBaseUri2()).
                //setBaseUri(ConfigLoader.getBaseUri2()).
                        addHeader("x-api-key", ConfigLoader.getApiKey()).

                //setConfig(config.encoderConfig(EncoderConfig.encoderConfig().
                //appendDefaultContentCharsetToContentTypeIfUndefined(false))).
                        setContentType(ContentType.JSON)
                .log(LogDetail.ALL);
        RestAssured.requestSpecification = requestSpecBuilder.build();

        ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder().
                expectStatusCode(200).
                expectContentType(ContentType.JSON).
                log(LogDetail.ALL);
        RestAssured.responseSpecification = responseSpecBuilder.build();

    }


    @org.testng.annotations.Test
    public void simple_pojo_test(){
        SimplePojo simplePojo = new SimplePojo("value1", "value2");

        given().
                body(simplePojo).
        when().
                post("/postSimpleJson").
        then().
                assertThat().
                body("key1",equalTo("value1"),
                        "key2", equalTo("value2"));

    }

    @org.testng.annotations.Test
    public void simple_pojo_test_using_getter_setter_compare_serial_deserialize_data(){
        SimplePojo simplePojo = new SimplePojo("value1", "value2");

        SimplePojo deserializePojo = given().
                body(simplePojo).
        when().
                post("/postSimpleJson").
        then().
                extract().
                response().as(SimplePojo.class);

        ObjectMapper objectMapper = new ObjectMapper();
        String deserializePojoStr = objectMapper.writeValueAsString(deserializePojo);

        String simplePojoStr = objectMapper.writeValueAsString(simplePojo);
        assertThat(objectMapper.readTree(deserializePojoStr), equalTo(objectMapper.readTree(simplePojoStr)));


    }


}
