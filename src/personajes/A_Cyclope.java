package personajes;

import modelo.Personaje;

import java.util.ArrayList;

public class A_Cyclope extends Personaje {

    public A_Cyclope() {
        super("Cíclope", 100, 20, 9);
    }

    // Habilidad: disparo óptico cargado que hace daño doble a un único objetivo
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        ArrayList<Personaje> vivos = new ArrayList<>();
        for (Personaje p : objetivos) { if (p.isVivo()) vivos.add(p);
        }
        if (vivos.isEmpty()) return "No hay objetivos.";
        Personaje objetivo = vivos.get(0);
        int danioBase = getAtaque() * 2;
        objetivo.recibirDanio(danioBase);
        return "¡Cíclope dispara RAYO ÓPTICO CARGADO a " + objetivo.getNombre() + " por " + danioBase + " de daño!";
    }
}
