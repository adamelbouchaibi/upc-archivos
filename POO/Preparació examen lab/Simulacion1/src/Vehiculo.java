/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public abstract class Vehiculo implements Comparable<Vehiculo>,Revisable{
    public static final double PRECIO_BASE_DIA = 25.0;
    private static int contadorId=1;
    
    protected String id;
    protected String matricula;
    protected String marca;
    protected int kmTotales;
    protected int kmUltimaRevision;
    protected boolean disponible;

    public Vehiculo(String matricula, String marca) {
        this.matricula = matricula;
        this.marca = marca;
        this.id = "V-" + contadorId; contadorId ++;
        this.disponible=true;
        this.kmTotales=0;
        this.kmUltimaRevision=0;
         
    }

    public String getId() {
        return id;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public int getKmTotales() {
        return kmTotales;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    public boolean registrarViaje(int km){
        if(km<=0) return false;
        this.kmTotales+=km;
        return true;
    }
    
    public abstract double calcularTarifa(int dias);
    
    @Override
    public int compareTo(Vehiculo otro){
        if(this.kmTotales-otro.kmTotales!=0){
            return this.kmTotales-otro.kmTotales;
        }else return this.matricula.compareTo(otro.matricula);
    
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(this.id).append("]").append(matricula).append("(").append(this.marca).append(") -");
        sb.append(this.kmTotales).append(" km | Disponible: ").append(this.disponible);
        
        return sb.toString();
    }
}
