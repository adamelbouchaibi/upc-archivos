/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class EnvioEstandar extends Envio {
    private boolean fragil;

    public EnvioEstandar(String codigo, String destinatario, double pesoKg, boolean fragil) {
        super(codigo, destinatario, pesoKg);
        this.fragil = fragil;
    }
    
    @Override
    public double calcularCoste(){
        double total = 5.0 + 1.5*this.pesoKg;
        if(this.fragil) return total + 4;
        return total;
    }
}
