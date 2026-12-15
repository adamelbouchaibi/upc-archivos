/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Convidat extends Usuari {

    public Convidat(int sessioID) {
        super(sessioID);
    }
    
    public boolean iniciaSessio(){
        return true;
    }
    
    public boolean teOfertaProducte(int dProducte){
        return false;
    }
    
}
