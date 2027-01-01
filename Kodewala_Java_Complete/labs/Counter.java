import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class Counter {
    public static void main(String[] args) throws Exception {
        AtomicInteger stock = new AtomicInteger(1);
        Callable<Boolean> buy = () -> stock.compareAndSet(1, 0);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Boolean> a = pool.submit(buy);
            Future<Boolean> b = pool.submit(buy);
            int sold = (a.get() ? 1 : 0) + (b.get() ? 1 : 0);
            System.out.println("Sold " + sold + ", remaining " + stock.get());
        } finally { pool.shutdown(); }
    }
}
