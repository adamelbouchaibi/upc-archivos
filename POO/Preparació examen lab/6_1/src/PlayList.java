
import java.util.Iterator;
import java.util.LinkedList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class PlayList {
    
    private LinkedList<Canço> Llista;
    
    public PlayList(){
        Llista = new LinkedList<>();
    }
    
    public void afegeixCanço (Canço canço){
        Llista.add(canço);
    }
    
    public int duradaTotal(){
        
        Iterator <Canço> i = Llista.iterator();
        int sum=0;
        
        while(i.hasNext()){
            sum+=i.next().getDurada();
        }
        
        return sum;
        
    }
    
    public int eliminaPerArtista(String artistaE){
        
        Iterator<Canço> it = Llista.iterator();
        int contador = 0;
        while(it.hasNext()){
            Canço aComparar = it.next();
            if(aComparar.getArtista().equals(artistaE)){
                contador++;
                Llista.remove(aComparar);
            }
            
        }
        return contador;
    }
}
