package sistema;

import modelo.Enemigo;
import modelo.FinalBoss;
import modelo.Personaje;
import personajes.A_NightCrawler;

import java.util.ArrayList;
import java.util.Scanner;

public class Combate {

	private final Scanner scanner;
	private final Inventario inventario;

	public Combate(Scanner scanner, Inventario inventario) {
		this.scanner = scanner;
		this.inventario = inventario;
	}

	// Retorna true si el equipo gana, false en derrota o huida
	public boolean iniciar(ArrayList<Personaje> equipo, ArrayList<Enemigo> enemigos) {
		System.out.println("\n╔══════════════════════════════╗");
		System.out.println("║       ¡COMBATE INICIADO!     ║");
		System.out.println("╚══════════════════════════════╝");

		boolean combateActivo = true;
		boolean victoria = false;
		boolean huida = false;

		while (combateActivo) {
			mostrarEstadoCombate(equipo, enemigos);

			// Turno del equipo; si huyen con éxito, se detiene el combate
			boolean huyeron = turnoEquipo(equipo, enemigos, inventario);

			if (huyeron) {
				huida = true;
				combateActivo = false;
			} else if (todosDerotados(enemigos)) {
				victoria = true;
				combateActivo = false;
			} else {
				turnoEnemigos(enemigos, equipo);

				if (equipoDerotado(equipo)) {
					combateActivo = false;
				}
			}
		}

		mostrarResultado(victoria, huida, equipo, enemigos, inventario);
		return victoria;
	}

	// Devuelve true si algún personaje huyó con éxito durante su turno
	private boolean turnoEquipo(ArrayList<Personaje> equipo, ArrayList<Enemigo> enemigos, Inventario inventario) {
		boolean huyeron = false;
		int i = 0;

		while (i < equipo.size() && !huyeron) {
			Personaje personaje = equipo.get(i);

			if (!personaje.isVivo()) {
				// Personaje caído, no actúa
			} else if (personaje.estaParalizado()) {
				System.out.println(personaje.getNombre() + " está paralizado y no puede actuar.");
				personaje.reducirTurnoParalizado();
			} else {
				personaje.resetDefensa();
				huyeron = accionPersonaje(personaje, equipo, enemigos, inventario);
			}

			i++;
		}

		return huyeron;
	}

	// Devuelve true si el personaje eligió huir y tuvo éxito
	private boolean accionPersonaje(Personaje personaje, ArrayList<Personaje> equipo, ArrayList<Enemigo> enemigos,
			Inventario inventario) {
		System.out.println("\n--- Turno de " + personaje.getNombre() + " ---");
		System.out.println("1. Atacar" + "\n2. Defender" + "\n3. Habilidad" + "\n4. Usar objeto" + "\n5. Huir");
		int opcion = leerOpcion(1, 5);

		boolean huyoConExito = false;

		if (opcion == 1) {
			accionAtacar(personaje, enemigos);
		} else if (opcion == 2) {
			personaje.defender();
			System.out.println(personaje.getNombre() + " adopta postura defensiva.");
		} else if (opcion == 3) {
			System.out.println(personaje.usarHabilidad(new ArrayList<>(enemigos)));
		} else if (opcion == 4) {
			accionUsarObjeto(equipo, inventario);
		} else if (opcion == 5) {
			huyoConExito = intentarHuida(equipo);
		}

		return huyoConExito;
	}

	private void accionAtacar(Personaje atacante, ArrayList<Enemigo> enemigos) {
		ArrayList<Enemigo> vivos = enemigosVivos(enemigos);
		if (vivos.isEmpty())
			return;
		System.out.println("\nElige enemigo:");
		for (int i = 0; i < vivos.size(); i++) {
			System.out.println((i + 1) + ". " + vivos.get(i).mostrarEstado());
		}
		int idx = leerOpcion(1, vivos.size()) - 1;
		int danio = atacante.atacar(vivos.get(idx));
		System.out.println(
				atacante.getNombre() + " ataca a " + vivos.get(idx).getNombre() + " por " + danio + " de daño.");
	}

	private void accionUsarObjeto(ArrayList<Personaje> equipo, Inventario inventario) {
		inventario.mostrarInventario();
		System.out.println("Elige objeto (1-4) o 0 para cancelar:");
		int tipo = leerOpcion(0, 4);
		if (tipo == 0)
			return;
		int tipoIdx = tipo - 1;

		if (!inventario.tieneObjeto(tipoIdx)) {
			System.out.println("No tienes ese objeto.");
			return;
		}

		if (tipoIdx == Inventario.POCIMA_VIDA) {
			Personaje objetivo = elegirPersonajeVivo(equipo);
			if (objetivo != null) {
				inventario.usarObjeto(tipoIdx);
				objetivo.curar(50);
				System.out.println(objetivo.getNombre() + " recupera 50 de vida.");
			}
		} else if (tipoIdx == Inventario.POCIMA_ATAQUE) {
			Personaje objetivo = elegirPersonajeVivo(equipo);
			if (objetivo != null) {
				inventario.usarObjeto(tipoIdx);
				objetivo.aumentarAtaque(15);
				System.out.println(objetivo.getNombre() + " gana +15 de ataque.");
			}
		} else if (tipoIdx == Inventario.POCIMA_DEFENSA) {
			inventario.usarObjeto(tipoIdx);
			for (Personaje p : equipo) {
				if (p.isVivo()) {
					p.aumentarDefensa(10);
				}
			}
			System.out.println("Todo el equipo gana +10 de defensa.");
		} else if (tipoIdx == Inventario.REVIVIR) {
			Personaje objetivo = elegirPersonajeCaido(equipo);
			if (objetivo != null) {
				inventario.usarObjeto(tipoIdx);
				objetivo.curar(30);
				System.out.println(objetivo.getNombre() + " ha sido revivido con 30 de vida.");
			}
		}
	}

