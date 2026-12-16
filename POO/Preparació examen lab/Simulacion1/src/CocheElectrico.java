/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class CocheElectrico extends Vehiculo{
   private int plazas;
   private Bateria bateria;

    public CocheElectrico(String matricula, String marca, int plazas, int capacidadKwh) {
        super(matricula, marca);
        this.plazas = plazas;
        this.bateria = new Bateria(capacidadKwh);
    }
    
    public double calcularTrifa(int dias){
        double factura = dias * PRECIO_BASE_DIA;
        if(this.plazas>5) return factura + 10*dias;
        return factura;
    }
    
  
   @Override
    public boolean necesitaRevision(){
        return (this.kmTotales-this.kmUltimaRevision)>=15000 || (this.bateria.getCiclosCarga()>=50);
    }
    
    public void pasarRevision(){
       this.kmUltimaRevision=this.kmTotales; 
    }
    
   @Override
    public double getCosteRevision(){
        return 120.0 + bateria.getCapacidadKwh()*0.5;
    }
    

}
