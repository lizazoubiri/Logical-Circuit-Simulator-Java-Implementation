public class MonCircuit {
    public static void main(String[] args) {
        And and = new And(); // nouvelle porte ET
        Or or = new Or(); // nouvelle porte OU
        Not not = new Not(); // nouvelle porte NON
        Led led = new Led("A"); // nouvelle led
        and.linksTo(led); // lie la sortie du ET vers l’entree de la led
        ConstantInput.ONE.linksTo(and, 0); // valeur un en 1ere entree du ET
        not.linksTo(and, 1); // sortie du NON en 2e entree du ET
        or.linksTo(not); // sortie du OU en entree du NON
        ConstantInput.ZERO.linksTo(or, 0); // valeur zero en 1ere entree du OU
        ConstantInput.ONE.linksTo(or, 1); // valeur un en 2e entree du OU
    }
}