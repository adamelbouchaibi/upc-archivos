package foro;

public class Pregunta extends Publicacion {

    private boolean resuelta;
    private int numRespuestas;

    public Pregunta(String id, String titulo, Autor autor) {
        super(id, titulo, autor);
        // TODO: Implementar (resuelta=false, numRespuestas=0)
    }

    public boolean isResuelta() {
        // TODO: Implementar
        return false;
    }

    public void agregarRespuesta() {
        // TODO: Implementar
    }

    public void marcarResuelta() {
        // TODO: Implementar (solo la primera vez: resuelta=true y +5 karma al autor)
    }

    @Override
    public double calcularPuntuacion() {
        // TODO: Implementar -> likes * 1.5 + numRespuestas * 2.0 + (resuelta ? 10.0 : 0.0)
        return 0.0;
    }

    @Override
    public String toString() {
        // TODO: Implementar -> "[PREGUNTA - RESOLTA] " o "[PREGUNTA - ABIERTA] "
        //       + super.toString() + " | Respuestas: " + numRespuestas
        return null;
    }
}
