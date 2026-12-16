/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class Bateria {
    private double capacidadKwh;
    private int nivelCarga, ciclosCarga;

    public Bateria(double capacidadKwh, int nivelCarga, int ciclosCarga) {
        this.capacidadKwh = capacidadKwh;
        this.nivelCarga = nivelCarga;
        this.ciclosCarga = ciclosCarga;
    }

    public double getCapacidadKwh() {
        return capacidadKwh;
    }

    public int getNivelCarga() {
        return nivelCarga;
    }

    public int getCiclosCarga() {
        return ciclosCarga;
    }
    
    public boolean consumir(int porcentaje){
        if(porcentaje<=0 || porcentaje>this.nivelCarga) return false;        
        this.nivelCarga=this.nivelCarga-porcentaje;
        return true;
    }
    
    public void recargar(){
        if(this.nivelCarga<100){
            this.nivelCarga=100;
            this.ciclosCarga++;
        }
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Bateria ").append(this.capacidadKwh).append(" kWh (").append(this.nivelCarga);
        sb.append("%, ciclos: ").append(this.ciclosCarga).append(")");
        
        return sb.toString();
    }
}
