package models.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductsApiResponseModelPUTPOST {

    int id;
    String title;
    int price;
    double discountPercentage;
    int stock;
    double rating;
    List<String> images;
    String thumbnail;
    String description;
    String brand;
    String category;
}
