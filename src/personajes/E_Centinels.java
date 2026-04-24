package personajes;

import modelo.Enemigo;
import modelo.Personaje;

import java.util.ArrayList;

public class E_Centinels extends Enemigo {

    public E_Centinels() {
        super("Centinel", 150, 80, 15, 15, false);
    }

    // Habilidad: disparo de plasma a todo el equipo
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        StringBuilder sb = new StringBuilder("¡Centinel lanza DISPARO DE PLASMA! ");
        for (Personaje p : objetivos) {
            if (p.isVivo()) {
                int danio = getAtaque() - p.getDefensa();
                p.recibirDanio(Math.max(5, danio));
                sb.append(p.getNombre()).append(" recibe ").append(Math.max(5, danio)).append(" | ");
            }
        }
        return sb.toString();
    }

    @Override
    public Personaje convertirAliado() {
        return null; // Los Centinelas no pueden unirse al equipo
    }
}
