/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class TestPlaylist {
    
    public static final void main(String args []){
        Canço c1 = new Canço("Me muevo con dios","Cruzzi", 5);
        Canço c2 = new Canço("El tiempo corre mas que yo","Faenna", 3);
        Canço c3 = new Canço("Jjjj","Hoke", 3);
        Canço c4 = new Canço("Faxxxx","Cruzzi", 5);
        Canço c5 = new Canço("No canto por cantar","Faenna", 4);
        
        PlayList a = new PlayList();
        
        a.afegeixCanço(c1);
        a.afegeixCanço(c2);
        a.afegeixCanço(c3);
        a.afegeixCanço(c4);
        a.afegeixCanço(c5);
        
        System.out.println(a.duradaTotal());
        System.out.println(a.eliminaPerArtista("Cruzzi"));
        
    }
    
}
