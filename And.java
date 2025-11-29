class And extends ComponentWithInputAndOutput {
    And() {
        super(2);
    }

    void changeState() {
        int state0, state1;
        if (getInput(0) == null)
            state0 = State.INVALID;
        else
            state0 = getInput(0).getState();
        if (getInput(1) == null)
            state1 = State.INVALID;
        else
            state1 = getInput(1).getState();
        if (state0 == State.INVALID || state1 == State.INVALID)
            setState(State.INVALID);
        else if (state0 == State.ZERO || state1 == State.ZERO)
            setState(State.ZERO);
        else
            setState(State.ONE);
    }
}