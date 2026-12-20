public class ControlStation {
    private final Robot[] robots;
    private int selectedIndex = 0;

    private final Button powerButton = new Button("Power");
    private final Button nextButton = new Button("Next");
    private final Dial workDial = new Dial("Work");

    public ControlStation(Robot[] robots) {
        this.robots = robots;

        powerButton.setOnPressListener(() -> getSelectedRobot().togglePower());

        nextButton.setOnPressListener(new Button.OnPressListener() {
            @Override
            public void onPress() {
                selectedIndex = (selectedIndex + 1) % ControlStation.this.robots.length;
                System.out.println("Selected: " + getSelectedRobot().getName());
            }
        });

        workDial.setOnDialListener(new Dial.OnDialListener() {
            @Override
            public void onPress() {
                getSelectedRobot().work(1);
            }

            @Override
            public void onRotate(int amount) {
                getSelectedRobot().work(amount);
            }
        });
    }

    public Robot getSelectedRobot() {
        return robots[selectedIndex];
    }

    public Dial getWorkDial() {
        return workDial;
    }

    public Control[] getControls() {
        return new Control[] { powerButton, nextButton, workDial };
    }

    public void printStatus() {
        int total = 0;
        for (Robot r : robots) {
            r.printStatus();
            total += r.getCompletedTasks();
        }
        System.out.println("Total completed: " + total);
    }
}