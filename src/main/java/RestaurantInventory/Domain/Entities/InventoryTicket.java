package RestaurantInventory.Domain.Entities;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import RestaurantInventory.Domain.enums.TicketType;
import RestaurantInventory.Domain.exceptions.DomainException;

public class InventoryTicket {

    private UUID id;
    private String code;
    private TicketType type;
    private String note;
    private Instant createdAt;
    private List<InventoryTicketDetail> details = new ArrayList<>();

    protected InventoryTicket() {
    }

    public InventoryTicket(String code, TicketType type, String note) {
        if (code == null || code.trim().isEmpty()) {
            throw new DomainException("Mã phiếu không được để trống.");
        }
        if (type == null) {
            throw new DomainException("Loại phiếu không hợp lệ.");
        }

        this.id = UUID.randomUUID();
        this.code = code.trim();
        this.type = type;
        this.note = note == null ? "" : note.trim();
        this.createdAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public TicketType getType() {
        return type;
    }

    public String getNote() {
        return note;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public List<InventoryTicketDetail> getDetails() {
        return Collections.unmodifiableList(details);
    }

    public void addDetail(UUID productId, BigDecimal quantity) {
        if (productId == null) {
            throw new DomainException("Mặt hàng không hợp lệ.");
        }
        if (quantity == null || quantity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DomainException("Số lượng mặt hàng trong phiếu phải lớn hơn 0.");
        }
        details.add(new InventoryTicketDetail(productId, quantity));
    }
}
