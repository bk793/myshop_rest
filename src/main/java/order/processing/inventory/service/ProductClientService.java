package order.processing.inventory.service;

import order.processing.inventory.entity.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class ProductClientService {

    private final WebClient productWebClient;

    public ProductClientService(WebClient productWebClient) {
        this.productWebClient = productWebClient;
    }

    public List<Product> fetchAllProducts() {
        return productWebClient.get()
                .uri("/api/products")
                .retrieve()
                .bodyToFlux(Product.class)
                .collectList()
                .block();  // Use block only in synchronous contexts
    }
}

