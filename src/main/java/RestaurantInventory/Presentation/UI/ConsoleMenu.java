package RestaurantInventory.Presentation.UI;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

import RestaurantInventory.Application.DTOs.Requests.CreateProductRequest;
import RestaurantInventory.Application.DTOs.Requests.TransactionRequest;
import RestaurantInventory.Application.DTOs.Responses.ProductResponse;
import RestaurantInventory.Application.UseCases.InventoryService;
import RestaurantInventory.Application.UseCases.ProductService;
import RestaurantInventory.Domain.enums.TicketType;

public class ConsoleMenu {

    private final ProductService productService;
    private final InventoryService inventoryService;
    private final Scanner scanner;

    public ConsoleMenu(ProductService productService, InventoryService inventoryService) {
        this.productService = productService;
        this.inventoryService = inventoryService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("==========================================");
            System.out.println("   HỆ THỐNG QUẢN LÝ KHO NHÀ HÀNG");
            System.out.println("==========================================");
            System.out.println("1. Xem danh sách tồn kho");
            System.out.println("2. Thêm mặt hàng mới");
            System.out.println("3. Nhập hàng vào kho");
            System.out.println("4. Xuất hàng cho bếp");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn chức năng (0-4): ");

            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1" ->
                        showInventoryReport();
                    case "2" ->
                        handleCreateProduct();
                    case "3" ->
                        handleTransaction(TicketType.IMPORT);
                    case "4" ->
                        handleTransaction(TicketType.EXPORT);
                    case "0" -> {
                        running = false;
                        System.out.println("Đã thoát chương trình.");
                    }
                    default ->
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Dữ liệu số không hợp lệ.");
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    private void showInventoryReport() {
        System.out.println();
        System.out.println("--- BÁO CÁO TỒN KHO ---");
        List<ProductResponse> products = productService.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("Kho đang trống.");
            return;
        }

        System.out.printf("%-5s | %-24s | %-14s | %-18s%n", "STT", "Tên mặt hàng", "Tồn kho", "Trạng thái");
        System.out.println("-----------------------------------------------------------------------");
        for (int i = 0; i < products.size(); i++) {
            ProductResponse product = products.get(i);
            String status = product.isLowStock ? "Sắp hết" : "An toàn";
            System.out.printf(
                    "%-5d | %-24s | %-14s | %-18s%n",
                    i + 1,
                    product.name,
                    product.currentStock + " " + product.unit,
                    status
            );
        }
    }

    private void handleCreateProduct() {
        System.out.println();
        System.out.println("--- THÊM MẶT HÀNG MỚI ---");
        System.out.print("Tên mặt hàng: ");
        String name = scanner.nextLine();
        System.out.print("Đơn vị tính (Kg, Lít, Chai...): ");
        String unit = scanner.nextLine();
        System.out.print("Mức tồn kho tối thiểu: ");
        BigDecimal minStock = new BigDecimal(scanner.nextLine());

        CreateProductRequest request = new CreateProductRequest(UUID.randomUUID(), name, unit, minStock);
        productService.createNewProduct(request);
    }

    private void handleTransaction(TicketType type) {
        List<ProductResponse> products = productService.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("Kho chưa có mặt hàng nào. Hãy thêm mặt hàng trước.");
            return;
        }

        showInventoryReport();
        System.out.print("Chọn STT mặt hàng: ");
        int productIndex = Integer.parseInt(scanner.nextLine()) - 1;
        if (productIndex < 0 || productIndex >= products.size()) {
            System.out.println("STT không hợp lệ.");
            return;
        }

        System.out.print("Nhập số lượng: ");
        BigDecimal quantity = new BigDecimal(scanner.nextLine());
        System.out.print("Ghi chú: ");
        String note = scanner.nextLine();

        String prefix = type == TicketType.IMPORT ? "PN-" : "PX-";
        String ticketCode = prefix + System.currentTimeMillis() % 100000;

        Map<UUID, BigDecimal> items = new HashMap<>();
        items.put(products.get(productIndex).id, quantity);

        TransactionRequest request = new TransactionRequest(ticketCode, type, note, items);
        inventoryService.processTransaction(request);
    }
}
