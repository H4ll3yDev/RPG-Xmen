package personajes;

import modelo.Enemigo;
import modelo.Personaje;

import java.util.ArrayList;

public class E_Storm extends Enemigo {

    public E_Storm() {
        super("Storm (Enemiga)", 125, 20, 9, 20, true);
    }

    public E_Storm(boolean comoAliado) {
        super("Storm", 90, 14, 7, 0, true);
    }

    // Habilidad: tormenta eléctrica que afecta a todos los objetivos
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        StringBuilder sb = new StringBuilder("¡Storm desata una TORMENTA ELÉCTRICA! ");
        for (Personaje p : objetivos) {
            if (p.isVivo()) {
                int danio = getAtaque() / 2;
                p.recibirDanio(danio);
                sb.append(p.getNombre()).append(" recibe ").append(danio).append(" | ");
            }
        }
        return sb.toString();
    }

    @Override
    public Personaje convertirAliado() {
        return new E_Storm(true);
    }
}
