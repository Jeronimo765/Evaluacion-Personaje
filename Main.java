import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del ogro: ");
        String nombreOgro = sc.nextLine();
        System.out.print("Ingrese la habilidad del ogro: ");
        String habilidadOgro = sc.nextLine();
        System.out.print("Ingrese cuándo el ogro devora: ");
        String devorarOgro = sc.nextLine();

        Ogro ogro = new Ogro(nombreOgro, habilidadOgro, devorarOgro);

 
        System.out.println();

        System.out.print("Ingrese el nombre del dragón: ");
        String nombreDragon = sc.nextLine();
        System.out.print("Ingrese la habilidad del dragón: ");
        String habilidadDragon = sc.nextLine();
        System.out.print("Ingrese cuándo el dragón vota fuego: ");
        String votaFuegoDragon = sc.nextLine();

        Dragon dragon = new Dragon(nombreDragon, habilidadDragon, votaFuegoDragon);

        dragon.mostrarInformacionPersonaje();
        dragon.superPoder();
        ogro.mostrarInformacionPersonaje();
        ogro.superPoder();

        sc.close();
    }
}
