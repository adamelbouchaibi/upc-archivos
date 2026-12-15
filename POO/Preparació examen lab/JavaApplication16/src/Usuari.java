/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public abstract class Usuari{
    
    private int sessioID;
    
    public abstract boolean iniciaSessio();
    public boolean teOfertaProducte(int idProducte){
        return false;
    }

    public Usuari(int sessioID) {
        this.sessioID = sessioID;
    }
    
    
    
}
