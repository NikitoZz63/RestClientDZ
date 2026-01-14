package spring.companyservice;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Company {

    private final String nameCompany;
    private final int id;

    List<UserDto> users;


}
