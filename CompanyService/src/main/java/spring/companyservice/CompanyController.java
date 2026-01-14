package spring.companyservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CompanyController {

    private final CompanyServiceRestClient restClient;

    public CompanyController(CompanyServiceRestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping("/company/{id}")
    public ResponseEntity<Company> getUserByCompanyId(@PathVariable int id) {
        Company company = new Company("Company1", id, restClient.getUserByCompany(id));
        return ResponseEntity.ok(company);

    }

}
