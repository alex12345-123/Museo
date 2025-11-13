package es.etg.dam;

public class Main {

    public static void main(String[] args) {

        Sala sala = new Sala();

        final int TOTAL_ENTRADAS = 10;
        final int TOTAL_SALIDAS = 14;
        for (int i = 0; i < TOTAL_ENTRADAS; i++) {
            new Thread(new Entrada(sala)).start();
        }

        for (int i = 0; i < TOTAL_SALIDAS; i++) {
            new Thread(new Salida(sala)).start();
        }

        System.out.println(sala.getVisitantes());
    }
}
