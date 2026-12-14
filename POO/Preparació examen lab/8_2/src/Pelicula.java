/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Pelicula {
    protected String titiol;
    protected String llistaActors;
    protected int duracio;
    protected String idioma;

    public Pelicula(String titiol, String llistaActors, int duracio, String idioma) {
        this.titiol = titiol;
        this.llistaActors = llistaActors;
        this.duracio = duracio;
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NOVETAT \n");
        sb.append("Titiol=").append(titiol);
        sb.append("\nLlistaActors=").append(llistaActors);
        sb.append("\nDuracio=").append(duracio);
        sb.append("\nidioma=").append(idioma);
        return sb.toString();
    }
    
    public double getPreu(){
        return 9.0;
    }
    
}
