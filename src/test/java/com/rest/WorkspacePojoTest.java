package com.rest;

import com.rest.pojo.simple.SimplePojo;
import com.rest.pojo.workspace.Workspace;
import com.rest.pojo.workspace.WorkspaceRoot;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import utils.ConfigLoader;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;

public class WorkspacePojoTest {

    @BeforeTest
    public void beforeClass(){

        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder().
                setBaseUri(ConfigLoader.getBaseUri()).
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
    public void validate_workspace_json_with_pojo_serialize_deserialize(){
        Workspace workspace = new Workspace("Myworkspace4", "team", "Created part of REST Automation");
        WorkspaceRoot workspaceRoot = new WorkspaceRoot(workspace);

        WorkspaceRoot deserializedWorkspaceRoot = given().
                body(workspaceRoot).
        when().
                post("/workspaces").
        then().
                extract().response()
                        .as(WorkspaceRoot.class);

        assertThat(deserializedWorkspaceRoot.getWorkspace().getName(), equalTo(workspaceRoot.getWorkspace().getName()));
        assertThat(deserializedWorkspaceRoot.getWorkspace().getId(), matchesPattern("^[a-z0-9-]{36}$"));

    }
    @org.testng.annotations.Test
    public void validate_workspace_json_with_pojo_serialize_deserialize_negative_pattern_check(){
        Workspace workspace = new Workspace("Myworkspace4", "team", "Created part of REST Automation");

        WorkspaceRoot workspaceRoot = new WorkspaceRoot(workspace);

        WorkspaceRoot deserializedWorkspaceRoot = given().
                body(workspaceRoot).
                when().
                post("/workspaces").
                then().
                extract().response()
                .as(WorkspaceRoot.class);

        assertThat(deserializedWorkspaceRoot.getWorkspace().getName(), equalTo(workspaceRoot.getWorkspace().getName()));
        assertThat(deserializedWorkspaceRoot.getWorkspace().getId(), matchesPattern("^[a-z0-9-]{36}$"));

    }

    @org.testng.annotations.Test
    public void validate_workspace_json_with_pojo_serialize_deserialize_non_empty(){
        Workspace workspace = new Workspace("Myworkspace4", "team", "Created part of REST Automation");
        HashMap<String, String> myHashMap = new HashMap<String, String>();
        workspace.setMyHashMap(myHashMap);
        WorkspaceRoot workspaceRoot = new WorkspaceRoot(workspace);

        WorkspaceRoot deserializedWorkspaceRoot = given().
                body(workspaceRoot).
                when().
                post("/workspaces").
                then().
                extract().response()
                .as(WorkspaceRoot.class);

        assertThat(deserializedWorkspaceRoot.getWorkspace().getName(), equalTo(workspaceRoot.getWorkspace().getName()));
        assertThat(deserializedWorkspaceRoot.getWorkspace().getId(), matchesPattern("^[a-z0-9-]{36}$"));

    }



    @org.testng.annotations.Test(dataProvider = "workspace")
    public void validate_workspace_serialization_deserialization_data_provider(String name, String type, String description){
        Workspace workspace = new Workspace(name, type, description);
        WorkspaceRoot workspaceRoot = new WorkspaceRoot(workspace);

        WorkspaceRoot deserializedWorkspaceRoot = given().
                body(workspaceRoot).
                when().
                post("/workspaces").
                then().
                extract().response()
                .as(WorkspaceRoot.class);

        assertThat(deserializedWorkspaceRoot.getWorkspace().getName(), equalTo(workspaceRoot.getWorkspace().getName()));
        assertThat(deserializedWorkspaceRoot.getWorkspace().getId(), matchesPattern("^[a-z0-9-]{36}$"));

    }

    @DataProvider(name = "workspace")
    public Object[][] getWorkspace(){
        return new Object[][]{
                {"myWorkspace10", "personal", "data provider creation1"},
                {"myWorkspace11", "team", "data provider creation2"}
        };
    }
}
