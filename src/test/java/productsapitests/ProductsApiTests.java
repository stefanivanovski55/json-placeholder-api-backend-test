package productsapitests;

import client.ProductsApiProduct;
import datafactory.ProductApiDataFactoryPUTPOST;
import io.restassured.response.Response;
import models.request.ProductsApiRequestModelPUTPOST;
import models.response.ProductsApiResponseModelDELETE;
import models.response.ProductsApiResponseModelGET;
import models.response.ProductsApiResponseModelPUTPOST;
import models.response.submodels.Review;
import org.junit.Test;
import java.util.List;
import static objectBuilder.ProductsAPIPUTPOST.createBodyForProductsApiPUT;
import static org.junit.Assert.*;

public class ProductsApiTests {

    @Test
    public void updateProductDefaultValuesHealthCheck() {
        // creating a request body with default values
        ProductsApiRequestModelPUTPOST requestBody = new ProductApiDataFactoryPUTPOST(createBodyForProductsApiPUT())
                .createRequest();

        //sending request and receiving response
        Response putResponse = new ProductsApiProduct()
                .updateProduct(requestBody, "1");

        //validation of status code
        assertEquals(200, putResponse.statusCode());

    }

    @Test
    public void updateProductCustomValuesHealthCheck() {
        // creating a request body with custom values
        ProductsApiRequestModelPUTPOST requestBody = new ProductApiDataFactoryPUTPOST(createBodyForProductsApiPUT())
                .setTitle("Custom title")
                .setPrice(200)
                .setDiscountPercentage(20.00)
                .setStock(40)
                .setRating(3.70)
                .setImages(java.util.List.of("URl 1", "URL 2"))
                .setThumbnail("Custom thumbnail")
                .setDescription("Custom description")
                .setBrand("Custom brand")
                .setCategory("Custom Category")
                .createRequest();

        //sending request and receiving response
        Response putResponse = new ProductsApiProduct()
                .updateProduct(requestBody, "1");

        //serialization
        ProductsApiResponseModelPUTPOST response = putResponse.body().as(ProductsApiResponseModelPUTPOST.class);

        //validation of status code and properties
        assertEquals(200, putResponse.statusCode());
        assertEquals("Custom title", response.getTitle());
        assertEquals(200, response.getPrice());
        assertEquals(20.00, response.getDiscountPercentage(), 0.01);
        assertEquals(40, response.getStock());
        assertEquals(3.70, response.getRating(), 0.01);
        assertEquals(List.of("URl 1", "URL 2"), response.getImages()); // Correct assertion
        assertEquals("Custom thumbnail", response.getThumbnail());
        assertEquals("Custom description", response.getDescription());
        assertEquals("Custom brand", response.getBrand());
        assertEquals("Custom Category", response.getCategory());

    }

    @Test
    public void createProductDefaultValuesHealthCheck() {
        // creating a request body with default values
        ProductsApiRequestModelPUTPOST requestBody = new ProductApiDataFactoryPUTPOST(createBodyForProductsApiPUT())
                .createRequest();

        //sending request and receiving response
        Response putResponse = new ProductsApiProduct()
                .createProduct(requestBody, "add");

        //validation of status code
        assertEquals(201, putResponse.statusCode());

    }

    @Test
    public void createProductCustomValuesHealthCheck() {
        // creating a request body with custom values
        ProductsApiRequestModelPUTPOST requestBody = new ProductApiDataFactoryPUTPOST(createBodyForProductsApiPUT())
                .setTitle("Newly created title")
                .setPrice(100)
                .setDiscountPercentage(10.00)
                .setStock(20)
                .setRating(2.50)
                .setImages(java.util.List.of("URl 1", "URL 2"))
                .setThumbnail("Newly created thumbnail")
                .setDescription("Newly created description")
                .setBrand("Newly created brand")
                .setCategory("Newly created Category")
                .createRequest();

        //sending request and receiving response
        Response putResponse = new ProductsApiProduct()
                .createProduct(requestBody, "add");

        //serialization
        ProductsApiResponseModelPUTPOST response = putResponse.body().as(ProductsApiResponseModelPUTPOST.class);

        //validation of status code and properties
        assertEquals(201, putResponse.statusCode());
        assertEquals("Newly created title", response.getTitle());
        assertEquals(100, response.getPrice());
        assertEquals(10.00, response.getDiscountPercentage(), 0.01);
        assertEquals(20, response.getStock());
        assertEquals(2.50, response.getRating(), 0.01);
        assertEquals(List.of("URl 1", "URL 2"), response.getImages()); // Correct assertion
        assertEquals("Newly created thumbnail", response.getThumbnail());
        assertEquals("Newly created description", response.getDescription());
        assertEquals("Newly created brand", response.getBrand());
        assertEquals("Newly created Category", response.getCategory());

    }

