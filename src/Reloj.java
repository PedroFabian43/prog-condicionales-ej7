import java.util.Scanner;

public class Reloj {
    public static void main(String[] args){

        final String PETICION_HORAS = "Dime la hora: ";
        final String PETICION_MINUTOS = "Dime los minutos: ";
        final String PETICION_SEGUNDOS = "Dime los segundos: ";

        final int LIMITE_HORAS = 24;
        final int LIMITE_MIN_SEG = 60;

        final String MSG_MAL_HORAS = "La hora %02d está mal";
        final String MSG_MAL_MINUTOS = "Los minutos %02d están mal";
        final String MSG_MAL_SEGUNDOS = "Los segundos %02d están mal";

        final String MSG_HORA = "La hora es: %02d:%02d:%02d";

        int hora;
        int minutos;
        int segundos;
        String msg;

        Scanner sc = new Scanner(System.in);

        System.out.print(PETICION_HORAS);
        hora = Integer.valueOf(sc.nextLine());
        System.out.print(PETICION_MINUTOS);
        minutos = Integer.valueOf(sc.nextLine());
        System.out.print(PETICION_SEGUNDOS);
        segundos = Integer.valueOf(sc.nextLine());

        if(hora < 0 || hora >= LIMITE_HORAS){
            msg = MSG_MAL_HORAS;
        }
        else if(minutos < 0 || minutos >= LIMITE_MIN_SEG){
            msg = MSG_MAL_MINUTOS;
        }
        else if(segundos < 0 || minutos >= LIMITE_MIN_SEG){
            msg = MSG_MAL_SEGUNDOS;
        }
        else{
            segundos++;

            if(segundos == LIMITE_MIN_SEG){
                minutos++;
            segundos = 0;
            }

            if (minutos == LIMITE_MIN_SEG) {
                hora++;
                minutos=0;
            }

            if (hora == LIMITE_HORAS) {
                hora = 0;
            }

            msg = String.format(MSG_HORA, hora, minutos, segundos);
        }
        
        System.out.println(msg);

        sc.close();

    }
}
