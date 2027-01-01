import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class StringPool {
    public static void main(String[] args) {
        String literal = "Kodewala";
        String a = new String(literal), b = new String(literal);
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a.intern() == literal);
        a.concat(" Academy");
        System.out.println(a);
        StringBuilder label = new StringBuilder(a);
        String snapshot = label.toString();
        label.append(" Academy");
        System.out.println(snapshot + " | " + label);
    }
}
