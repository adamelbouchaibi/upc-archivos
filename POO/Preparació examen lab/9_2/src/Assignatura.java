/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Assignatura implements Comparable{
    private String nom;
    private int codi;
    private int curs;

    public Assignatura(String nom, int codi, int curs) {
        this.nom = nom;
        this.codi = codi;
        this.curs = curs;
    }
    
   @Override
   public String toString(){
       StringBuilder sb = new StringBuilder();
       sb.append("Assignautra: ").append(nom).append("\n");
       sb.append("Codi: ").append(codi).append("\n");
       sb.append("Curs: ").append(curs).append("\n");
   return sb.toString();
   }

    @Override
    public int compareTo(Object o1) {
        Assignatura o=(Assignatura) o1;
        if(this.curs>o.curs){
            return this.curs-o.curs;
        } else if (this.curs<o.curs){
            return this.curs-o.curs;
        } else {
            return this.nom.compareTo(o.nom);
        }
    }

    public int getCodi() {
        return codi;
    }

  
}
