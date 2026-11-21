/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

/**
 *
 * @author dilan
 */
public class hilo_2 implements Runnable{
    
        recurso_compartido vaso;

    public hilo_2(String nombre, recurso_compartido vaso) {
        this.vaso = vaso;
    }

    @Override
    public void run() {
     
        synchronized (vaso) {
            
            while(vaso.consultarVeces() <= 3){
                
                if (!vaso.estaLLeno()) {
                    vaso.notify();
                    System.out.println("el cliente dice q el vaso esta vacio");
                    try {
                        vaso.wait();
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }
                } else {
                    vaso.vaciarVaso();
                    System.out.println("el cliente se bebe el vaso");
                    vaso.incrementarVeces();
                    vaso.retardar();
                }
                
            }
            
            vaso.notify();
            
        }
        
        System.out.println("el cliente esta borracho y se va");
    }
    
}
