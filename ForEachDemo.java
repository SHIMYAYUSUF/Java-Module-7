import java.util.*;

public class ForEachDemo {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Arun");
        names.add("Priya");
        names.add("Kumar");
        names.add("Divya");

        names.forEach(name -> System.out.println(name));
    }
}