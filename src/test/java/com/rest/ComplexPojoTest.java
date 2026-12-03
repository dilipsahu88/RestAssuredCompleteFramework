package com.rest;

import com.rest.pojo.collection.*;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utils.ConfigLoader;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.*;

public class ComplexPojoTest {

    @BeforeTest
    public void beforeClass(){

        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder().
                setBaseUri(ConfigLoader.getBaseUri3()).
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

    @Test
    public void complex_pojo_create_collection(){

        ItemHeader header = new ItemHeader("Content-Type", "application/json");
        List<ItemHeader> listItemHeader = new ArrayList<ItemHeader>();
        listItemHeader.add(header);

        Body body = new Body("raw", "{\"data\": \"123\"}");

        Request request = new Request("https://postman-echo.com/post", "POST", listItemHeader, body, "This is a sample POST Request");

        RequestRoot requestRoot = new RequestRoot("Sample POST Request", request);
        List<RequestRoot> requestRootList = new ArrayList<RequestRoot>();
        requestRootList.add(requestRoot);

        RequestDetails requestDetails = new RequestDetails("https://postman-echo/get", "GET","This is a sample GET Request");
        CollectionItem collectionItem = new CollectionItem("Sample GET Request", requestDetails);

        Folder folder = new Folder("This is a folder", requestRootList);
        List<Object> folderList = new ArrayList<Object>();
        folderList.add(folder);
        folderList.add(collectionItem);

        Info info  = new Info("Sample Collection3", "This is just a sample collection.", "https://schema.getpostman.com/json/collection/v2.1.0/collection.json");

        Collection collection = new Collection(info, folderList);

        CollectionRoot collectionRoot = new CollectionRoot(collection);

    String collectionUid = given().
                body(collectionRoot).
    when().
                post("/collections?workspace=fd5a7d8c-85cf-4b71-89de-edad1814388b").
    then().spec(responseSpecification).
            extract().response().path("collection.uid");

    CollectionRoot deserializedCollectionRoot = given().
            pathParams("collectionUid", collectionUid).
    when().
            get("/collections/{collectionUid}").then()
            .spec(responseSpecification).extract().response()
            .as(CollectionRoot.class);

    }
}
