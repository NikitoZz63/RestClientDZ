package spring.companyservice;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class CompanyServiceRestClient {

    private final RestClient restClient;


    public CompanyServiceRestClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<UserDto> getUserByCompany(int id) {
        return restClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/users")
                        .queryParam("companyId", id)
                        .build()
                )
                .retrieve()
                .body(new ParameterizedTypeReference<List<UserDto>>() {
                });


    }


}
