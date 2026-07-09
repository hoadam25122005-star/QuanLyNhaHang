package RestaurantInventory.Domain.repositories;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import RestaurantInventory.Domain.Entities.Product;

public interface ProductRepository {

    CompletableFuture<Product> getByIdAsync(UUID id);

    CompletableFuture<List<Product>> getAllAsync();

    CompletableFuture<Void> addAsync(Product product);

    CompletableFuture<Void> updateAsync(Product product);
}
