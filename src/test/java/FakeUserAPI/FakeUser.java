package FakeUserAPI;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.print.attribute.IntegerSyntax;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FakeUser {

    private String email;
    private String username;
    private String password;
    private String phone;

    private Name name;
    private Address address;

    @Builder
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Name{
        private String firstname;
        private String lastname;
    }
    @Builder
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Address{
        private String city;
        private String street;
        private Integer number;
        private String zipcode;

        private Geolocation geolocation;

        @Builder
        @Data
        @AllArgsConstructor
        @NoArgsConstructor
        public static class Geolocation{
            private Double lat;
            @JsonProperty("long")
            private Double longitude;
        }
    }
}
