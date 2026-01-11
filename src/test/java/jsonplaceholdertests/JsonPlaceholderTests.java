package jsonplaceholdertests;

import client.JsonPlaceholderClient;
import datafactory.JsonPlaceholderDataFactoryPUTPOST;
import io.restassured.response.Response;
import models.request.JsonPlaceholderRequestModelPUTPOST;
import models.response.JsonPlaceholderResponseModelGET;
import models.response.JsonPlaceholderResponseModelPUTPOST;
import org.junit.Test;

import java.util.List;

import static objectBuilder.JsonPlacePUTPOST.createBodyForJsonPlaceholderPUTPOST;
import static org.junit.Assert.*;

public class JsonPlaceholderTests {

    @Test
    public void updatePostDefaultValuesHealthCheck(){
        // creating a request body with default values
        JsonPlaceholderRequestModelPUTPOST requestBody = new JsonPlaceholderDataFactoryPUTPOST(createBodyForJsonPlaceholderPUTPOST())
                .createRequest();

        //sending request and receiving response
        Response putResponse = new JsonPlaceholderClient()
                .updatePost(requestBody,"1");

        //validation of status code
        assertEquals(200,putResponse.statusCode());
    }


    @Test
    public void updatePostCustomValuesHealthCheck(){
        // creating a request body with default values
        JsonPlaceholderRequestModelPUTPOST requestBody = new JsonPlaceholderDataFactoryPUTPOST(createBodyForJsonPlaceholderPUTPOST())
                .setTitle("custom value for title")
                .setBody("custom value for body")
                .createRequest();

        //sending request and receiving response
        Response putResponse = new JsonPlaceholderClient()
                .updatePost(requestBody,"1");

        //serialization
        JsonPlaceholderResponseModelPUTPOST response = putResponse.body().as(JsonPlaceholderResponseModelPUTPOST.class);

        //validation of status code and properties
        assertEquals(200,putResponse.statusCode());
        assertEquals("custom value for title", response.getTitle());
        assertEquals("custom value for body", response.getBody());
    }
    @Test
    public void createPostDefaultValuesHealthCheck(){
        // creating a request body with default values
        JsonPlaceholderRequestModelPUTPOST requestBody = new JsonPlaceholderDataFactoryPUTPOST(createBodyForJsonPlaceholderPUTPOST())
                .createRequest();

        //sending request and receiving response
        Response postResponse = new JsonPlaceholderClient()
                .createPost(requestBody);

        //validation of status
        assertEquals(201,postResponse.statusCode());
    }
    @Test
    public void createPostCustomValuesHealthCheck(){
        // creating a request body with default values
        JsonPlaceholderRequestModelPUTPOST requestBody = new JsonPlaceholderDataFactoryPUTPOST(createBodyForJsonPlaceholderPUTPOST())
                .setTitle("newly created value for title")
                .setBody("newly created value for body")
                .createRequest();



        //sending request and receiving response
        Response postResponse = new JsonPlaceholderClient()
                .createPost(requestBody);

        //serialization
        JsonPlaceholderResponseModelPUTPOST response = postResponse.body().as(JsonPlaceholderResponseModelPUTPOST.class);

        //validation of status code and properties
        assertEquals(201,postResponse.statusCode());
        assertEquals("newly created value for title", response.getTitle());
        assertEquals("newly created value for body", response.getBody());
       // assertTrue("ID should be greater than 0", response.getId() > 0);
    }
    @Test
    public void getAllPosts(){
        //sending request and receiving generic response
        Response getAllResponse = new JsonPlaceholderClient()
                .getAllPosts();

        //serialization of list response
        List<JsonPlaceholderResponseModelGET> getResponse = getAllResponse
                .body()
                .jsonPath()
                .getList("",JsonPlaceholderResponseModelGET.class);

        //validation of status code and if the list is empty
        assertEquals(200,getAllResponse.statusCode());
        assertFalse(getResponse.isEmpty());
    }
    @Test
    public void getSinglePost(){
        String title = "sunt aut facere repellat provident occaecati excepturi optio reprehenderit";
        String body = "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto";

        //sending request and receiving generic response
        Response getResponse = new JsonPlaceholderClient()
                .getPost("1");

        //serialization
        JsonPlaceholderResponseModelGET getReponseBody = getResponse.body().as(JsonPlaceholderResponseModelGET.class);

        //validation of status code and response body
        assertEquals(200,getResponse.statusCode());
        assertEquals(title,getReponseBody.getTitle());
        assertEquals(body,getReponseBody.getBody());
    }

    @Test
    public void deletePost(){
        //sending request and receiving response
        Response deleteResponse = new JsonPlaceholderClient()
                .deletePost("1");



        assertEquals(200,deleteResponse.statusCode());


    }




}
