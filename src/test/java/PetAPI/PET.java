package PetAPI;
//Lombok POJO class where we declare all variables

import jdk.jfr.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class PET {

    private Integer id;
    private String name;
    private String status;

    private Category category;//without array it is innerclass

    private List<String> photoUrls;

    private List<Tags> tags; //with array it is another class
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Category {
        private Integer id;
        private String name;
    }
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Tags {
        private Integer id;
        private String name;
    }
}