package objectBuilder;

import models.request.JsonPlaceholderRequestModelPUTPOST;

public class JsonPlacePUTPOST {

    public static JsonPlaceholderRequestModelPUTPOST createBodyForJsonPlaceholderPUTPOST(){
        return JsonPlaceholderRequestModelPUTPOST.builder()
                .title("Default tittle")
                .body("Default body")
                .build();




    }
}
