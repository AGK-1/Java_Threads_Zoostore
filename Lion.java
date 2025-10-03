package Zoo;

public class Lion extends Animal {

    public Lion(FoodStore store) {
        super("🦁 Aslan", store);
    }


    @Override
    public void eat() {
        store.eatFood(name);
    }
}
