/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laberint.model;

/**
 *
 * @author adam.el.bouchaibi
 */
public class SecretElement {
   //CTE
    public static final int OK_ACTION=0;
    public static final int ELEMENT_USED=1;
    public static final int WRONG_KEY=2;
    
    protected String name;
    protected boolean used;
    protected Item keyModel;
    protected Room where;
    
    public SecretElement(String name, Item model, Room here){
        this.name=name;
        this.keyModel=model;
        this.where=here;
        used=false;
    }
    
    public int use(Item key) {
        if(!this.used){
            if(this.keyModel.equals(key)){
                this.used=true;
                return OK_ACTION;
            } else {
                return WRONG_KEY;
            }
        }
        return ELEMENT_USED;
    }
    
    public String getName(){
        return this.name;
    }
    
}
