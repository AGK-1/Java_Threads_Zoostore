package Zoo;

public class Caretaker implements Runnable {
    private FoodStore store;

    public Caretaker(FoodStore store) {
        this.store = store;
    }

    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            store.addFood(5, "👨‍🌾 Baxıcı");
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
