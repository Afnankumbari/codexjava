import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class TicketDiscount {
    // Whole paise. Fractional paise round down by policy.
    static long discount(long subtotal, int tickets) {
        if (subtotal < 0 || tickets < 0) throw new IllegalArgumentException();
        int rate = tickets >= 6 ? 15 : tickets >= 3 ? 10 : 0;
        if (rate == 0) return 0;
        return Math.min(30_000L, Math.multiplyExact(Math.min(subtotal, 300_000L), rate) / 100);
    }
    public static void main(String[] args) {
        for (int n : new int[]{2, 3, 5, 6})
            System.out.println(n + " tickets -> " + discount(100_000, n) + " paise");
        System.out.println("Capped -> " + discount(788_400, 6));
        if (discount(Long.MAX_VALUE, 6) != 30_000) throw new AssertionError();
    }
}
