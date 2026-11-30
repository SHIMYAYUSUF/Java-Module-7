interface College {

    void display();

    default void show() {
        System.out.println("Welcome to Java 8");
    }
}

public class DefaultMethodDemo implements College {

    public void display() {
        System.out.println("College Student Details");
    }

    public static void main(String[] args) {

        DefaultMethodDemo obj = new DefaultMethodDemo();

        obj.display();

        obj.show();
    }
}