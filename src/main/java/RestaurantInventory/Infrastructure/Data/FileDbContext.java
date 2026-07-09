package RestaurantInventory.Infrastructure.Data;

import RestaurantInventory.Domain.Entities.InventoryTicket;
import RestaurantInventory.Domain.Entities.Product;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class FileDbContext {
    public static List<Product> products = new ArrayList<>();
    public static List<InventoryTicket> tickets = new ArrayList<>();

    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(Instant.class, (JsonSerializer<Instant>) (src, typeOfSrc, context) -> context.serialize(src.toString()))
            .registerTypeAdapter(Instant.class, (JsonDeserializer<Instant>) (json, typeOfT, context) -> Instant.parse(json.getAsString()))
            .setPrettyPrinting()
            .create();

    private static final String PRODUCT_FILE = "products.json";
    private static final String TICKET_FILE = "tickets.json";

    private FileDbContext() {
    }

    public static void loadData() {
        products = loadFromFile(PRODUCT_FILE, new TypeToken<ArrayList<Product>>() {}.getType());
        tickets = loadFromFile(TICKET_FILE, new TypeToken<ArrayList<InventoryTicket>>() {}.getType());
        System.out.println("Đã tải dữ liệu từ file.");
    }

    public static void saveProducts() {
        saveToFile(PRODUCT_FILE, products);
    }

    public static void saveTickets() {
        saveToFile(TICKET_FILE, tickets);
    }

    private static <T> List<T> loadFromFile(String fileName, Type type) {
        File file = new File(fileName);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(file)) {
            List<T> data = gson.fromJson(reader, type);
            return data == null ? new ArrayList<>() : data;
        } catch (IOException e) {
            System.out.println("Lỗi đọc file " + fileName + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private static void saveToFile(String fileName, Object data) {
        try (Writer writer = new FileWriter(fileName)) {
            gson.toJson(data, writer);
        } catch (IOException e) {
            System.out.println("Lỗi ghi file " + fileName + ": " + e.getMessage());
        }
    }
}