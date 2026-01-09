package GetCallWithDeserialization;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder //will generate builder class
@Data //will generate getter,setter,toString,equals,hashcode
@AllArgsConstructor //will generate all arg constructor
@NoArgsConstructor //will generate no arg constructor
public class UserLombok {

    private Integer Id;
    private String name;
    private String email;
    private String gender;
    private String status;

}
