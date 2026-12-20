public abstract class Control {
    private final String name;

    public Control(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void press();
}