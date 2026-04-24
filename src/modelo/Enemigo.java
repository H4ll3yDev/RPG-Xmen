package modelo;

import java.util.ArrayList;

public abstract class Enemigo extends Personaje {

	private int recompensaExp;
	private boolean unibleAlEquipo;

	public Enemigo(String nombre, int vida, int ataque, int defensa, int recompensaExp, boolean unibleAlEquipo) {
		super(nombre, vida, ataque, defensa);
		this.recompensaExp = recompensaExp;
		this.unibleAlEquipo = unibleAlEquipo;
	}

	// Convierte al enemigo en aliado con estadísticas reducidas para equilibrio
	public abstract Personaje convertirAliado();

	public String atacarAlEquipo(ArrayList<Personaje> equipo) {
		ArrayList<Personaje> vivos = new ArrayList<>();
		for (Personaje p : equipo) {
			if (p.isVivo())
				vivos.add(p);
		}
		if (vivos.isEmpty())
			return getNombre() + " no tiene objetivos.";

		Personaje objetivo = vivos.get((int) (Math.random() * vivos.size()));
		int danio = this.atacar(objetivo);
		return getNombre() + " ataca a " + objetivo.getNombre() + " causando " + danio + " de daño.";
	}

	public int getRecompensaExp() {
		return recompensaExp;
	}

	public boolean isUnibleAlEquipo() {
		return unibleAlEquipo;
	}
}
