package RestaurantInventory.Presentation;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import RestaurantInventory.Application.UseCases.InventoryService;
import RestaurantInventory.Application.UseCases.ProductService;
import RestaurantInventory.Domain.repositories.InventoryTicketRepository;
import RestaurantInventory.Domain.repositories.ProductRepository;
import RestaurantInventory.Infrastructure.Data.FileDbContext;
import RestaurantInventory.Infrastructure.Repositories.InventoryTicketRepositoryImpl;
import RestaurantInventory.Infrastructure.Repositories.ProductRepositoryImpl;
import RestaurantInventory.Presentation.UI.ConsoleMenu;

public class Main {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        FileDbContext.loadData();

        ProductRepository productRepository = new ProductRepositoryImpl();
        InventoryTicketRepository ticketRepository = new InventoryTicketRepositoryImpl();

        ProductService productService = new ProductService(productRepository);
        InventoryService inventoryService = new InventoryService(productRepository, ticketRepository);

        ConsoleMenu menu = new ConsoleMenu(productService, inventoryService);
        menu.start();
    }
}
