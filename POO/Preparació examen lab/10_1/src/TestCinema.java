/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class TestCinema {
    
    public static void main(String[] args){
        Pelicula novetat1, novetat2, reposicio1;
        
        novetat1 = new Novetat("novetat1","llista 1",10,"CAT");
        novetat2 = new Novetat("novetat2","llista 2",11,"EN");
        reposicio1 = new Reposicio(true,"reposico1","llista 3",14,"CAT");
        
        Cinema cinema = new Cinema("AL","N",8813);
        cinema.afegeixPelicula(novetat1);
        cinema.afegeixPelicula(novetat2);
        cinema.afegeixPelicula(reposicio1);
        
        cinema.llistaCartellera();
        
        
    }
    
}
