package sistema;

import modelo.Personaje;
import personajes.A_Xavier;

import java.util.ArrayList;

public class Cerebro {

	// Solo Xavier puede usar Cerebro
	public static void usar(Personaje usuario, ArrayList<Camino> caminos) {
		if (!(usuario instanceof A_Xavier)) {
			System.out.println("Solo el Profesor X puede usar Cerebro.");
			return;
		}
		System.out.println("\n╔══════════════════════════════════╗");
		System.out.println("║       CEREBRO - ANÁLISIS         ║");
		System.out.println("╚══════════════════════════════════╝");
		for (Camino camino : caminos) {
			String estado = camino.isCompletado() ? "[COMPLETADO]" : "";
			System.out.printf("%-22s %s → Enemigos restantes: %d%n", camino.getNombre(), estado,
					camino.contarEnemigosRestantes());
			if (!camino.isCompletado() && camino.getMutanteCamino() != null && camino.getMutanteCamino().isVivo()) {
				System.out.println("  Mutante presente: " + camino.getMutanteCamino().getNombre());
			}
		}
		System.out.println("══════════════════════════════════");
	}
}
