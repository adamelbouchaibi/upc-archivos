
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Comparator;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author adamelbouchaibi
 */
public class CentralLogistica {
    private HashMap<String,Envio> envios;
    
    public CentralLogistica(){
        envios = new HashMap<>();
    }
    
    public boolean registrarEnvio(Envio e){
        if(e == null || this.envios.containsKey(e.getCodigo()) || e.getPesoKg()<=0){
            return false;
        }
        this.envios.put(e.getCodigo(), e);
        return true;
    }
    
    public boolean entregarEnvio(String codigo){
        if(this.envios.get(codigo).isEntregado() || !this.envios.containsKey(codigo)) return false;
        this.envios.get(codigo).marcarEntregado();
        return true;
    }
    
    public double calcularIngresosPendientes(){
        double total = 0;
        Envio n;
        Iterator <Envio> it= this.envios.values().iterator();
        while(it.hasNext()){
            n = it.next();
            if(!n.isEntregado()){
            total+= n.calcularCoste();}
        }
        
        return total;
    }
    
    public ArrayList<Envio> obtenerRankingPendientes(){
        Iterator <Envio> it = this.envios.values().iterator();
        ArrayList<Envio> pendientes = new ArreyList<>();
        
        Envio n;
        
        while(it.hasNext()){
            n=it.next();
            if(!n.isEntregado()){
                pendientes.add(n);
            }
        }
        Collections.sort(pendientes);
        return pendientes;
    }

    
}
