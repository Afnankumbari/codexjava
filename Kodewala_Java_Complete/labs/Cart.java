import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class Cart {
    record Product(int id, String name) {}
    public static void main(String[] args) {
        Map<Product,Integer> units = new LinkedHashMap<>();
        for (Product p : List.of(new Product(1,"Phone"), new Product(2,"TV"),
                                 new Product(1,"Phone")))
            units.merge(p, 1, Integer::sum);
        units.forEach((p, n) -> System.out.println(p.name() + " x " + n));
        List<Integer> ids = new ArrayList<>(List.of(2, 0, 1));
        ids.remove(Integer.valueOf(0));
        System.out.println(ids);
    }
}
