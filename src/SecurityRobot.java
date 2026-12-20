public class SecurityRobot extends Robot {
    private int zonesScanned;

    public SecurityRobot(String name) {
        super(name);
    }

    @Override
    public void work(int amount) {
        if (!canWork(amount)) {
            return;
        }
        zonesScanned += amount;
        System.out.println(getName() + " scanned " + amount + " zone(s)");
    }

    @Override
    public int getCompletedTasks() {
        return zonesScanned;
    }

    @Override
    public void printStatus() {
        System.out.println(getName() + ": " + zonesScanned + " zones");
    }
}