package Zoo;

public abstract class Animal implements Runnable{

    FoodStore store;
    String name;

    public Animal(String name, FoodStore store) {
        this.name = name;
        this.store = store;
    }
    public abstract void eat();
   // public abstract void eat();

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            eat();
            try {
                Thread.sleep((int) (Math.random() * 1000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


//    MyThread t1 = new MyThread();
//        t1.start(); //
    // → thread olaraq işləyir, heyvan təkrar-təkrar yem yeməyə çalışır.



}
