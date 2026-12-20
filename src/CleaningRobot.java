public class CleaningRobot extends Robot {
    private final int energyPerArea;
    private int battery;
    private int areasCleaned;

    public CleaningRobot(String name, int energyPerArea) {
        super(name);
        this.energyPerArea = energyPerArea;
        this.battery = 100;
        this.areasCleaned = 0;
    }

    @Override
    public void work(int amount) {
        if (!canWork(amount)) {
            return;
        }
        int needed = amount * energyPerArea;
        if (needed > battery) {
            System.out.println(getName() + " not enough battery");
            return;
        }
        battery -= needed;
        areasCleaned += amount;
        System.out.println(getName() + " cleaned " + amount + " area(s)");
    }

    @Override
    public int getCompletedTasks() {
        return areasCleaned;
    }

    @Override
    public void printStatus() {
        System.out.println(getName() + ": " + areasCleaned + " areas, battery: " + battery);
    }
}