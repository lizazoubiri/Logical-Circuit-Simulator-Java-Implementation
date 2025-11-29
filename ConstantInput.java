class ConstantInput extends Component implements ComponentWithOutput {
    private ComponentWithOutput delegate = new Not();

    ConstantInput(int value) {
        ((Component) delegate).setState(value);
    }

    @Override
    public void linksTo(ComponentWithInput component, int inputNumber) {
        delegate.linksTo(component, inputNumber);
    }

    @Override
    public void linksTo(ComponentWithInput component) {
        delegate.linksTo(component);
    }
}