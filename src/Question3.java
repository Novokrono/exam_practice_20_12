public class Question3 {
    public static void main(String[] args) {
        DeliveryRobot r = new DeliveryRobot("R1", 5);
        Button b = new Button("Work");

        b.setOnPressListener(() -> r.work(2));

        r.togglePower();
        b.press();

        b.setOnPressListener(() -> r.work(4));

        b.press();
        r.togglePower();
        b.press();

        r.printStatus();
    }
}

