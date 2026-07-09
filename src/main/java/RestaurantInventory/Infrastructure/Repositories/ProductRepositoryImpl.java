package RestaurantInventory.Infrastructure.Repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import RestaurantInventory.Domain.Entities.Product;
import RestaurantInventory.Domain.repositories.ProductRepository;
import RestaurantInventory.Infrastructure.Data.FileDbContext;

public class ProductRepositoryImpl implements ProductRepository {

    @Override
    public CompletableFuture<Product> getByIdAsync(UUID id) {
        return CompletableFuture.supplyAsync(() -> FileDbContext.products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null));
    }

    @Override
    public CompletableFuture<List<Product>> getAllAsync() {
        return CompletableFuture.supplyAsync(() -> new ArrayList<>(FileDbContext.products));
    }

    @Override
    public CompletableFuture<Void> addAsync(Product product) {
        return CompletableFuture.runAsync(() -> {
            FileDbContext.products.add(product);
            FileDbContext.saveProducts();
        });
    }

    @Override
    public CompletableFuture<Void> updateAsync(Product product) {
        return CompletableFuture.runAsync(FileDbContext::saveProducts);
    }
}
