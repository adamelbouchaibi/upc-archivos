package foro;

public class TestForo {

    public static void main(String[] args) {
        Foro foro = new Foro("Foro POO");

        System.out.println("=== 1. Registro de autores ===");
        Autor ana = new Autor("ana");
        Autor marc = new Autor("marc");
        Autor fantasma = new Autor("fantasma");
        System.out.println("Registrar ana: " + foro.registrarAutor(ana));
        System.out.println("Registrar marc: " + foro.registrarAutor(marc));
        System.out.println("Registrar ana (duplicada): " + foro.registrarAutor(new Autor("ana")));

        System.out.println();
        System.out.println("=== 2. Publicaciones ===");
        Pregunta p1 = new Pregunta("P1", "Duda con HashMap", ana);
        Pregunta p2 = new Pregunta("P2", "Error en NetBeans", marc);
        Articulo a1 = new Articulo("A1", "Guia de Polimorfismo", ana, 500, true);
        Articulo a2 = new Articulo("A2", "Abstractas en Java", marc, 1500, false);
        System.out.println("Agregar P1: " + foro.agregarPublicacion(p1));
        System.out.println("Agregar P2: " + foro.agregarPublicacion(p2));
        System.out.println("Agregar A1: " + foro.agregarPublicacion(a1));
        System.out.println("Agregar A2: " + foro.agregarPublicacion(a2));
        System.out.println("Agregar ID duplicado: "
                + foro.agregarPublicacion(new Pregunta("P1", "Otra duda", marc)));
        System.out.println("Agregar autor no registrado: "
                + foro.agregarPublicacion(new Pregunta("P3", "Duda fantasma", fantasma)));

        System.out.println();
        System.out.println("=== 3. Interacciones ===");
        System.out.println("Like P1 (1): " + foro.darLike("P1"));
        System.out.println("Like P1 (2): " + foro.darLike("P1"));
        p1.agregarRespuesta();
        p1.marcarResuelta();
        p1.marcarResuelta();
        System.out.println("Like P2: " + foro.darLike("P2"));
        System.out.println("Like A1: " + foro.darLike("A1"));
        System.out.println("Like Z99: " + foro.darLike("Z99"));

        System.out.println();
        System.out.println("=== 4. Ranking ===");
        foro.listarRanking();

        System.out.println();
        System.out.println("=== 5. Estadisticas ===");
        System.out.println("Preguntas abiertas: " + foro.contarPreguntasAbiertas());
        System.out.println("Mejor autor: " + foro.mejorAutor());
    }
}
