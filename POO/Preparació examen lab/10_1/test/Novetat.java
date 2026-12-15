/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Novetat extends Pelicula{

    public Novetat(String titol, String llistaActors, int duracio, String idioma) {
        super(titol, llistaActors, duracio, idioma);
    }
    
    @Override
    public String toString(){
        return "NOVETAT \n" + super.toString();
    }
    
}
