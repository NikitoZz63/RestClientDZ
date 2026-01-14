package spring.companyservice;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UserDto {

    private String name;
    private int userId;
    private int companyId;

}
