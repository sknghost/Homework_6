package HomeWork7;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserData {
    private String userName;
    private String password;
}
