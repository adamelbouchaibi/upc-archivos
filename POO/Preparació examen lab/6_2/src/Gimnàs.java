
import java.util.ArrayList;
import java.util.HashMap;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Gimnàs {
    private HashMap<String, Soci> membres;
    private ArrayList<String> historial;

    public Gimnàs() {
        membres = new HashMap<>();
        historial = new ArrayList<>();
    }
    
    public boolean altaSoci(Soci s){
       if(membres.containsKey(s.getDni())){
           return false;
       } 
       
       membres.put(s.getDni(), s);
       return true;
    }
    
    
}
