public class Dial extends Control {
    public interface OnDialListener {
        void onPress();
        void onRotate(int amount);
    }

    private OnDialListener listener;

    public Dial(String name) {
        super(name);
    }

    public void setOnDialListener(OnDialListener listener) {
        this.listener = listener;
    }

    @Override
    public void press() {
        if (listener != null) {
            listener.onPress();
        }
    }

    public void rotate(int amount) {
        if (listener != null) {
            listener.onRotate(amount);
        }
    }
}