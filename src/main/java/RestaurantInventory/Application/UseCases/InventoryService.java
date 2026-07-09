package RestaurantInventory.Application.UseCases;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import RestaurantInventory.Application.DTOs.Requests.TransactionRequest;
import RestaurantInventory.Domain.Entities.InventoryTicket;
import RestaurantInventory.Domain.Entities.Product;
import RestaurantInventory.Domain.enums.TicketType;
import RestaurantInventory.Domain.exceptions.DomainException;
import RestaurantInventory.Domain.repositories.InventoryTicketRepository;
import RestaurantInventory.Domain.repositories.ProductRepository;

public class InventoryService {

    private final ProductRepository productRepository;
    private final InventoryTicketRepository ticketRepository;

    public InventoryService(ProductRepository productRepository, InventoryTicketRepository ticketRepository) {
        this.productRepository = productRepository;
        this.ticketRepository = ticketRepository;
    }

    public void processTransaction(TransactionRequest request) {
        try {
            if (request.items == null || request.items.isEmpty()) {
                throw new DomainException("Phiếu kho phải có ít nhất một mặt hàng.");
            }

            InventoryTicket ticket = new InventoryTicket(request.ticketCode, request.type, request.note);

            for (Map.Entry<UUID, BigDecimal> entry : request.items.entrySet()) {
                Product product = productRepository.getByIdAsync(entry.getKey()).get();
                if (product == null) {
                    throw new DomainException("Không tìm thấy mặt hàng trong hệ thống.");
                }

                BigDecimal quantity = entry.getValue();
                if (request.type == TicketType.IMPORT) {
                    product.increaseStock(quantity);
                } else if (request.type == TicketType.EXPORT) {
                    product.decreaseStock(quantity);
                } else {
                    product.adjustStock(quantity);
                }

                ticket.addDetail(product.getId(), quantity);
                productRepository.updateAsync(product).get();
            }

            ticketRepository.addAsync(ticket).get();
            System.out.println("Giao dịch " + request.type.getDescription() + " thành công. Mã: " + request.ticketCode);
        } catch (DomainException e) {
            System.err.println("GIAO DỊCH THẤT BẠI: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Thao tác bị gián đoạn.");
        } catch (Exception e) {
            System.err.println("Lỗi hệ thống: " + e.getMessage());
        }
    }
}
