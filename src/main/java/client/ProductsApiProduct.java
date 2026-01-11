package client;

import io.restassured.response.Response;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import models.request.ProductsApiRequestModelPUTPOST;
import utils.ConfigurationProductsApi;

public class ProductsApiProduct {
        public Response updateProduct(ProductsApiRequestModelPUTPOST request, String id){
            return RestAssured
                    .given()
                    .contentType(ContentType.JSON)
                    .when().log().all()
                    .body(request)
                    .put(ConfigurationProductsApi.BASE_URL_PRODUCTSAPI + "/" + id);
        }

        public Response createProduct(ProductsApiRequestModelPUTPOST request, String add){
            return RestAssured
                    .given()
                    .contentType(ContentType.JSON)
                    .when().log().all()
                    .body(request)
                    .post(ConfigurationProductsApi.BASE_URL_PRODUCTSAPI + "/" + add);
        }

        public Response getProduct(String id){
            return RestAssured
                    .given()
                    .when().log().all()
                    .get(ConfigurationProductsApi.BASE_URL_PRODUCTSAPI + "/" + id)
                    .thenReturn();
        }

        public Response getAllProducts(){
            return RestAssured
                    .given()
                    .when().log().all()
                    .get(ConfigurationProductsApi.BASE_URL_PRODUCTSAPI)
                    .thenReturn();
        }

        public Response deleteProduct(String id){
            return RestAssured
                    .given()
                    .when().log().all()
                    .delete(ConfigurationProductsApi.BASE_URL_PRODUCTSAPI + "/" + id)
                    .thenReturn();

        }

    }

