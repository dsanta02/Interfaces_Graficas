/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

/**
 *
 * @author dilan
 */
public class pruebas {
    
    public static void main(String[] args) {
        
        recurso_compartido vaso = new recurso_compartido();
        
        Thread h2 = new Thread(new hilo_2("ana", vaso));
        
        hilo_1 h1 = new hilo_1("pepe", vaso);
        
//        System.out.println("el hilo " + Thread.currentThread().getName() + " no se q sale aqui");
        
        h1.start();
        h2.start();
        
        try {
            h1.join();
            h2.join();
        } catch (InterruptedException e) {
        }
    }
    
}
