package sistema;

import modelo.*;
import personajes.*;

import java.util.ArrayList;

public class Camino {

	private final String nombre;
	private final String descripcion;
	private final ArrayList<Enemigo> enemigosCamino;
	private Enemigo mutanteCamino;
	private boolean completado;

	public Camino(String nombre, String descripcion) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.enemigosCamino = new ArrayList<>();
		this.completado = false;
		inicializarEnemigos();
	}

	private void inicializarEnemigos() {
		// Cada camino tiene su mutante boss y 2 enemigos simples (usando
		// EnemigosSimples)
		switch (nombre) {
		case "Laboratorio Alkali" -> {
			enemigosCamino.add(new EnemigoSimple("Científico Renegado", 60, 12, 5));
			enemigosCamino.add(new EnemigoSimple("Soldado Alkali", 70, 14, 7));
			mutanteCamino = new E_Centinels();
		}
		case "Isla de Genosha" -> {
			enemigosCamino.add(new EnemigoSimple("Guardia Genosha", 65, 13, 6));
			enemigosCamino.add(new EnemigoSimple("Dron Centinela", 75, 15, 8));
			mutanteCamino = new E_Magneto();
		}
		case "Torre Arma X" -> {
			enemigosCamino.add(new EnemigoSimple("Agente Sombra", 60, 14, 5));
			enemigosCamino.add(new EnemigoSimple("Francotirador", 65, 16, 6));
			mutanteCamino = new E_Storm();
		}
		default -> {
			enemigosCamino.add(new EnemigoSimple("Secuaz", 55, 11, 5));
			enemigosCamino.add(new EnemigoSimple("Mercenario", 60, 13, 6));
			mutanteCamino = new E_Mystica();
		}
		}
	}

	public ArrayList<Enemigo> getEnemigosActivos() {
		ArrayList<Enemigo> activos = new ArrayList<>();
		for (Enemigo e : enemigosCamino) {
			if (e.isVivo())
				activos.add(e);
		}
		if (mutanteCamino != null && mutanteCamino.isVivo())
			activos.add(mutanteCamino);
		return activos;
	}

	public int contarEnemigosRestantes() {
		int cuenta = 0;
		for (Enemigo e : enemigosCamino) {
			if (e.isVivo())
				cuenta++;
		}
		if (mutanteCamino != null && mutanteCamino.isVivo())
			cuenta++;
		return cuenta;
	}

	public void marcarCompletado() {
		completado = true;
	}

	public boolean isCompletado() {
		return completado;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public Enemigo getMutanteCamino() {
		return mutanteCamino;
	}
}
