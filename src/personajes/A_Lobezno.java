package personajes;

import modelo.Personaje;

import java.util.ArrayList;

public class A_Lobezno extends Personaje {

    private static final int REGENERACION = 40;

    public A_Lobezno() {
        super("Lobezno", 120, 30, 8);
    }

    // Pasiva automática: se regenera al inicio de cada turno.
    // Habilidad activa: ataque berserker a todos los enemigos.
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        StringBuilder sb = new StringBuilder("¡Lobezno lanza BERSERKER! ");
        for (Personaje objetivo : objetivos) {
            if (objetivo.isVivo()) {
                int danio = this.atacar(objetivo);
                sb.append(objetivo.getNombre()).append(" recibe ").append(danio).append(" | ");
            }
        }
        return sb.toString();
    }

    // Regeneración pasiva (llamada al inicio del turno desde Combate)
    public void regenerar() {
        if (isVivo()) {
            curar(REGENERACION);
            System.out.println("Lobezno se regenera " + REGENERACION + " de vida.");
        }
    }
}
