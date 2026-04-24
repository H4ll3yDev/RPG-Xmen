package personajes;

import modelo.Enemigo;
import modelo.Personaje;

import java.util.ArrayList;

// Enemigo genérico sin habilidades especiales
public class EnemigoSimple extends Enemigo {

    public EnemigoSimple(String nombre, int vida, int ataque, int defensa) {
        super(nombre, vida, ataque, defensa, 10, false);
    }

    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        return getNombre() + " no tiene habilidades especiales.";
    }

    @Override
    public Personaje convertirAliado() {
        return null; // Los enemigos simples no se pueden unir al equipo
    }
}
