package RestaurantInventory.Infrastructure.Repositories;

import java.util.concurrent.CompletableFuture;

import RestaurantInventory.Domain.Entities.InventoryTicket;
import RestaurantInventory.Domain.repositories.InventoryTicketRepository;
import RestaurantInventory.Infrastructure.Data.FileDbContext;

public class InventoryTicketRepositoryImpl implements InventoryTicketRepository {

    @Override
    public CompletableFuture<Void> addAsync(InventoryTicket ticket) {
        return CompletableFuture.runAsync(() -> {
            FileDbContext.tickets.add(ticket);
            FileDbContext.saveTickets();
        });
    }
}
