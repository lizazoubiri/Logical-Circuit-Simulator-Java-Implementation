class Or extends ComponentWithInputAndOutput {

    Or() {
        super(2); // La porte OR a 2 entrées
    }

    void changeState() {
        int state0, state1;

        // Lecture entrée 0
        if (getInput(0) == null)
            state0 = State.INVALID;
        else
            state0 = getInput(0).getState();

        // Lecture entrée 1
        if (getInput(1) == null)
            state1 = State.INVALID;
        else
            state1 = getInput(1).getState();

        // Logique du OR
        if (state0 == State.INVALID || state1 == State.INVALID)
            setState(State.INVALID);
        else if (state0 == State.ONE || state1 == State.ONE)
            setState(State.ONE);
        else
            setState(State.ZERO);
    }
}
