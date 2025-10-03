package Zoo;

public class FoodStore {
    private volatile int foodCount;

    public FoodStore(int foodCount) {
        this.foodCount = foodCount;
    }

    int getFoodCount() {
        return foodCount;
    }

    public synchronized void addFood(int amount, String caretaker) {
        foodCount += amount;
        System.out.println(caretaker + " anbara " + amount + " yem əlavə etdi. Cəmi yem: " + foodCount);
    }

    public synchronized void eatFood(String animal) {
        if (foodCount > 0) {
            foodCount--;
            System.out.println(animal + " yem yedi. Qalan yem: " + foodCount);
        } else {
            System.out.println(animal + " üçün yem tapılmadı! ");
        }
    }
}
