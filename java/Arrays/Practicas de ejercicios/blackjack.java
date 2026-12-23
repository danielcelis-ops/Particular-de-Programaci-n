import java.util.Scanner;

public class blackjack {
    public static void main(String[] args) {
        int puntosJugador = repartirManoInicial("jugador");
        mostrarPuntos(puntosJugador);

        int puntosCrupier = repartirManoInicial("crupier");
        System.out.println("Puntos iniciales del crupier: " + puntosCrupier);

        if (puntosJugador == 21 || puntosCrupier == 21) {
            if (puntosJugador == puntosCrupier) {
                System.out.println("Empate: ambos tienen 21.");
            } else if (puntosJugador == 21) {
                System.out.println("¡Felicidades! Has ganado con 21.");
            } else {
                System.out.println("Lo siento, el crupier ha ganado con 21.");
            }
            return;
        }

        while (puntosJugador < 21 && preguntarSiSigueJugando(puntosJugador)) {
            puntosJugador += entregarCarta();
            mostrarPuntos(puntosJugador);
        }

        if (puntosJugador > 21) {
            System.out.println("Lo siento, has perdido porque te has pasado de 21.");
            return;
        }

        if (puntosJugador == 21) {
            System.out.println("¡Felicidades! Has ganado con 21.");
            return;
        }

        System.out.println("Ahora es el turno del crupier.");
        while (preguntarSiSigueCrupier(puntosCrupier)) {
            puntosCrupier += entregarCarta();
            System.out.println("Puntos del crupier: " + puntosCrupier);
        }

        if (puntosCrupier > 21) {
            System.out.println("¡Felicidades! El crupier se ha pasado de 21, has ganado.");
            return;
        }

        if (puntosCrupier == 21) {
            System.out.println("Lo siento, el crupier ha ganado con 21.");
            return;
        }

        System.out.println("Puntos del crupier: " + puntosCrupier);
        if (puntosJugador > puntosCrupier) {
            System.out.println("¡Felicidades! Has ganado contra el crupier.");
        } else if (puntosJugador < puntosCrupier) {
            System.out.println("Lo siento, has perdido contra el crupier.");
        } else {
            System.out.println("Empate con el crupier.");
        }

    }

    static boolean preguntarSiSigueCrupier(int puntosCrupier) {
        return puntosCrupier < 17;
    }

    static int repartirManoInicial(String nombre) {
        int puntos;
    //    do {
            puntos = entregarCarta() + entregarCarta();
   //
   //     } while (puntos > 21);

        System.out.println("Mano inicial del " + nombre + ": " + puntos);
        return puntos;
    }

    static boolean preguntarSiSigueJugando(int puntosJugador) {
        Scanner sc = new Scanner(System.in);
        boolean sigueJugando = true;
        if (puntosJugador < 21) {
            System.out.println("¿Desea seguir jugando? (s/n)");
            String respuesta = sc.nextLine();
            if (respuesta.equalsIgnoreCase("n")) {
                sigueJugando = false;
            }
        } else {
            sigueJugando = false;
        }
        return sigueJugando;
    }
    static void mostrarPuntos(int puntosJugador) {
        System.out.println("Puntos del jugador: " + puntosJugador);
    }


    static int entregarCarta() {
        int carta = (int) (Math.random() * 12) + 1;
        System.out.println("Carta entregada: " + carta);
        return carta;
    }
}
