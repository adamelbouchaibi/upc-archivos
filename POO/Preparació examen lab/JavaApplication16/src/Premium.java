
import java.util.HashMap;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Premium extends Registrat{
    
    //Assumim que un producte pot tenir només una oferta
    
    private HashMap<Integer,Oferta> ofertes;

    public Premium(int sessioID,String nom, String email, String password) {
        super(sessioID,nom, email, password);
        this.ofertes= new HashMap<>();
    }
    
    public boolean teOfertaProducte(int idProducte){
       if(this.ofertes.containsKey(idProducte)) return true;
       return false;
    }
    
    
}
