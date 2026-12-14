
import java.util.HashMap;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Cinema {
    private String nom;
    private String direccio;
    private int telefon;
    
    //Suposant que les películes tenen noms unics utilitzrem un HashMap
    private HashMap<String,Pelicula> novetats;
    private HashMap<String, Pelicula> reposicions;
    
    //  Implementem el mètode constructor

    public Cinema(String nom, String direccio, int telefon) {
        this.nom = nom;
        this.direccio = direccio;
        this.telefon = telefon;
        this.novetats = new HashMap<>();
        this.reposicions = new HashMap<>();
    }
    
    
    
   
}
