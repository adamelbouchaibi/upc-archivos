import java.util.Collections;
import java.util.HashMap;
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
public class EstudisGrau {
    private String titulacio;
    private LinkedList<Assignatura> plaEstudis;

    public EstudisGrau(String titulacio) {
        this.titulacio = titulacio;
        this.plaEstudis = new LinkedList();
    }
    
    public void addAssignatura(Assignatura a){
        plaEstudis.add(a);
    }
    
    public void llistaInfoAssignatures(){
        Collections.sort(plaEstudis);
        
        Iterator it = plaEstudis.iterator();
        
        while(it.hasNext()){
            System.out.println(it.next().toString());
        }
    }
}
