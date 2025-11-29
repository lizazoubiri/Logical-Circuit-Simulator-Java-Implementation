import java.util.ArrayList;

abstract class ComponentWithInputAndOutput extends ComponentWithInput implements ComponentWithOutput {
    private ArrayList<ComponentWithInput> outputs = new ArrayList<ComponentWithInput>();

    ComponentWithInputAndOutput(int arity) {
        super(arity);
    }

    public void linksTo(ComponentWithInput component, int inputNumber) {
        component.setInput(inputNumber, this);
        outputs.add(component);
        component.update();
    }

    public void linksTo(ComponentWithInput component) {
        linksTo(component, 0);
    }

    public void update() {
        super.update();
        for (ComponentWithInput component : outputs)
            component.update();
    }
}