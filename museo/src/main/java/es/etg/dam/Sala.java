package es.etg.dam;

public class Sala {
    private static int visitantes = 100; 

    public void incrementar() {
        visitantes++;
    }

    public void decrementar() {
        visitantes--;
    }

    public int getVisitantes() {
        return visitantes;
    }
}

