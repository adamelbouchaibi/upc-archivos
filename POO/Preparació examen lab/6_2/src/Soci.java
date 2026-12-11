/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Soci {
    
    private String dni;
    private String nom;
    private double quotaMensual;

    public Soci(String dni, String nom, double quotaMensual) {
        this.dni = dni;
        this.nom = nom;
        this.quotaMensual = quotaMensual;
    }

    public String getDni() {
        return dni;
    }

    public String getNom() {
        return nom;
    }

    public double getQuotaMensual() {
        return quotaMensual;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setQuotaMensual(double quotaMensual) {
        this.quotaMensual = quotaMensual;
    }

    @Override
    public String toString() {
        return "Dni=" + dni + ", Nom=" + nom + ", QuotaMensual=" + quotaMensual;
    }
    
    
}
