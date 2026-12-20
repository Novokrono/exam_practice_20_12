public abstract class Robot {
    private final String name;
    private boolean active;

    public Robot(String name) {
        this.name = name;
        this.active = false;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public void togglePower() {
        active = !active;
        System.out.println(name + (active ? " ON" : " OFF"));
    }

    public abstract void work(int amount);

    public abstract int getCompletedTasks();

    public abstract void printStatus();

    protected boolean canWork(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return false;
        }
        if (!active) {
            System.out.println(name + " is OFF");
            return false;
        }
        return true;
    }
}