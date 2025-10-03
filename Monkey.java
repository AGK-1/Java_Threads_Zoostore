package Zoo;

public class Monkey extends Animal{
    public Monkey(FoodStore store) {
        super("🐵 Meymun", store);
    }

    @Override
    public void eat() {
        store.eatFood(name);
    }
}
