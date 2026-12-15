/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Reposicio extends Pelicula{
    
    private boolean deTemporada;

    public Reposicio(boolean deTemporada, String titol, String llistaActors, int duracio, String idioma) {
        super(titol, llistaActors, duracio, idioma);
        this.deTemporada = deTemporada;
    }
    
    public String toString(){
        return "REPOSICIO \n"+super.toString();
    }
    
    public double getPreu(){
        if(this.deTemporada) return 6.0;
        return 3.0;
    }
    
}
