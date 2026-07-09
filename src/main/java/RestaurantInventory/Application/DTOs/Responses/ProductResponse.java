package RestaurantInventory.Application.DTOs.Responses;

import java.math.BigDecimal;
import java.util.UUID;

public class ProductResponse {

    public final UUID id;
    public final String name;
    public final String unit;
    public final BigDecimal currentStock;
    public final boolean isLowStock;

    public ProductResponse(UUID id, String name, String unit, BigDecimal currentStock, boolean isLowStock) {
        this.id = id;
        this.name = name;
        this.unit = unit;
        this.currentStock = currentStock;
        this.isLowStock = isLowStock;
    }
}
