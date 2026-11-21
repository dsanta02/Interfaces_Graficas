/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

/**
 *
 * @author dilan
 */
public class hilo_1 extends Thread{
    
    recurso_compartido vaso;

    public hilo_1(String nombre, recurso_compartido vaso) {
        super(nombre);
        this.vaso = vaso;
    }
    
    @Override
    public void run() {
    
        synchronized (vaso) {
            
            while(vaso.consultarVeces() <= 3) {
                
                if (vaso.estaLLeno()) {
                    System.out.println("el vaso esta lleno");
                    vaso.notify();
                    try {
                        vaso.wait();
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }
                } else {
                    System.out.println("el vaso esta vacio");
                    vaso.llenarVaso();
                    System.out.println("vaso lleno");
                    vaso.retardar();
                
            }
            
        }
    }
        System.out.println("el camarero recoje todo y se va");
}
}
