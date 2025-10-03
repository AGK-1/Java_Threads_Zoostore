package Zoo;

public class VipFeedingRoom {


    static synchronized void feedVip(String animal){
        System.out.println("Animal " + animal + " entered VIP feeding ");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("✅ " + animal + " finished VIP feeding");
    }
}
