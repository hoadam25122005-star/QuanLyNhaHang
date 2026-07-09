package RestaurantInventory.Domain.enums;

public enum TicketType {
    IMPORT("Nhập kho"),
    EXPORT("Xuất kho"),
    ADJUSTMENT("Điều chỉnh kiểm kê");

    private final String description;

    TicketType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}