    @Test

    public void getSingeProduct() {
        String title = "Essence Mascara Lash Princess";
        String description = "The Essence Mascara Lash Princess is a popular mascara known for its volumizing and lengthening effects. Achieve dramatic lashes with this long-lasting and cruelty-free formula.";
        String category = "beauty";
        double price = 9.99;
        double discountPercentage = 7.17;
        double rating = 4.94;
        int stock = 5;
        List<String> tags = List.of("beauty", "mascara");
        String brand = "Essence";
        String sku = "RCH45Q1A";
        int weight = 2;

        // Dimensions
        double width = 23.17;
        double height = 14.43;
        double depth = 28.01;

        String warrantyInformation = "1 month warranty";
        String shippingInformation = "Ships in 1 month";
        String availabilityStatus = "Low Stock";
        String returnPolicy = "30 days return policy";
        int minimumOrderQuantity = 24;

        //Meta
        String createdAt = "2024-05-23T08:56:21.618Z";
        String updatedAt = "2024-05-23T08:56:21.618Z";
        String barcode = "9164035109868";
        String qrCode = "https://assets.dummyjson.com/public/qr-code.png";

        //Images
        List<String> images = List.of("https://cdn.dummyjson.com/products/images/beauty/Essence%20Mascara%20Lash%20Princess/1.png");
        String thumbnail = "https://cdn.dummyjson.com/products/images/beauty/Essence%20Mascara%20Lash%20Princess/thumbnail.png";

        //Reviews
        List<Review> reviews = List.of(
                new Review(2, "Very unhappy with my purchase!", "2024-05-23T08:56:21.618Z", "John Doe", "john.doe@x.dummyjson.com"),
                new Review(2, "Not as described!", "2024-05-23T08:56:21.618Z", "Nolan Gonzalez", "nolan.gonzalez@x.dummyjson.com"),
                new Review(5, "Very satisfied!", "2024-05-23T08:56:21.618Z", "Scarlett Wright", "scarlett.wright@x.dummyjson.com")
        );


        //sending request and receiving generic response
        Response getResponse = new ProductsApiProduct()
                .getProduct("1");

        //serialization
        ProductsApiResponseModelGET getResponseBody = getResponse.body().as(ProductsApiResponseModelGET.class);

        //validation of status code and response body
        assertEquals(200,getResponse.statusCode());
        assertEquals(title, getResponseBody.getTitle());
        assertEquals(description,getResponseBody.getDescription());
        assertEquals(category,getResponseBody.getCategory());
        assertEquals(price, getResponseBody.getPrice(), 0.01);
        assertEquals(discountPercentage, getResponseBody.getDiscountPercentage(), 0.01);
        assertEquals(rating, getResponseBody.getRating(), 0.01);
        assertEquals(stock, getResponseBody.getStock());
        assertEquals(tags, getResponseBody.getTags());
        assertEquals(brand, getResponseBody.getBrand());
        assertEquals(sku, getResponseBody.getSku());
        assertEquals(weight, getResponseBody.getWeight());
        assertEquals(width, getResponseBody.getDimensions().getWidth(), 0.01);
        assertEquals(height, getResponseBody.getDimensions().getHeight(), 0.01);
        assertEquals(depth, getResponseBody.getDimensions().getDepth(), 0.01);
        assertEquals(warrantyInformation, getResponseBody.getWarrantyInformation());
        assertEquals(shippingInformation, getResponseBody.getShippingInformation());
        assertEquals(availabilityStatus, getResponseBody.getAvailabilityStatus());
        assertEquals(returnPolicy, getResponseBody.getReturnPolicy());
        assertEquals(minimumOrderQuantity, getResponseBody.getMinimumOrderQuantity());
        assertEquals(createdAt, getResponseBody.getMeta().getCreatedAt());
        assertEquals(updatedAt, getResponseBody.getMeta().getUpdatedAt());
        assertEquals(barcode, getResponseBody.getMeta().getBarcode());
        assertEquals(qrCode, getResponseBody.getMeta().getQrCode());
        assertEquals(images, getResponseBody.getImages());
        assertEquals(thumbnail, getResponseBody.getThumbnail());
        assertEquals(reviews,getResponseBody.getReviews());
    }

