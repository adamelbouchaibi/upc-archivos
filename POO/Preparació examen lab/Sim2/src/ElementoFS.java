/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public abstract class ElementoFS implements Comparable<ElementoFS> {
    protected String nombre;
    protected Carpeta padre;
    
    public ElementoFS(String nombre){
        this.nombre = nombre;
        padre = null;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public Carpeta getPadre(){
        return this.padre;
    }
    
    public String getRutaAbsoluta(){
        StringBuilder sb = new StringBuilder();

        ElementoFS fs = this;
        
        while(fs != null){
            sb.append("/").append(fs.nombre);
            fs = this.getPadre();
        }
        
        return sb.toString();
    }
    
    public abstract int getTamanyo();
    
     
 
}
