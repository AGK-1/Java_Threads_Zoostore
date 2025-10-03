package Zoo;

public class Rabbit extends Animal{
    public Rabbit(FoodStore store) {
        super("🐇 Dovşan", store);
    }

    @Override
    public void eat() {
        store.eatFood(name);
    }
}
