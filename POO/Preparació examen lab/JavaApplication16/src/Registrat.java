
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Registrat extends Usuari{
    
    private String nom;
    private String email;
    private String password;

    public Registrat(int sessioID, String nom, String email, String password) {
        super(sessioID);
        this.nom = nom;
        this.email = email;
        this.password = password;
    }

 
    @Override
    public boolean iniciaSessio() {
        Scanner lector = new Scanner(System.in);
        System.out.print("Introdueix la teva constrasenya: ");
        String pass = lector.nextLine();
        
        if(this.password.equals(pass)){
            return true; }
        return false;
    }

    @Override
    public boolean teOfertaProducte(int idProducte) {
        return false;
    }

   
}
