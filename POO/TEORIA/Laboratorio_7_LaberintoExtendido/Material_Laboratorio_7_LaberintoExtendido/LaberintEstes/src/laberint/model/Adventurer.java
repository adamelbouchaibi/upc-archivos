package laberint.model;

import java.util.Iterator;

/** Atributs i mètodes de l'Aventurer. */
public class Adventurer {
    
    // Atributs
    private Room room = null;
    private int encumbrance;
    private java.util.TreeMap<java.lang.String,Item> inventory;
    public static final int INVENTORY_IS_FULL = 2;
    private static final int MAX_ENCUMBRANCE = 15;
    private String name;
    public static final int NO_SUCH_EXIT=1;
    public static final int NO_SUCH_ITEM_IN_INVENTORY = 3;
    public static final int NO_SUCH_ITEM_IN_ROOM = 4;
    public static final int NO_SUCH_ELEMENT_IN_ROOM = 5;
    public static final int OK_ACTION = 0;
    public static final int ELEMENT_USED = 1;
    public static final int WRONG_KEY = 2;
    
    // Mètode constructor
    public Adventurer(String name, Room startLocation){
        this.name=name;
        this.room=startLocation;
        this.encumbrance=0;
        this.inventory=new java.util.TreeMap<>();
    }
    
    // Mètodes
    public int move (String exitName){
        if(room.nextRoom(exitName)!=null){
            room = room.nextRoom(exitName);
            return OK_ACTION;
        }
        
        return NO_SUCH_EXIT;
    }
    public int pickUp(String itemName){
        itemName=itemName.toLowerCase();
        Item n =room.retrieveItem(itemName);
        if(n != null){
            if(this.encumbrance+n.getEncumbrance()<=MAX_ENCUMBRANCE){
                this.encumbrance+=n.getEncumbrance();
                this.inventory.put(itemName, n);
                return OK_ACTION;
                
            }else {
                room.putItem(n);
                return INVENTORY_IS_FULL;
            }
        }
        
        return NO_SUCH_ITEM_IN_ROOM;
    }
    
    public int drop (String itemName){
        Item i = inventory.remove(itemName.toLowerCase());
        
        if(i!=null){
            room.putItem(i);
            this.encumbrance-=i.getEncumbrance();
            return OK_ACTION;
        }else {
            return NO_SUCH_ITEM_IN_INVENTORY;
        }
        
    }
    public Room getCurrentLocation(){
        return this.room;
    }
    
    /** Retorna un String amb les dades de tots els items de l'inventari de l'aventurer.
     * @return Iterador.
     */
    public String inventoryToString() {
        String text = "";
        Iterator<Item> itItems = this.inventory.values().iterator();
        if (itItems.hasNext() == false) {
            text = "No tens cap item.\n";
        } else {
            while (itItems.hasNext()) {
                Item item = itItems.next();
                text += item.toString() + "\n";
            }
        }
        return text;
    }
    
    public  int useItemOnElement(String itemName, String elementName){
        return 0 ; //Es para que no me moleste el compilador
    }
}
