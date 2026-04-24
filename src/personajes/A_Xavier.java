package personajes;

import modelo.Personaje;

import java.util.ArrayList;

public class A_Xavier extends Personaje {

    public A_Xavier() {
        super("Profesor X", 90, 15, 10);
    }

    // Habilidad: controla la mente del enemigo, lo paraliza 1 turno
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        ArrayList<Personaje> vivos = new ArrayList<>();
        for (Personaje p : objetivos) { if (p.isVivo()) vivos.add(p); }
        if (vivos.isEmpty()) return "No hay objetivos para controlar.";
        Personaje objetivo = vivos.get((int)(Math.random() * vivos.size()));
        objetivo.paralizarPorTurnos(1);
        return "Profesor X controla la mente de " + objetivo.getNombre() + ". No podrá actuar 1 turno.";
    }
}
