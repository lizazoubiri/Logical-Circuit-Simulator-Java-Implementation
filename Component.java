abstract class Component {
    public static ConstantInput ZERO = new ConstantInput(0);
    public static ConstantInput ONE = new ConstantInput(1);
    private int state = State.INVALID;

    int getState() {
        return state;
    }

    void setState(int state) {
        this.state = state;
    }
}