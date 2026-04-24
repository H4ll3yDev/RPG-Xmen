package sistema;

import modelo.Enemigo;
import modelo.Personaje;
import personajes.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

	private final Scanner scanner;
	private final Inventario inventario;
    private final Combate combate;
    private final Minijuegos minijuegos;
    private final ArrayList<Camino> caminos;
    private final ArrayList<Personaje> rostersCompleto;
    private final ArrayList<Personaje> equipoActivo;
    private final ArrayList<Personaje> personajesReclutados;

    public Menu(Scanner scanner, Inventario inventario, ArrayList<Personaje> roster) {
        this.scanner = scanner;
        this.inventario = inventario;
        this.combate = new Combate(scanner, inventario);
        this.minijuegos = new Minijuegos(scanner);
        this.rostersCompleto = roster;
        this.equipoActivo = new ArrayList<>();
        this.personajesReclutados = new ArrayList<>();
        this.caminos = inicializarCaminos();

        for (int i = 0; i < Math.min(3, rostersCompleto.size()); i++) {
            equipoActivo.add(rostersCompleto.get(i));
        }
    }

    private ArrayList<Camino> inicializarCaminos() {
        ArrayList<Camino> lista = new ArrayList<>();
        lista.add(new Camino("Laboratorio Alkali", "Instalación secreta donde crean supersoldados mutantes."));
        lista.add(new Camino("Isla de Genosha", "Refugio de mutantes gobernado por Magneto."));
        lista.add(new Camino("Torre Arma X", "Centro de operaciones del Programa Arma X."));
        lista.add(new Camino("Ciudadela Oscura", "Base de operaciones de fuerzas desconocidas."));
        return lista;
    }

    public boolean mostrarMenu() {
        boolean juegoActivo = true;
        boolean victoriaFinal = false;

        while (juegoActivo) {
            mostrarCabecera();
            boolean tieneXavier = equipoTieneXavier();
            int maxOpcion = tieneXavier ? 5 : 4;

            System.out.println("\n1. Gestionar equipo");
            System.out.println("2. Elegir camino");
            System.out.println("3. Inventario");
            System.out.println("4. Usar objeto");
            if (tieneXavier) System.out.println("5. Usar Cerebro (Solo Xavier)");

            int opcion = leerOpcion(1, maxOpcion);

            switch (opcion) {
                case 1 -> gestionarEquipo();
                case 2 -> {
                    boolean resultado = elegirCamino();
                    if (resultado && todosLosCaminosCompletados()) {
                        victoriaFinal = combateFinal();
                        juegoActivo = false;
                    }
                    if (!hayEquipoVivo()) juegoActivo = false;
                }
                case 3 -> inventario.mostrarInventario();
                case 4 -> usarObjetoDelInventario();
                case 5 -> Cerebro.usar(obtenerXavier(), caminos);
                default -> System.out.println("Ese numero no");
            }
        }
        return victoriaFinal;
    }

    private void usarObjetoDelInventario() {
        // Comprobar si hay algún objeto
        boolean hayObjetos = false;
        for (int i = 0; i < 4; i++) {
            if (inventario.tieneObjeto(i)) { hayObjetos = true; break; }
        }
        if (!hayObjetos) {
            System.out.println("No tienes objetos ahora mismo.");
            return;
        }

        // Mostrar solo los objetos disponibles
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║        USAR OBJETO           ║");
        System.out.println("╚══════════════════════════════╝");
        ArrayList<Integer> tiposDisponibles = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            if (inventario.tieneObjeto(i)) {
                tiposDisponibles.add(i);
                System.out.printf("  [%d] %-22s | Stock: %d%n",
                        tiposDisponibles.size(), inventario.getNombre(i), inventario.getCantidad(i));
            }
        }
        System.out.println("  [0] Cancelar");
        int op = leerOpcion(0, tiposDisponibles.size());
        if (op == 0) return;

        int tipo = tiposDisponibles.get(op - 1);

        // El Revivir actúa sobre caídos; el resto sobre vivos
        ArrayList<Personaje> objetivos = (tipo == Inventario.REVIVIR)
                ? obtenerPersonajesCaidos()
                : obtenerPersonajesVivos();

        if (objetivos.isEmpty()) {
            System.out.println("No hay personajes válidos para usar ese objeto.");
            return;
        }

        System.out.println("\n¿A quién se lo aplicas?");
        for (int i = 0; i < objetivos.size(); i++) {
            System.out.println("  [" + (i + 1) + "] " + objetivos.get(i).mostrarEstado());
        }
        int posObj = leerOpcion(1, objetivos.size()) - 1;
        Personaje objetivo = objetivos.get(posObj);

        inventario.usarObjeto(tipo);
        aplicarEfectoObjeto(tipo, objetivo);
    }

    private ArrayList<Personaje> obtenerPersonajesVivos() {
        ArrayList<Personaje> vivos = new ArrayList<>();
        for (Personaje p : equipoActivo) {
            if (p.isVivo()) vivos.add(p);
        }
        return vivos;
    }

    private ArrayList<Personaje> obtenerPersonajesCaidos() {
        ArrayList<Personaje> caidos = new ArrayList<>();
        for (Personaje p : equipoActivo) {
            if (!p.isVivo()) caidos.add(p);
        }
        return caidos;
    }

    private void aplicarEfectoObjeto(int tipo, Personaje p) {
        switch (tipo) {
            case Inventario.POCIMA_VIDA    -> { p.curar(50);          System.out.println(p.getNombre() + " recupera 50 de vida."); }
            case Inventario.POCIMA_ATAQUE  -> { p.aumentarAtaque(15);  System.out.println(p.getNombre() + " gana +15 de ataque."); }
            case Inventario.POCIMA_DEFENSA -> { p.aumentarDefensa(10); System.out.println(p.getNombre() + " gana +10 de defensa."); }
            case Inventario.REVIVIR        -> { p.curar(30);           System.out.println(p.getNombre() + " revive con 30 de vida."); }
        }
    }

    // ── El resto de métodos sin cambios ──────────────────────────────────────

    private void gestionarEquipo() {
        boolean gestionando = true;
        while (gestionando) {
            System.out.println("\n╔══════════════════════════════════╗");
            System.out.println("║        GESTIÓN DE EQUIPO         ║");
            System.out.println("╚══════════════════════════════════╝");
            System.out.println("-- Equipo activo (máx 3) --");
            for (int i = 0; i < equipoActivo.size(); i++) {
                System.out.println((i + 1) + ". " + equipoActivo.get(i).mostrarEstado());
            }

            ArrayList<Personaje> disponibles = personajesDisponibles();
            if (!disponibles.isEmpty()) {
                System.out.println("\n-- Disponibles para añadir --");
                for (int i = 0; i < disponibles.size(); i++) {
                    System.out.println((i + 1) + ". " + disponibles.get(i).mostrarEstado());
                }
                System.out.println("\n1. Cambiar personaje del equipo" + "\n2. Volver");
                int op = leerOpcion(1, 2);
                if (op == 1) intercambiarPersonaje(disponibles);
            } else {
                System.out.println("No hay personajes disponibles para intercambio.");
                gestionando = false;
            }
            gestionando = false;
        }
    }

    private void intercambiarPersonaje(ArrayList<Personaje> disponibles) {
        System.out.print("\n¿Qué mutante deseas cambiar? (Elegir posición entre 1-" + equipoActivo.size() + "): ");
        int posEquipo = leerOpcion(1, equipoActivo.size()) - 1;
        System.out.print("\n¿Con qué personaje disponible? (1-" + disponibles.size() + "): ");
        int posDisp = leerOpcion(1, disponibles.size()) - 1;

        Personaje sale = equipoActivo.get(posEquipo);
        Personaje entra = disponibles.get(posDisp);

        equipoActivo.set(posEquipo, entra);
        if (!rostersCompleto.contains(entra)) {
            rostersCompleto.add(entra);
        }
        System.out.println(sale.getNombre() + " se retira del grupo. " + entra.getNombre() + " Lo sustituye.");
    }

    private boolean elegirCamino() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║       ¡ELIGE UN CAMINO!      ║");
        System.out.println("╚══════════════════════════════╝");
        for (int i = 0; i < caminos.size(); i++) {
            Camino c = caminos.get(i);
            String estado = c.isCompletado() ? " [COMPLETADO]" : "";
            System.out.printf("%d. %-22s - %s%s%n", i + 1, c.getNombre(), c.getDescripcion(), estado);
        }
        System.out.println("0. Volver");
        int op = leerOpcion(0, caminos.size());
        if (op == 0) return false;

        Camino elegido = caminos.get(op - 1);

        if (elegido.isCompletado()) {
            if (inventario.estaLleno()) {
                System.out.println("El inventario está lleno. No puedes seguir jugando el minijuego.");
            } else {
                System.out.println("Este camino ya está limpio. ¿Quieres intentar el minijuego para obtener un objeto?");
                boolean gano = minijuegos.jugar();
                if (gano) System.out.println(inventario.agregarObjetoAleatorio());
                else System.out.println("No has conseguido ningún objeto esta vez.");
            }
            return false;
        }

        ArrayList<Enemigo> enemigos = elegido.getEnemigosActivos();
        if (enemigos.isEmpty()) {
            System.out.println("No quedan enemigos en este camino.");
            elegido.marcarCompletado();
            return true;
        }

        boolean victoria = combate.iniciar(equipoActivo, enemigos);
        if (victoria) procesarVictoriaCamino(elegido, enemigos);
        return victoria;
    }

    private void procesarVictoriaCamino(Camino camino, ArrayList<Enemigo> enemigos) {
        camino.marcarCompletado();
        for (Enemigo e : enemigos) {
            if (!e.isVivo() && e.isUnibleAlEquipo()) {
                System.out.println("\n" + e.getNombre() + " ha sido derrotado.");
                System.out.print("¿Quieres reclutar a este personaje? (1=Sí / 2=No): ");
                int op = leerOpcion(1, 2);
                if (op == 1) {
                    Personaje aliado = e.convertirAliado();
                    if (aliado != null) {
                        personajesReclutados.add(aliado);
                        rostersCompleto.add(aliado);
                        System.out.println(aliado.getNombre() + " se une a las filas de los X-Men.");
                    }
                }
            }
        }
    }

    private boolean combateFinal() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  ¡APOCALIPSIS EMERGE DE LAS SOMBRAS! ║");
        System.out.println("╚══════════════════════════════════════╝");
        ArrayList<Enemigo> boss = new ArrayList<>();
        boss.add(new FB_Apocalipsis());
        return combate.iniciar(equipoActivo, boss);
    }

    private boolean todosLosCaminosCompletados() {
        for (Camino c : caminos) {
            if (!c.isCompletado()) return false;
        }
        return true;
    }

    private boolean hayEquipoVivo() {
        for (Personaje p : equipoActivo) {
            if (p.isVivo()) return true;
        }
        return false;
    }

    private boolean equipoTieneXavier() {
        for (Personaje p : equipoActivo) {
            if (p instanceof A_Xavier && p.isVivo()) return true;
        }
        return false;
    }

    private Personaje obtenerXavier() {
        for (Personaje p : equipoActivo) {
            if (p instanceof A_Xavier) return p;
        }
        return null;
    }

    private ArrayList<Personaje> personajesDisponibles() {
        ArrayList<Personaje> disponibles = new ArrayList<>();
        for (Personaje p : rostersCompleto) {
            if (!equipoActivo.contains(p)) disponibles.add(p);
        }
        return disponibles;
    }

    private void mostrarCabecera() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║     X-MEN: MENÚ PRINCIPAL    ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.println("Equipo activo: \n");
        for (Personaje p : equipoActivo) {
            System.out.println("  - " + p.mostrarEstado());
        }
    }

    private int leerOpcion(int min, int max) {
        int opcion;
        while (true) {
            System.out.print("\nOpción (" + min + "-" + max + "): ");
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
                if (opcion >= min && opcion <= max) return opcion;
            } else {
                scanner.next();
            }
            System.out.println("Opción no válida. Por favor, elige una de las opciones propuestas (" + min + "-" + max + ").");
        }
    }
}