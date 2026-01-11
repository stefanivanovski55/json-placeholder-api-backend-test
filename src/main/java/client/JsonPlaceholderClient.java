package client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.request.JsonPlaceholderRequestModelPUTPOST;
import utils.ConfigurationJsonPlaceholder;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.put;

public class JsonPlaceholderClient {
    public Response updatePost(JsonPlaceholderRequestModelPUTPOST request, String id){
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(request)
                .put(ConfigurationJsonPlaceholder.BASE_URL_JSONPLACE + "/" + id)
                .thenReturn();

    }

    public Response createPost(JsonPlaceholderRequestModelPUTPOST request){
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(request)
                .post(ConfigurationJsonPlaceholder.BASE_URL_JSONPLACE)
                .thenReturn();

    }

    public Response getAllPosts(){
        return RestAssured
                .given()
                .when().log().all()
                .get(ConfigurationJsonPlaceholder.BASE_URL_JSONPLACE)
                .thenReturn();
    }

    public Response getPost(String id){
        return RestAssured
                .given()
                .when().log().all()
                .get(ConfigurationJsonPlaceholder.BASE_URL_JSONPLACE + "/" + id)
                .thenReturn();
    }

    public Response deletePost(String id){
        return RestAssured
                .given()
                .when().log().all()
                .delete(ConfigurationJsonPlaceholder.BASE_URL_JSONPLACE + "/" + id)
                .thenReturn();
    }

}
