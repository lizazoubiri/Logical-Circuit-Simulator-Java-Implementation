class Led extends ComponentWithInput {
    private String name;

    Led(String name) {
        super(1);
        this.name = name;
    }

    void changeState() {
        int state0;
        if (getInput(0) == null)
            state0 = State.INVALID;
        else
            state0 = getInput(0).getState();
        System.out.println("Led " + name + ":" + state0);
    }
}