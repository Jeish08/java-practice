import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Duck d1 = new Duck("Donald", 3);
        Duck d2 = new Duck("ponky", 2);
        ArrayList<Flyable> birds = new ArrayList<>();
        for (Flyable bird : birds) {
            bird.fly();
        }
        d1.eat();
        d1.fly();
        d2.eat();
        d2.fly();
    }
}