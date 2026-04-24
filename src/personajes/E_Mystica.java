package personajes;

import modelo.Enemigo;
import modelo.Personaje;

import java.util.ArrayList;

public class E_Mystica extends Enemigo {

    private Personaje personajeCopiado;

    public E_Mystica() {
        super("Mística (Enemiga)", 130, 30, 10, 20, true);
    }

    // Constructor aliado con stats reducidos
    public E_Mystica(boolean comoAliado) {
        super("Mística", 95, 15, 8, 0, true);
    }

    // Habilidad: se transforma en el objetivo y copia su ataque.
    // No funciona contra Apocalipsis ni Centinelas.
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        ArrayList<Personaje> validos = new ArrayList<>();
        for (Personaje p : objetivos) {
            if (p.isVivo() && !(p instanceof FB_Apocalipsis) && !(p instanceof E_Centinels)) {
                validos.add(p);
            }
        }
        if (validos.isEmpty()) return "Mística no puede transformarse en ningún objetivo válido.";
        personajeCopiado = validos.get((int)(Math.random() * validos.size()));
        setAtaque(personajeCopiado.getAtaque());
        return "¡Mística se transforma en " + personajeCopiado.getNombre() + " y copia su ataque (" + getAtaque() + ")!";
    }

    @Override
    public Personaje convertirAliado() {
        return new E_Mystica(true);
    }
}
