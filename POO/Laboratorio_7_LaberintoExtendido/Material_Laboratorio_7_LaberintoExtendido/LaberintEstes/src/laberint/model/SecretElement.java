/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laberint.model;

/**
 *
 * @author adamelbouchaibi
 */
public class SecretElement {
    public static final int OK_ACTION = 0;
    public static final int ELEMENT_USED = 1;
    public static final int WRONG_KEY = 2;
    protected String name;
    protected boolean used;
    protected Item keyModel;
    protected Room where;
    
    public SecretElement(String name, Item model, Room here){
        this.name=name;
        this.keyModel=model;
        this.where=here;
    }
    
    public String getName(){
        return this.name;
    }
    
    
    
}
