package RestaurantInventory.Domain.Entities;

import java.math.BigDecimal;
import java.util.UUID;

public class InventoryTicketDetail {
    private UUID productId;
    private BigDecimal quantity;

    protected InventoryTicketDetail() {
    }

    public InventoryTicketDetail(UUID productId, BigDecimal quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public UUID getProductId() {
        return productId;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }
}