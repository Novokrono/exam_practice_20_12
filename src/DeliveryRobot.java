public class DeliveryRobot extends Robot {
    private final int capacity;
    private int delivered;

    public DeliveryRobot(String name, int capacity) {
        super(name);
        this.capacity = capacity;
        this.delivered = 0;
    }

    @Override
    public void work(int amount) {
        if (!canWork(amount)) {
            return;
        }
        if (amount > capacity) {
            System.out.println(getName() + " capacity exceeded");
            return;
        }
        delivered += amount;
        System.out.println(getName() + " delivered " + amount + " package(s)");
    }

    @Override
    public int getCompletedTasks() {
        return delivered;
    }

    @Override
    public void printStatus() {
        System.out.println(getName() + ": " + delivered + " packages");
    }
}