package datafactory;

import models.request.ProductsApiRequestModelPUTPOST;
import java.util.List;

public class ProductApiDataFactoryPUTPOST {

        private ProductsApiRequestModelPUTPOST request;

        public ProductApiDataFactoryPUTPOST(ProductsApiRequestModelPUTPOST requestBody){

            request = requestBody;
        }
        public ProductApiDataFactoryPUTPOST setTitle(String value){
            request.setTitle(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setPrice(int value){
            request.setPrice(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setDiscountPercentage(double value){
            request.setDiscountPercentage(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setStock(int value){
            request.setStock(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setRating(double value){
            request.setRating(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setImages(List<String> value){
            request.setImages(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setThumbnail(String value){
            request.setThumbnail(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setDescription(String value){
            request.setDescription(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setBrand(String value){
            request.setBrand(value);
            return this;
        }

        public ProductApiDataFactoryPUTPOST setCategory(String value){
            request.setCategory(value);
            return this;
        }

        public ProductsApiRequestModelPUTPOST createRequest(){

            return request;
        }

    }

