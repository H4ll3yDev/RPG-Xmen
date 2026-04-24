package personajes;

import modelo.FinalBoss;
import modelo.Personaje;

import java.util.ArrayList;

public class FB_Apocalipsis extends FinalBoss {

    public FB_Apocalipsis() {
        super("Apocalipsis", 300, 100, 18, "Extinción Mutante", 3);
    }

    // Habilidad especial: debilita a TODO el equipo de forma masiva
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        StringBuilder sb = new StringBuilder("¡APOCALIPSIS activa EXTINCIÓN MUTANTE! ");
        for (Personaje p : objetivos) {
            if (p.isVivo()) {
                p.recibirDanio(getAtaque() + 10);
                sb.append(p.getNombre()).append(" sufre devastación | ");
            }
        }
        return sb.toString();
    }

    @Override
    public Personaje convertirAliado() {
        return null; // Apocalipsis no se puede reclutar
    }
}
