package modelo;

import java.util.ArrayList;

public abstract class FinalBoss extends Enemigo {

    private String habilidadEspecial;
    private int turnoHabilidad;
    private int contadorTurnos;

    public FinalBoss(String nombre, int vida, int ataque, int defensa, String habilidadEspecial, int turnoHabilidad) {
        super(nombre, vida, ataque, defensa, 0, false);
        this.habilidadEspecial = habilidadEspecial;
        this.turnoHabilidad = turnoHabilidad;
        this.contadorTurnos = 0;
    }

    // Actúa en combate: cada N turnos usa su habilidad especial
    public String actuar(ArrayList<Personaje> equipo) {
        contadorTurnos++;
        if (contadorTurnos % turnoHabilidad == 0) {
            return usarHabilidad(equipo);
        }
        return atacarAlEquipo(equipo);
    }

    public String getHabilidadEspecial() {
    	return habilidadEspecial;
    	}
    public int getContadorTurnos() {
    	return contadorTurnos;
    	}
}
