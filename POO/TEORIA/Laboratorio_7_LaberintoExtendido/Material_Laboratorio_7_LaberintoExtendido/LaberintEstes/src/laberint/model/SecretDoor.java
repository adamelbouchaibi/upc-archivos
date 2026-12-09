/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laberint.model;

/**
 *
 * @author adam.el.bouchaibi
 */
public class SecretDoor extends SecretElement{
    private Room hiddenR;
    
    public SecretDoor(String name, Item keyModel, Room here, Room hiddenR){
        super(name, keyModel, here);
        this.hiddenR=hiddenR;
    }
    
    public int use(Item key){
        if(super.use(key)==OK_ACTION){
            where.connect(hiddenR,name);
            return OK_ACTION;
        }
        
        return super.use(key);
    }
}
