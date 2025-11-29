abstract class ComponentWithInput extends Component {
    private Component[] inputs;

    ComponentWithInput(int arity) {
        inputs = new Component[arity];
    }

    Component getInput(int inputNumber) {
        return inputs[inputNumber];
    }

    void setInput(int inputNumber, Component input) {
        inputs[inputNumber] = input;
    }

    void update() {
        changeState();
    }

    abstract void changeState();
}