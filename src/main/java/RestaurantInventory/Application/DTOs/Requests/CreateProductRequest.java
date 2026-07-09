package RestaurantInventory.Application.DTOs.Requests;

import java.math.BigDecimal;
import java.util.UUID;

public class CreateProductRequest {
    public final UUID categoryId;
    public final String name;
    public final String unit;
    public final BigDecimal minStock;

    public CreateProductRequest(UUID categoryId, String name, String unit, BigDecimal minStock) {
        this.categoryId = categoryId;
        this.name = name;
        this.unit = unit;
        this.minStock = minStock;
    }
}
