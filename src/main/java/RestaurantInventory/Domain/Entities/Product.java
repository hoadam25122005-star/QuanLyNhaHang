package RestaurantInventory.Domain.Entities;

import java.math.BigDecimal;
import java.util.UUID;

import RestaurantInventory.Domain.exceptions.DomainException;

public class Product {

    private UUID id;
    private UUID categoryId;
    private String name;
    private String unit;
    private BigDecimal minStock;
    private BigDecimal currentStock;

    protected Product() {
    }

    public Product(UUID categoryId, String name, String unit, BigDecimal minStock) {
        if (name == null || name.trim().isEmpty()) {
            throw new DomainException("Tên mặt hàng không được để trống.");
        }
        if (unit == null || unit.trim().isEmpty()) {
            throw new DomainException("Đơn vị tính không được để trống.");
        }
        if (minStock == null || minStock.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException("Mức tồn kho tối thiểu không được âm.");
        }

        this.id = UUID.randomUUID();
        this.categoryId = categoryId;
        this.name = name.trim();
        this.unit = unit.trim();
        this.minStock = minStock;
        this.currentStock = BigDecimal.ZERO;
    }

    public UUID getId() {
        return id;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public BigDecimal getMinStock() {
        return minStock;
    }

    public BigDecimal getCurrentStock() {
        return currentStock;
    }

    public void increaseStock(BigDecimal quantity) {
        validatePositiveQuantity(quantity, "Số lượng nhập phải lớn hơn 0.");
        currentStock = currentStock.add(quantity);
    }

    public void decreaseStock(BigDecimal quantity) {
        validatePositiveQuantity(quantity, "Số lượng xuất phải lớn hơn 0.");
        if (currentStock.compareTo(quantity) < 0) {
            throw new DomainException("Tồn kho của " + name + " không đủ để xuất.");
        }
        currentStock = currentStock.subtract(quantity);
    }

    public void adjustStock(BigDecimal actualQuantity) {
        if (actualQuantity == null || actualQuantity.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException("Số lượng kiểm kê không thể âm.");
        }
        currentStock = actualQuantity;
    }

    private void validatePositiveQuantity(BigDecimal quantity, String message) {
        if (quantity == null || quantity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DomainException(message);
        }
    }
}
