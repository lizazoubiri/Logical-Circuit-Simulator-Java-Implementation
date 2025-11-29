interface ComponentWithOutput {
    void linksTo(ComponentWithInput component, int inputNumber);// sa sortie va dans lentre x de lautre coposant

    void linksTo(ComponentWithInput component);// se connecter a lentré 0 par defaut
}