/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class EnvioExpress extends Envio{
    
    private int horasMaximas; 

    public EnvioExpress(String codigo, String destinatario, double pesoKg, int horasMaximas) {
        super(codigo, destinatario, pesoKg);
        this.horasMaximas = horasMaximas;
    }

    public int getHorasMaximas() {
        return horasMaximas;
    }
    
    @Override
    public double calcularCoste(){
        double total = 12.0 + 2.5*this.pesoKg;
        if(this.horasMaximas<=24) return total + 8.0;
        return total;
    }
    
}
