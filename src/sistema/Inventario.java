package sistema;

import java.util.ArrayList;

public class Inventario {

    // Capacidad máxima de cada tipo de objeto
    private static final int MAX_POR_OBJETO = 5;

    // Índices de los objetos
    public static final int POCIMA_VIDA    = 0;
    public static final int POCIMA_ATAQUE  = 1;
    public static final int POCIMA_DEFENSA = 2;
    public static final int REVIVIR        = 3;

    private final String[] nombres    = {"Pócima de Vida", "Pócima de Ataque", "Pócima de Defensa", "Revivir"};
    private final String[] descripciones = {
        "Cura 50 de vida a un personaje",
        "Aumenta 15 de ataque a un personaje",
        "Aumenta 10 de defensa a un personaje",
        "Revive a un personaje caído con 30 de vida"
    };
    private final int[] cantidades = new int[4];

    public boolean agregarObjeto(int tipo) {
        if (tipo < 0 || tipo > 3) return false;
        if (cantidades[tipo] >= MAX_POR_OBJETO) return false;
        cantidades[tipo]++;
        return true;
    }

    public boolean usarObjeto(int tipo) {
        if (tipo < 0 || tipo > 3) return false;
        if (cantidades[tipo] <= 0) return false;
        cantidades[tipo]--;
        return true;
    }

    public boolean estaLleno() {
        for (int c : cantidades) {
            if (c < MAX_POR_OBJETO) return false;
        }
        return true;
    }

    public boolean tieneEspacio() {
        return !estaLleno();
    }

    public boolean tieneObjeto(int tipo) {
        return cantidades[tipo] > 0;
    }

    public int getCantidad(int tipo) {
        return cantidades[tipo];
    }

    public int getMaxPorObjeto() {
        return MAX_POR_OBJETO;
    }

    public void mostrarInventario() {
    	 System.out.println("\n╔══════════════════════════════╗");
         System.out.println("║          ¡INVENTARIO!        ║");
         System.out.println("╚══════════════════════════════╝");
        for (int i = 0; i < 4; i++) {
            System.out.printf("  [%d] %-22s | %s | Stock: %d/%d%n",
                    i + 1, nombres[i], descripciones[i], cantidades[i], MAX_POR_OBJETO);
        }
    }

    // Añade un objeto aleatorio si hay espacio
    public String agregarObjetoAleatorio() {
        ArrayList<Integer> disponibles = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            if (cantidades[i] < MAX_POR_OBJETO) disponibles.add(i);
        }
        if (disponibles.isEmpty()) return "El inventario está lleno. No se puede recoger ningún objeto.";
        int tipo = disponibles.get((int)(Math.random() * disponibles.size()));
        cantidades[tipo]++;
        return "Se ha recogido: " + nombres[tipo];
    }

    public String getNombre(int tipo) {
    	return nombres[tipo];
    	}
    public String getDescripcion(int tipo) {
    	return descripciones[tipo];
    	}
}
