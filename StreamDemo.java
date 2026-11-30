import java.util.*;

public class StreamDemo {

    public static void main(String[] args) {

        List<Integer> marks =
                Arrays.asList(45, 80, 35, 90, 60);

        System.out.println("Marks above 50:");

        marks.stream()
             .filter(mark -> mark > 50)
             .forEach(System.out::println);
    }
}