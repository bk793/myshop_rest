package order.processing.inventory.controller;

import order.processing.inventory.entity.Product;
import order.processing.inventory.exception.UserNotFoundException;
import order.processing.inventory.service.ProductClientService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import order.processing.inventory.entity.User;
import order.processing.inventory.repository.UserRepository;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200") // ✅ Allow frontend requests
public class UserController {

    @Autowired
    private UserRepository userRepository;
    private final ProductClientService productClient;

    public UserController(ProductClientService productClient) {
        this.productClient = productClient;
    }

    public List<Product> getProduct() {
        return productClient.fetchAllProducts();
    }

    @PostMapping("/login")
    public boolean validateUser(@RequestBody User user) {
        boolean exists = userRepository.existsByUserIdAndPassword(user.getUserId(), user.getPassword());

        if (!exists) {
            throw new UserNotFoundException("User not found with ID: " + user.getUserId());
        }else{
           /* WebClient webClient = WebClient.create();
            String url = "http://localhost:8080/api/products";

            Mono<String> response = webClient.get()
                    .uri(url)
                    .retrieve()
                    .bodyToMono(String.class);

            String responseBody = response.block();
            System.out.println(responseBody);*/
            List<Product> productList= getProduct();
            System.out.println(productList);
        }

        return true;
    }

}

