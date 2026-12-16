package foro;

public abstract class Publicacion implements Comparable<Publicacion> {

    protected String id;
    protected String titulo;
    protected Autor autor;
    protected int likes;

    public Publicacion(String id, String titulo, Autor autor) {
        // TODO: Implementar (likes empieza a 0)
    }

    public String getId() {
        // TODO: Implementar
        return null;
    }

    public String getTitulo() {
        // TODO: Implementar
        return null;
    }

    public Autor getAutor() {
        // TODO: Implementar
        return null;
    }

    public int getLikes() {
        // TODO: Implementar
        return 0;
    }

    public void agregarLike() {
        // TODO: Implementar (+1 likes y +1 karma al autor)
    }

    public abstract double calcularPuntuacion();

    @Override
    public int compareTo(Publicacion otra) {
        // TODO: Implementar (mayor a menor puntuacion; empate -> titulo A-Z)
        return 0;
    }

    @Override
    public String toString() {
        // TODO: Implementar -> "[ID] Titulo - por @nick (karma: X) | Likes: Y | Puntuacion: Z"
        return null;
    }
}
