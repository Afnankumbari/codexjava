import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class PaymentDemo {
    interface Payment { String pay(int amount); }
    static class Upi implements Payment {
        public String pay(int amount) { return "UPI " + amount; }
    }
    static class Card implements Payment {
        public String pay(int amount) { return "Card " + amount; }
    }
    static void process(Payment p) { System.out.println("General " + p.pay(100)); }
    static void process(Upi p) { System.out.println("Specific " + p.pay(100)); }
    public static void main(String[] args) {
        Payment p = new Upi();
        process(p);
        process(new Upi());
        process(new Card());
        process(amount -> "Wallet " + amount);
    }
}
