package datafactory;

import models.request.JsonPlaceholderRequestModelPUTPOST;

public class JsonPlaceholderDataFactoryPUTPOST {
   private JsonPlaceholderRequestModelPUTPOST request;

   public JsonPlaceholderDataFactoryPUTPOST(JsonPlaceholderRequestModelPUTPOST requestBody){
       request = requestBody;
   }

   public JsonPlaceholderDataFactoryPUTPOST setTitle(String value){
       request.setTitle(value);
       return this;
   }
    public JsonPlaceholderDataFactoryPUTPOST setBody(String value){
        request.setBody(value);
        return this;
    }

    public JsonPlaceholderRequestModelPUTPOST createRequest(){
       return request;
    }
}
