package DeserializarionWithJSONArrayResponse;

//pojo class

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Product {

    private Integer id;
    private String title;
    private Double price;
    private String description;
    private String category;
    private String image;
    private Rating rating;

    //inner class as the response has nested json object
    @Builder
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Rating {
        private Double rate;
        private Integer count;
    }
}
