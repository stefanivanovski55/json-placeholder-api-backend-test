package models.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
@EqualsAndHashCode(callSuper = true) //If= false(default behavior), it would only use the fields from ProductsApiResponseModelDELETE.
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductsApiResponseModelDELETE extends ProductsApiResponseModelGET{

    private Boolean isDeleted;
    private String deletedOn;
}
