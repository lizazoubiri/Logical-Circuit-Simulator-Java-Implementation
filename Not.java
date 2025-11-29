class Not extends ComponentWithInputAndOutput {

    Not() {
        super(1); // une seule entrée
    }

    void changeState() {
        int s0;

        // Lire l'entrée
        if (getInput(0) == null)
            s0 = State.INVALID;
        else
            s0 = getInput(0).getState();

        // Logique du NOT
        if (s0 == State.INVALID)
            setState(State.INVALID);
        else if (s0 == State.ONE)
            setState(State.ZERO);
        else
            setState(State.ONE);
    }
}
