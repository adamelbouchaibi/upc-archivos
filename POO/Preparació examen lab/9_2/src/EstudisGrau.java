import java.util.HashMap;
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
    private HashMap<Integer,Assignatura> plaEstudis;

    public EstudisGrau(String titulacio) {
        this.titulacio = titulacio;
        this.plaEstudis = new HashMap<>();
    }
    
}
