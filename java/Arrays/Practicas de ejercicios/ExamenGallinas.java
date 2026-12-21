
import java.util.Scanner;

public class ExamenGallinas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mundo = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
                { 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)", " G ", "_0_" };

        int filaCampesino = 7;
        int columnaCampesino = 11;

       // int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };
       int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 12, 20 } };
        int contadorGallinas = 0;

        for (int i = 0; i < gallinas.length; i ++) {
            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
        }
        
        for( int i = 0; i < mundo.length; i++ ){

            for( int j = 0; j < mundo[i].length; j++ ){
                if( i == filaCampesino && j == columnaCampesino ){
                    System.out.print(mosaicos[6]);
                }else{

                System.out.print(mosaicos[mundo[i][j]]);
                }

            }
            System.out.println();
        }
        do {
            for (int i = 0; i < gallinas.length; i++) {
                if (gallinas[i][0] != -1 && gallinas[i][1] != -1) {
                    int numero = (int) (Math.random() * 4);
                switch (numero) {
                    case 0:  // arriba
                        if (mundo[gallinas[i][0] - 1][gallinas[i][1]] == 0) {
                            mundo[gallinas[i][0]][gallinas[i][1]] = 0;
                            gallinas[i][0]--;
                            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
                        }else if (mundo[gallinas[i][0] - 1][gallinas[i][1]] == 4
                         && mundo[gallinas[i][0] - 2][gallinas[i][1]] == 0) {
                            mundo[gallinas[i][0]][gallinas[i][1]] = 0;
                            gallinas[i][0]-=2;
                            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
                        }
                        break;
                    case 1:  // abajo
                        if (mundo[gallinas[i][0] + 1][gallinas[i][1]] == 0) {
                            mundo[gallinas[i][0]][gallinas[i][1]] = 0;
                            gallinas[i][0]++;
                            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
                        }else if (mundo[gallinas[i][0] + 1][gallinas[i][1]] == 4 && mundo[gallinas[i][0] + 2][gallinas[i][1]] == 0) {
                            mundo[gallinas[i][0]][gallinas[i][1]] = 0;
                            gallinas[i][0]+=2;
                            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
                        }
                        break;
                    case 2:  // izquierda
                        if (mundo[gallinas[i][0]][gallinas[i][1] - 1] == 0) {
                            mundo[gallinas[i][0]][gallinas[i][1]] = 0;
                            gallinas[i][1]--;
                            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
                        }else if (mundo[gallinas[i][0]][gallinas[i][1] - 1] == 4 && mundo[gallinas[i][0]][gallinas[i][1] - 2] == 0) {
                            mundo[gallinas[i][0]][gallinas[i][1]] = 0;
                            gallinas[i][1]-=2;
                            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
                        }
                        break;
                    case 3:  // derecha
                        if (mundo[gallinas[i][0]][gallinas[i][1] + 1] == 0) {
                            mundo[gallinas[i][0]][gallinas[i][1]] = 0;
                            gallinas[i][1]++;
                            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
                        }else if (mundo[gallinas[i][0]][gallinas[i][1] + 1] == 4 && mundo[gallinas[i][0]][gallinas[i][1] + 2] == 0) {
                            mundo[gallinas[i][0]][gallinas[i][1]] = 0;
                            gallinas[i][1]+=2;
                            mundo[gallinas[i][0]][gallinas[i][1]] = 5;
                        }
                        break;  
                }
                
            }
        }
        
        System.out.println("Pulsa w,a,s,d para mover al campesino, pulsa q para salir");
        char tecla = sc.next().charAt(0);
        switch (tecla) {
            case 'w':case 'W':
                if (mundo[filaCampesino - 1][columnaCampesino] == 0 || 5 == mundo[filaCampesino - 1][columnaCampesino]) {
                    filaCampesino--;
                    
                }
                break;
            case 's':case 'S':
                if (mundo[filaCampesino + 1][columnaCampesino] == 0 || 5 == mundo[filaCampesino + 1][columnaCampesino]) {
                    filaCampesino++;
                }
                break;
            case 'a':case 'A':
                if (mundo[filaCampesino][columnaCampesino - 1] == 0 || 5 == mundo[filaCampesino][columnaCampesino - 1]) {
                    columnaCampesino--;
                }
                break;
            case 'd':case 'D':
                if (mundo[filaCampesino][columnaCampesino + 1] == 0 || 5 == mundo[filaCampesino][columnaCampesino + 1]) {
                    columnaCampesino++;
                }
                break;
            case 'q':case 'Q':
                System.exit(0);
        }

        for ( int i = 0; i < gallinas.length; i++ ) {
            if (gallinas[i][0] == filaCampesino && gallinas[i][1] == columnaCampesino) {
                contadorGallinas++;
                gallinas[i][0] = -1;
                gallinas[i][1] = -1;
                mundo[filaCampesino][columnaCampesino] = 0;
            }
        }
        
        
        

        
        

       

        limpiarPantalla();
          
        for( int i = 0; i < mundo.length; i++ ){

            for( int j = 0; j < mundo[i].length; j++ ){
                if( i == filaCampesino && j == columnaCampesino ){
                    System.out.print(mosaicos[6]);
                }else{

                System.out.print(mosaicos[mundo[i][j]]);
                }

            }
            System.out.println();
        }
        System.out.println("Gallinas recogidas: " + contadorGallinas);
        
        } while (true);



        


    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}