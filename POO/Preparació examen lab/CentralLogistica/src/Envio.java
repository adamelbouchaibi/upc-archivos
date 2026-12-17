/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public abstract class Envio implements Comparable<Envio> {
    protected String codigo;
    protected String destinatario;
    protected double pesoKg;
    protected boolean entregado;
    
    public Envio(String codigo, String destinatario, double pesoKg){
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.pesoKg = pesoKg;
        this.entregado = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }
    
    
    public boolean isEntregado(){
        return this.entregado;
    }
    
    public void marcarEntregado(){
        this.entregado = true;
    }
    
    public abstract double calcularCoste();
    
    @Override
    public int compareTo(Envio otro){
        double dif = this.calcularCoste()-otro.calcularCoste();
        
        if(dif != 0){
            return (int) dif;
        }else return this.codigo.compareTo(otro.codigo);
    }

    @Override
    public String toString() {
        return "Envio{" + "codigo=" + codigo + ", destinatario=" + destinatario + ", coste=" + this.calcularCoste() + ", entregado=" + entregado + '}';
    }
    
    
}
