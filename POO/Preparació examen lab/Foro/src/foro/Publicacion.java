package foro;

public abstract class Publicacion implements Comparable<Publicacion> {

    protected String id;
    protected String titulo;
    protected Autor autor;
    protected int likes;

    public Publicacion(String id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.likes = 0;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public int getLikes() {
        return likes;
    }

    public void agregarLike() {
       this.likes ++;
       this.autor.sumarKarma(1);
    }

    public abstract double calcularPuntuacion();

    @Override
    public int compareTo(Publicacion otra) {
        if(this.calcularPuntuacion()!=otra.calcularPuntuacion()){
            return (int)(this.calcularPuntuacion()-otra.calcularPuntuacion());
        } else {
            return this.titulo.compareTo(otra.titulo);
        }
        
    }

    @Override
    public String toString() {
        // TODO: Implementar -> "[ID] Titulo - por @nick (karma: X) | Likes: Y | Puntuacion: Z"
        
        
        return null;
    }
}
