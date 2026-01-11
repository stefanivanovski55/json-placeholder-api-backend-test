package models.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class JsonPlaceholderResponseModelGET {

    int userId;
    int id;
    String title;
    String body;
}
