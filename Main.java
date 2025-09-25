public class Main {
    public static void main(String[] args) {

        Ogro ogro = new Ogro("Shrek", "Gran fuerza", "cuando tiene hambre");
        ogro.mostrarInformacionPersonaje();
        ogro.superPoder();

        Dragon dragon = new Dragon("Dragón Rojo", "Volar alto", "está enojado");
        dragon.mostrarInformacionPersonaje();
        dragon.superPoder();
    }
}
