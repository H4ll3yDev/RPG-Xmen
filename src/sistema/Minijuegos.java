package sistema;

import java.util.Scanner;

public class Minijuegos {

    private final Scanner scanner;

    public Minijuegos(Scanner scanner) {
        this.scanner = scanner;
    }

    // Lanza un minijuego aleatorio y retorna true si el jugador gana
    public boolean jugar() {
        int tipo = (int)(Math.random() * 3);
        switch (tipo) {
            case 0  -> {
            	return jugarQuiz();
            	}
            case 1  -> {
            	return jugarParONones();
            	}
            default -> {
            	return jugarPiedraPapelTijera();
            	}
        }
    }

    private boolean jugarQuiz() {
        System.out.println("\nMINIJUEGO: QUIZ X-MEN");
        String[][] preguntas = {
            {"¿Cuántas garras tiene Lobezno?", "3", "4", "6", "2", "1"},
            {"¿Cuál es el poder principal de Cíclope?", "Telepatía", "Rayos ópticos", "Magnetismo", "Teletransporte", "2"},
            {"¿Quién fundó los X-Men?", "Magneto", "Lobezno", "Profesor X", "Cíclope", "3"}
        };
        String[] pregunta = preguntas[(int)(Math.random() * preguntas.length)];
        System.out.println("Pregunta: " + pregunta[0]);
        for (int i = 1; i <= 4; i++) System.out.println(i + ". " + pregunta[i]);
        System.out.print("Tu respuesta (1-4): ");
        int respuesta = leerOpcion(1, 4);
        boolean correcto = String.valueOf(respuesta).equals(pregunta[5]);
        System.out.println(correcto ? "¡Correcto!" : "Incorrecto. La respuesta era: " + pregunta[5]);
        return correcto;
    }

    private boolean jugarParONones() {
        System.out.println("\nMINIJUEGO: PAR O NONES");
        System.out.print("Elige: 1=Par, 2=Nones: ");
        int eleccion = leerOpcion(1, 2);
        int maquina = (int)(Math.random() * 2) + 1;
        String[] opciones = {"", "Par", "Nones"};
        System.out.println("La máquina eligió: " + opciones[maquina]);
        boolean gana = eleccion == maquina;
        System.out.println(gana ? "¡Ganaste!" : "¡Perdiste!");
        return gana;
    }

    private boolean jugarPiedraPapelTijera() {
        System.out.println("\nMINIJUEGO: PIEDRA, PAPEL, TIJERA");
        System.out.println("1=Piedra, 2=Papel, 3=Tijera");
        System.out.print("Tu elección: ");
        int jugador = leerOpcion(1, 3);
        int maquina = (int)(Math.random() * 3) + 1;
        String[] nombres = {"", "Piedra", "Papel", "Tijera"};
        System.out.println("La máquina eligió: " + nombres[maquina]);

        boolean gana = (jugador == 1 && maquina == 3)
                    || (jugador == 2 && maquina == 1)
                    || (jugador == 3 && maquina == 2);
        boolean empate = jugador == maquina;

        if (empate) {
            System.out.println("¡Empate! Inténtalo de nuevo.");
            return jugarPiedraPapelTijera();
        }
        System.out.println(gana ? "¡Ganaste!" : "¡Perdiste!");
        return gana;
    }

    private int leerOpcion(int min, int max) {
        int opcion = min - 1;
        while (opcion < min || opcion > max) {
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
            } else {
                scanner.next();
            }
        }
        return opcion;
    }
}
