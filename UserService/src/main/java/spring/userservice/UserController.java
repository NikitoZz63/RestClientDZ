package spring.userservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers(@RequestParam int companyId) {
        return ResponseEntity.ok(DataBase.users.stream()
                .filter(u -> u.getCompanyId() == companyId)
                .toList()
        );
    }

}
