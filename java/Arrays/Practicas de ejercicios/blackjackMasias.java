import java.util.Scanner;

public class blackjackMasias {
    public static void main(String[] args) {

        final int VEINTIUNO = 21;
        
        int puntosJugador = turnoJugador(VEINTIUNO);
        int puntosMaquina = turnoMaquina(VEINTIUNO);
        
        System.out.println("Puntos humano:" + puntosJugador );
        System.out.println("Puntos máquina:" + puntosMaquina);
    }

    static int turnoMaquina(int VEINTIUNO){
        System.out.println("Juega la máquina");
        int puntosMaquina = 0;
        boolean sigueJugando = true;
        boolean haGanadoMaquina = puntosMaquina == VEINTIUNO;
        boolean haPerdidoMaquina = false;
        while(!haGanadoMaquina && !haPerdidoMaquina && sigueJugando){
            sigueJugando = preguntarSiSigueMaquina(puntosMaquina);
            if(sigueJugando){
                puntosMaquina = puntosMaquina + entregarCarta();
                haGanadoMaquina = puntosMaquina == VEINTIUNO;
                haPerdidoMaquina = puntosMaquina > VEINTIUNO;
            }
        }
        return puntosMaquina;
    }

    static int turnoJugador(int VEINTIUNO){
       int puntosJugador = 0;
        puntosJugador = entregarCarta();
        puntosJugador = puntosJugador + entregarCarta();
        boolean sigueJugando = true;
        boolean haGanado = puntosJugador == VEINTIUNO;
        boolean haPerdido = false;
        while(!haGanado && !haPerdido && sigueJugando){
            sigueJugando = preguntarSiSigue(puntosJugador);
            if(sigueJugando){
                puntosJugador = puntosJugador + entregarCarta();
                haGanado = puntosJugador == VEINTIUNO;
                haPerdido = puntosJugador > VEINTIUNO;
            }
        }        
        return puntosJugador;
    }

    static boolean preguntarSiSigueMaquina(int puntos) {
        return puntos<=17;
    }

    static boolean preguntarSiSigue(int puntos) {
        Scanner scanner = new Scanner(System.in);
        mostrarPuntos(puntos);
        System.out.println("Sigues? (1: sí, otro número: no)");
        return scanner.nextInt() == 1;
    }

    static void mostrarPuntos(int puntos) {
        System.out.println("Puntos del jugador: " + puntos);
    }

    static int entregarCarta() {
        final int MAXIMO = 11;
        final int MINIMO = 1;
        int carta = (int) (Math.random() * (MAXIMO - MINIMO) + MINIMO);
        System.out.println("Entrega " + carta);
        return carta;
    }

}
