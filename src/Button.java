public class Button extends Control {
    public interface OnPressListener {
        void onPress();
    }

    private OnPressListener listener;

    public Button(String name) {
        super(name);
    }

    public void setOnPressListener(OnPressListener listener) {
        this.listener = listener;
    }

    @Override
    public void press() {
        if (listener != null) {
            listener.onPress();
        }
    }
}