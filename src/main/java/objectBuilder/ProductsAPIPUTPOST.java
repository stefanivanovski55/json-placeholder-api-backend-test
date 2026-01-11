package objectBuilder;

import models.request.ProductsApiRequestModelPUTPOST;
import java.util.Collections;

public class ProductsAPIPUTPOST {

    public static ProductsApiRequestModelPUTPOST createBodyForProductsApiPUT(){
        return ProductsApiRequestModelPUTPOST.builder()
                .title("Default title")
                .price(0)
                .discountPercentage(0.00)
                .stock(0)
                .rating(1.00)
                .images(Collections.singletonList("Default image URL"))
                .thumbnail("Default thumbnail")
                .description("Default description")
                .brand("Default brand")
                .category("Default category")
                .build();
    }
}
