import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class OrderEvents {
    record Event(String eventId, int orderId, int units) {}
    public static void main(String[] args) {
        Set<String> processed = new HashSet<>();
        Map<Integer,Integer> totals = new TreeMap<>();
        for (Event e : List.of(new Event("a",101,2), new Event("a",101,2),
                               new Event("b",101,3))) {
            if (!processed.add(e.eventId())) continue;
            totals.merge(e.orderId(), e.units(), Integer::sum);
        }
        System.out.println(totals);
    }
}
