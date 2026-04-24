package personajes;

import modelo.Enemigo;
import modelo.Personaje;

import java.util.ArrayList;

public class E_Magneto extends Enemigo {

    public E_Magneto() {
        super("Magneto (Enemigo)", 140, 50, 12, 25, true);
    }

    public E_Magneto(boolean comoAliado) {
        super("Magneto", 100, 16, 10, 0, true);
    }

    // Habilidad: inmoviliza a un enemigo durante 3 turnos
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        ArrayList<Personaje> vivos = new ArrayList<>();
        for (Personaje p : objetivos) { if (p.isVivo()) vivos.add(p); }
        if (vivos.isEmpty()) return "No hay objetivos para inmovilizar.";
        Personaje objetivo = vivos.get((int)(Math.random() * vivos.size()));
        objetivo.paralizarPorTurnos(3);
        return "¡Magneto inmoviliza a " + objetivo.getNombre() + " con su campo magnético durante 3 turnos!";
    }

    @Override
    public Personaje convertirAliado() {
        return new E_Magneto(true);
    }
}
