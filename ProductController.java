package controller;

import com.France.lab_7.Product;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
@AllArgsConstructor
public class ProductController {
    
    private final controller.ProductService service;
    private Product newProduct;

    @QueryMapping
    public List<Product> allProducts() {
        return service.findAll();
    }

    @QueryMapping
    public Product productById(@Argument Long id) {
        return service.findById(id).orElse(null);
    }
    
    @SubscriptionMapping
    public List<Product> reactiveFetchProducts() {
        return service.findAll();
    }
    

    @MutationMapping
    public Product addNew(@Argument String name, @Argument double price) {
        return service.create(newProduct);
    }

    @MutationMapping(name = "updateProduct")
    public Product updateProduct(
            @Argument @NonNull Long id,
            @Argument String name,
            @Argument double price
    ) {
        Product productUpdate = new Product(id, name, price);
        
        Optional<Product> updated = service.update(id, productUpdate);

        return updated.orElse(null);
    }

    @MutationMapping
    public String deleteProduct(@Argument @NonNull Long id) {
        // Renamed service method: deleteBookById(id) -> delete(id)
        return service.delete(id) ? "Product with ID " + id + " removed" : "Failed to remove product with ID " + id;
    }
}