	private boolean intentarHuida(ArrayList<Personaje> equipo) {
		// NightCrawler en el equipo aumenta la probabilidad de huida
		double probabilidad = 0.35;
		for (Personaje p : equipo) {
			if (p.isVivo() && p instanceof A_NightCrawler) {
				probabilidad = 0.60;
			}
		}

		if (Math.random() < probabilidad) {
			System.out.println("¡Los X-men realizan una retirada estratégica!");
			return true;
		} else {
			System.out.println("La huida ha fallado. Los enemigos bloquean el paso.");
			return false;
		}
	}

	private void turnoEnemigos(ArrayList<Enemigo> enemigos, ArrayList<Personaje> equipo) {
		for (Enemigo enemigo : enemigos) {
			if (enemigo.isVivo()) {
				if (enemigo.estaParalizado()) {
					System.out.println(enemigo.getNombre() + " está paralizado y no puede actuar.");
					enemigo.reducirTurnoParalizado();
				} else {
					String resultado = (enemigo instanceof FinalBoss fb) ? fb.actuar(equipo)
							: enemigo.atacarAlEquipo(equipo);
					System.out.println(resultado);
				}
			}
		}
	}

	// Muestra el resultado final: victoria, huida o derrota
	private void mostrarResultado(boolean victoria, boolean huida, ArrayList<Personaje> equipo,
			ArrayList<Enemigo> enemigos, Inventario inventario) {
		if (victoria) {
			System.out.println("\n✦ ¡VICTORIA! El equipo ha ganado.");
			System.out.println(inventario.agregarObjetoAleatorio());
			System.out.println(inventario.agregarObjetoAleatorio());
		} else if (huida) {
			System.out.println("\n✦ Los X-men ha escapado. Pero tendrán que volver...");
		} else {
			System.out.println("\n✦ DERROTA. El equipo ha sido eliminado.");
		}
	}

	private void mostrarEstadoCombate(ArrayList<Personaje> equipo, ArrayList<Enemigo> enemigos) {
		System.out.println("\n╔═");
		System.out.println("  ¡ESTADO DEL COMBATE!");
		System.out.println("                      ═╝");
		System.out.println("-- Equipo --");
		for (Personaje p : equipo)
			System.out.println("  " + p.mostrarEstado());
		System.out.println("\n-- Enemigos --");
		for (Enemigo e : enemigos)
			System.out.println("  " + e.mostrarEstado());
	}

	private Personaje elegirPersonajeVivo(ArrayList<Personaje> equipo) {
		ArrayList<Personaje> vivos = new ArrayList<>();
		for (Personaje p : equipo) {
			if (p.isVivo()) {
				vivos.add(p);
			}
		}
		if (vivos.isEmpty()) {
			System.out.println("No hay personajes vivos.");
			return null;
		}
		for (int i = 0; i < vivos.size(); i++)
			System.out.println((i + 1) + ". " + vivos.get(i).getNombre());
		return vivos.get(leerOpcion(1, vivos.size()) - 1);
	}

	private Personaje elegirPersonajeCaido(ArrayList<Personaje> equipo) {
		ArrayList<Personaje> caidos = new ArrayList<>();
		for (Personaje p : equipo) {
			if (!p.isVivo()) {
				caidos.add(p);
			}
		}
		if (caidos.isEmpty()) {
			System.out.println("No hay personajes caídos.");
			return null;
		}
		for (int i = 0; i < caidos.size(); i++)
			System.out.println((i + 1) + ". " + caidos.get(i).getNombre());
		return caidos.get(leerOpcion(1, caidos.size()) - 1);
	}

	private ArrayList<Enemigo> enemigosVivos(ArrayList<Enemigo> enemigos) {
		ArrayList<Enemigo> vivos = new ArrayList<>();
		for (Enemigo e : enemigos) {
			if (e.isVivo()) {
				vivos.add(e);
			}
		}
		return vivos;
	}

	private boolean todosDerotados(ArrayList<Enemigo> enemigos) {
		boolean todosDerotados = true;
		for (Enemigo e : enemigos) {
			if (e.isVivo()) {
				todosDerotados = false;
			}
		}
		return todosDerotados;
	}

	private boolean equipoDerotado(ArrayList<Personaje> equipo) {
		boolean equipoDerotado = true;
		for (Personaje p : equipo) {
			if (p.isVivo()) {
				equipoDerotado = false;
			}
		}
		return equipoDerotado;
	}

	private int leerOpcion(int min, int max) {
		int opcion = min - 1;
		while (opcion < min || opcion > max) {
			System.out.print("Opción (" + min + "-" + max + "): ");
			if (scanner.hasNextInt()) {
				opcion = scanner.nextInt();
			} else {
				scanner.next();
			}
		}
		return opcion;
	}
}