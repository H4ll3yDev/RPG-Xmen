package modelo;

import java.util.ArrayList;

public abstract class Personaje {

	private String nombre;
	private int vida;
	private int vidaMaxima;
	private int ataque;
	private int defensa;
	private boolean vivo;
	private boolean defendiendo;
	private int turnosParalizado;

	public Personaje(String nombre, int vida, int ataque, int defensa) {
		this.nombre = nombre;
		this.vida = vida;
		this.vidaMaxima = vida;
		this.ataque = ataque;
		this.defensa = defensa;
		this.vivo = true;
		this.defendiendo = false;
		this.turnosParalizado = 0;
	}

	public abstract String usarHabilidad(ArrayList<Personaje> objetivos);

	public int atacar(Personaje objetivo) {
		int danio = Math.max(0, this.ataque - objetivo.getDefensaActiva());
		objetivo.recibirDanio(danio);
		return danio;
	}

	public void recibirDanio(int danio) {
		int danioReal = defendiendo ? Math.max(0, danio - (defensa / 2)) : danio;
		vida = Math.max(0, vida - danioReal);
		if (vida == 0)
			vivo = false;
	}

	public void curar(int cantidad) {
		vida = Math.min(vidaMaxima, vida + cantidad);
		vivo = true;
	}

	public void aumentarAtaque(int cantidad) {
		ataque += cantidad;
	}

	public void aumentarDefensa(int cantidad) {
		defensa += cantidad;
	}

	public void defender() {
		defendiendo = true;
	}

	public void resetDefensa() {
		defendiendo = false;
	}

	public boolean estaParalizado() {
		return turnosParalizado > 0;
	}

	public void paralizarPorTurnos(int turnos) {
		this.turnosParalizado = turnos;
	}

	public void reducirTurnoParalizado() {
		if (turnosParalizado > 0)
			turnosParalizado--;
	}

	private int getDefensaActiva() {
		return defendiendo ? defensa * 2 : defensa;
	}

	public String mostrarEstado() {
		String estado = vivo ? (defendiendo ? "DEFENDIENDO" : "EN PIE") : "CAÍDO";
		String paralisis = turnosParalizado > 0 ? " [PARALIZADO " + turnosParalizado + " turnos]" : "";
		return String.format("%-15s | HP: %3d/%-3d | ATK: %2d | DEF: %2d | %s%s", nombre, vida, vidaMaxima, ataque,
				defensa, estado, paralisis);
	}

	// Getters y Setters
	public String getNombre() {
		return nombre;
	}

	public int getVida() {
		return vida;
	}

	public void setVida(int vida) {
		this.vida = vida;
	}

	public int getVidaMaxima() {
		return vidaMaxima;
	}

	public void setVidaMaxima(int vidaMaxima) {
		this.vidaMaxima = vidaMaxima;
	}

	public int getAtaque() {
		return ataque;
	}

	public void setAtaque(int ataque) {
		this.ataque = ataque;
	}

	public int getDefensa() {
		return defensa;
	}

	public void setDefensa(int defensa) {
		this.defensa = defensa;
	}

	public boolean isVivo() {
		return vivo;
	}

	public void setVivo(boolean vivo) {
		this.vivo = vivo;
	}

	public boolean isDefendiendo() {
		return defendiendo;
	}

	public int getTurnosParalizado() {
		return turnosParalizado;
	}
}