    @Test
    public void getAllProducts(){
        //sending request and receiving generic response
        Response getAllResponse = new ProductsApiProduct()
                .getAllProducts();

        //serialization of list response
        List<ProductsApiResponseModelGET> getResponse = getAllResponse
                .body()
                .jsonPath()
                .getList("products", ProductsApiResponseModelGET.class);

        //validation of status code and if the list is empty
        assertEquals(200,getAllResponse.statusCode());
        assertFalse(getResponse.isEmpty());
    }
     @Test
    public void deleteProduct(){
         String title = "Essence Mascara Lash Princess";
         String description = "The Essence Mascara Lash Princess is a popular mascara known for its volumizing and lengthening effects. Achieve dramatic lashes with this long-lasting and cruelty-free formula.";
         String category = "beauty";
         double price = 9.99;
         double discountPercentage = 7.17;
         double rating = 4.94;
         int stock = 5;
         List<String> tags = List.of("beauty", "mascara");
         String brand = "Essence";
         String sku = "RCH45Q1A";
         int weight = 2;

         // Dimensions
         double width = 23.17;
         double height = 14.43;
         double depth = 28.01;

         String warrantyInformation = "1 month warranty";
         String shippingInformation = "Ships in 1 month";
         String availabilityStatus = "Low Stock";
         String returnPolicy = "30 days return policy";
         int minimumOrderQuantity = 24;

         //Meta
         String createdAt = "2024-05-23T08:56:21.618Z";
         String updatedAt = "2024-05-23T08:56:21.618Z";
         String barcode = "9164035109868";
         String qrCode = "https://assets.dummyjson.com/public/qr-code.png";

         //Images
         List<String> images = List.of("https://cdn.dummyjson.com/products/images/beauty/Essence%20Mascara%20Lash%20Princess/1.png");
         String thumbnail = "https://cdn.dummyjson.com/products/images/beauty/Essence%20Mascara%20Lash%20Princess/thumbnail.png";

         //Reviews
         List<Review> reviews = List.of(
                 new Review(2, "Very unhappy with my purchase!", "2024-05-23T08:56:21.618Z", "John Doe", "john.doe@x.dummyjson.com"),
                 new Review(2, "Not as described!", "2024-05-23T08:56:21.618Z", "Nolan Gonzalez", "nolan.gonzalez@x.dummyjson.com"),
                 new Review(5, "Very satisfied!", "2024-05-23T08:56:21.618Z", "Scarlett Wright", "scarlett.wright@x.dummyjson.com")
         );

        //sending request and receiving response
        Response deleteResponse = new ProductsApiProduct()
                 .deleteProduct("1");

        //serialization
        ProductsApiResponseModelDELETE deleteResponseBody = deleteResponse.body().as(ProductsApiResponseModelDELETE.class);

        //validation of status code and response body
         assertEquals(200,deleteResponse.statusCode());
         assertEquals(title, deleteResponseBody.getTitle());
         assertEquals(description,deleteResponseBody.getDescription());
         assertEquals(category,deleteResponseBody.getCategory());
         assertEquals(price, deleteResponseBody.getPrice(), 0.01);
         assertEquals(discountPercentage, deleteResponseBody.getDiscountPercentage(), 0.01);
         assertEquals(rating, deleteResponseBody.getRating(), 0.01);
         assertEquals(stock, deleteResponseBody.getStock());
         assertEquals(tags, deleteResponseBody.getTags());
         assertEquals(brand, deleteResponseBody.getBrand());
         assertEquals(sku, deleteResponseBody.getSku());
         assertEquals(weight, deleteResponseBody.getWeight());
         assertEquals(width, deleteResponseBody.getDimensions().getWidth(), 0.01);
         assertEquals(height, deleteResponseBody.getDimensions().getHeight(), 0.01);
         assertEquals(depth, deleteResponseBody.getDimensions().getDepth(), 0.01);
         assertEquals(warrantyInformation, deleteResponseBody.getWarrantyInformation());
         assertEquals(shippingInformation, deleteResponseBody.getShippingInformation());
         assertEquals(availabilityStatus, deleteResponseBody.getAvailabilityStatus());
         assertEquals(returnPolicy, deleteResponseBody.getReturnPolicy());
         assertEquals(minimumOrderQuantity, deleteResponseBody.getMinimumOrderQuantity());
         assertEquals(createdAt, deleteResponseBody.getMeta().getCreatedAt());
         assertEquals(updatedAt, deleteResponseBody.getMeta().getUpdatedAt());
         assertEquals(barcode, deleteResponseBody.getMeta().getBarcode());
         assertEquals(qrCode, deleteResponseBody.getMeta().getQrCode());
         assertEquals(images, deleteResponseBody.getImages());
         assertEquals(thumbnail, deleteResponseBody.getThumbnail());
         assertEquals(reviews,deleteResponseBody.getReviews());
         assertNotNull(deleteResponseBody.getDeletedOn());
         assertTrue(deleteResponseBody.getIsDeleted());
     }

}