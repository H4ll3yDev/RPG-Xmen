package personajes;

import modelo.Personaje;

import java.util.ArrayList;

public class A_NightCrawler extends Personaje {

    public A_NightCrawler() {
        super("NightCrawler", 85, 20, 9);
    }

    // Habilidad: esquiva el próximo ataque (defiende y no puede ser golpeado este turno)
    // Pasiva: aumenta la prob. de huir un 60% si está en el grupo (gestionado en Combate)
    @Override
    public String usarHabilidad(ArrayList<Personaje> objetivos) {
        defender(); // usa el mecanismo de defensa para simular esquiva
        return "¡NightCrawler se teletransporta y esquiva el siguiente ataque!";
    }
}
