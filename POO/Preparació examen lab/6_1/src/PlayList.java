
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
}
