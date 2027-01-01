import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class TrackOrder {
    static String trackOrder(int id) {
        return switch (id) {
            case 101 -> "Packed";
            case 102 -> "Shipped";
            default -> "Unknown";
        };
    }
    public static void main(String[] args) {
        String raw = args.length == 0 ? "102" : args[0];
        try {
            int id = Integer.parseInt(raw.trim());
            System.out.println(trackOrder(id));
        } catch (NumberFormatException ex) {
            System.out.println("Enter a valid integer");
        }
    }
}
