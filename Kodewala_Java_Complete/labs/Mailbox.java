import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class Mailbox {
    static class Slot {
        private Integer item;
        synchronized void put(int n) throws InterruptedException {
            while (item != null) wait();
            item = n;
            notifyAll();
        }
        synchronized int take() throws InterruptedException {
            while (item == null) wait();
            int value = item;
            item = null;
            notifyAll();
            return value;
        }
    }
    public static void main(String[] args) throws Exception {
        Slot s = new Slot();
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Void> writer = pool.submit(() -> {
                for (int i = 1; i <= 3; i++) s.put(i);
                return null;
            });
            Future<Integer> reader = pool.submit(() -> s.take() + s.take() + s.take());
            System.out.println(reader.get(5, TimeUnit.SECONDS));
            writer.get(5, TimeUnit.SECONDS);
        } finally { pool.shutdownNow(); }
    }
}
