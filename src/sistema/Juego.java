package sistema;

import modelo.Personaje;
import personajes.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Juego {

    private final Scanner scanner;
    private final Inventario inventario;
    private final ArrayList<Personaje> rosterCompleto;

    public Juego() {
        this.scanner = new Scanner(System.in);
        this.inventario = new Inventario();
        this.rosterCompleto = new ArrayList<>();
        inicializarRoster();
    }

    private void inicializarRoster() {
        // Aliados base disponibles desde el inicio
        rosterCompleto.add(new A_Lobezno());
        rosterCompleto.add(new A_Xavier());
        rosterCompleto.add(new A_NightCrawler());
        rosterCompleto.add(new A_Cyclope());
    }

    public void iniciar() {
        mostrarPantallaBienvenida();
        Menu menu = new Menu(scanner, inventario, rosterCompleto);
        boolean victoria = menu.mostrarMenu();
        mostrarPantallaFinal(victoria);
        scanner.close();
    }

    private void mostrarPantallaBienvenida() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         X-MEN: LA ÚLTIMA BATALLA         ║");
        System.out.println("║   Los mutantes necesitan tus decisiones  ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("\nLa amenaza de Apocalipsis se cierne sobre el mundo.");
        System.out.println("Forma tu equipo, elige tus caminos y derrota al enemigo final.\n");
        System.out.println("Pulsa ENTER para comenzar...");
        scanner.nextLine();
    }

    private void mostrarPantallaFinal(boolean victoria) {
        System.out.println("\n╔══════════════════════════════════════════╗");
        if (victoria) {
            System.out.println("║   ✦ ¡VICTORIA! Los X-Men han salvado    ║");
            System.out.println("║        al mundo de Apocalipsis.          ║");
        } else {
            System.out.println("║   ✦ DERROTA. Los X-Men han caído.        ║");
            System.out.println("║     Apocalipsis domina el mundo...        ║");
        }
        System.out.println("║        GRACIAS POR JUAGAR!!!             ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
