/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public abstract class Pelicula {
    protected String titol;
    protected String llistaActors;
    protected int duracio;
    protected String idioma;

    public Pelicula(String titol, String llistaActors, int duracio, String idioma) {
        this.titol = titol;
        this.llistaActors = llistaActors;
        this.duracio = duracio;
        this.idioma = idioma;
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Títol: ").append(this.titol).append("\n");
        sb.append("Llista d'actors: ").append(this.llistaActors).append("\n");
        sb.append("Duració: ").append(this.duracio).append("\n");
        sb.append("Idioma: ").append(this.duracio).append("\n");
        
        return sb.toString();
    }
    
    public double getPreu(){
        return 9.0;
    }

    public String getTitol() {
        return titol;
    }
    
    
    
}
