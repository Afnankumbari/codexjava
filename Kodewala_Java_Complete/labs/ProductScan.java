import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class ProductScan {
    public static void main(String[] args) {
        String[] products = {"tv", "apple15", "apple16", "bag", "apple16"};
        int first = -1, count = 0;
        for (int i = 0; i < products.length; i++) {
            if ("apple16".equals(products[i])) {
                first = i;
                break;
            }
        }
        for (String p : products) {
            if (p == null || p.startsWith("apple")) continue;
            count++;
        }
        System.out.println(first + " / " + count);
    }
}
