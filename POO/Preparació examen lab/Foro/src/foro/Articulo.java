package foro;

public class Articulo extends Publicacion {

    private int palabras;
    private boolean destacado;

    public Articulo(String id, String titulo, Autor autor, int palabras, boolean destacado) {
        super(id, titulo, autor);
        // TODO: Implementar
    }

    @Override
    public double calcularPuntuacion() {
        // TODO: Implementar -> likes * 2.0 + (palabras / 100.0) + (destacado ? 15.0 : 0.0)
        return 0.0;
    }

    @Override
    public String toString() {
        // TODO: Implementar -> "[ARTICULO DESTACADO] " o "[ARTICULO] "
        //       + super.toString() + " | Palabras: " + palabras
        return null;
    }
}
