package foro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

public class Foro {

    private String nombre;
    private HashMap<String, Autor> autores;
    private HashMap<String, Publicacion> publicaciones;

    public Foro(String nombre) {
        // TODO: Implementar (inicializar nombre y los dos HashMap)
    }

    public boolean registrarAutor(Autor autor) {
        // TODO: Implementar (false si el nick ya existe)
        return false;
    }

    public boolean agregarPublicacion(Publicacion p) {
        // TODO: Implementar (id no repetido y autor registrado)
        return false;
    }

    public boolean darLike(String idPublicacion) {
        // TODO: Implementar
        return false;
    }

    public void listarRanking() {
        // TODO: Implementar (lista + Collections.sort + Iterator<Publicacion>)
    }

    public int contarPreguntasAbiertas() {
        // TODO: Implementar (instanceof + downcasting)
        return 0;
    }

    public Autor mejorAutor() {
        // TODO: Implementar (null si no hay autores)
        return null;
    }
}
