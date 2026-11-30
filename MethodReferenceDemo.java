import java.util.*;

public class MethodReferenceDemo {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Arun");
        names.add("Priya");
        names.add("Kumar");

        names.forEach(System.out::println);
    }
}