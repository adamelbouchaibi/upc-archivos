/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laberint.model;

/**
 *
 * @author adam.el.bouchaibi
 */
public class SecretContainer extends SecretElement {
    
    private Item hidden;
    
    public SecretContainer(String name, Item keyModel, Room here, Item hidden){
        super(name,keyModel,here);
        this.hidden=hidden;
    }
    
    @Override
    public int use (Item key){
        if (super.use(key)==OK_ACTION){
            where.putItem(hidden);
            return OK_ACTION;
        }
        return super.use(key);
    }
    
    
}
