package Zoo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        FoodStore store = new FoodStore(10);

        Lion lion = new Lion(store);
        Monkey monkey = new Monkey(store);
        Rabbit rabbit = new Rabbit(store);
        Caretaker caretaker = new Caretaker(store);

        ExecutorService executor = Executors.newFixedThreadPool(4);
        executor.execute(lion);
        executor.execute(monkey);
        executor.execute(rabbit);
        executor.execute(caretaker);



        executor.shutdown();
    }
}
