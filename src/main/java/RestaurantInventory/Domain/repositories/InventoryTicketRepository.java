package RestaurantInventory.Domain.repositories;

import java.util.concurrent.CompletableFuture;

import RestaurantInventory.Domain.Entities.InventoryTicket;

public interface InventoryTicketRepository {

    CompletableFuture<Void> addAsync(InventoryTicket ticket);
}
