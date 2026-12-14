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

    public Reposicio(String titiol, String llistaActors, int duracio, String idioma, boolean deTemporada) {
        super(titiol, llistaActors, duracio, idioma);
        this.deTemporada = deTemporada;
    }
    
    @Override
    public double getPreu(){
        
        if(this.deTemporada) return 6.0;
        return 3.0;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if(this.deTemporada)
            sb.append("Reposició de TEMPORADA");
        else sb.append("Reposició fora de temporada");
        
        sb.append("Titiol=").append(titiol);
        sb.append("\nLlistaActors=").append(llistaActors);
        sb.append("\nDuracio=").append(duracio);
        sb.append("\nidioma=").append(idioma);
        return sb.toString();
    }
}
