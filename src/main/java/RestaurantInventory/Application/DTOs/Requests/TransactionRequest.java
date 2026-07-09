package RestaurantInventory.Application.DTOs.Requests;

import RestaurantInventory.Domain.enums.TicketType;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

public class TransactionRequest {
    public final String ticketCode;
    public final TicketType type;
    public final String note;
    public final Map<UUID, BigDecimal> items;

    public TransactionRequest(String ticketCode, TicketType type, String note, Map<UUID, BigDecimal> items) {
        this.ticketCode = ticketCode;
        this.type = type;
        this.note = note;
        this.items = items;
    }
}
