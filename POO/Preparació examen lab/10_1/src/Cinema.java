
import java.util.HashMap;
import java.util.Iterator;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Cinema {
    private String nom, direccio;
    private int telefon;
    
    //Suposant que els títols són unics utilitzarem un HashMap;
    
    private HashMap<String,Pelicula> cartellera; //Clau: titol

    public Cinema(String nom, String direccio, int telefon) {
        this.nom = nom;
        this.direccio = direccio;
        this.telefon = telefon;
        
        this.cartellera = new HashMap<>();
    }
    
    
    
    public void afegeixPelicula(Pelicula p){
        this.cartellera.put(p.getTitol(), p);
    }
    
    public void llistaCartellera(){
        System.out.println("=========== CARTELLERA ===========");
        
        Iterator i = this.cartellera.values().iterator();
        
        while(i.hasNext()){
            System.out.println(i.next());
        }
        
    }
}
