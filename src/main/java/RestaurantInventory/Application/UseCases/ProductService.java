package RestaurantInventory.Application.UseCases;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

import RestaurantInventory.Application.DTOs.Requests.CreateProductRequest;
import RestaurantInventory.Application.DTOs.Responses.ProductResponse;
import RestaurantInventory.Domain.Entities.Product;
import RestaurantInventory.Domain.repositories.ProductRepository;

public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void createNewProduct(CreateProductRequest request) {
        Product newProduct = new Product(
                request.categoryId,
                request.name,
                request.unit,
                request.minStock
        );

        try {
            productRepository.addAsync(newProduct).get();
            System.out.println("Đã thêm thành công mặt hàng: " + request.name);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thao tác bị gián đoạn.", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Lỗi khi lưu mặt hàng.", e);
        }
    }

    public List<ProductResponse> getAllProducts() {
        try {
            List<Product> products = productRepository.getAllAsync().get();
            return products.stream()
                    .map(product -> new ProductResponse(
                    product.getId(),
                    product.getName(),
                    product.getUnit(),
                    product.getCurrentStock(),
                    product.getCurrentStock().compareTo(product.getMinStock()) <= 0
            ))
                    .collect(Collectors.toList());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thao tác bị gián đoạn.", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Lỗi truy xuất dữ liệu.", e);
        }
    }
}
