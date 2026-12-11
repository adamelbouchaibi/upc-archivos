/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Canço {
    private String titol;
    private String artista;
    private int durada;
    
    public Canço(String titol, String artista, int durada){
        this.titol=titol;
        this.artista=artista;
        this.durada=durada;
       
    }
    
    public String getTitol() {
        return this.titol;
    }
    
    public String getArtista(){
        return this.artista;
    }
    
    public int getDurada(){
        return this.durada;
    }
    
    public void setTitol(String titol){
        this.titol=titol;
    }
    
    public void setArtista(String artista){
        this.titol=artista;
    }
    
    public void setDurada(int durada){
        this.durada=durada;
    }
    
    @Override
    public String toString(){
        
        StringBuilder sb = new StringBuilder();
        
        sb.append("Titol : ").append(this.titol).append(" \n Artista: ").append(this.artista).append("\n Durada: ").append(this.durada);
        
        return sb.toString();
    }
    
    
}
