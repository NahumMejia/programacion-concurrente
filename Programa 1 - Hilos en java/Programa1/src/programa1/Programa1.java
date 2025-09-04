package programa1;

import java.util.Random;

public class Programa1 {
    public static void main(String[] args) {
        Random rand = new Random();

        int tiempo1,tiempo2,tiempo3;

        tiempo1 = rand.nextInt(1000,5000);
        tiempo2 = rand.nextInt(1000,5000);
        tiempo3 = rand.nextInt(1000,5000);

        Hilo hilo1 = new Hilo("Hilo 1", tiempo1);
        Hilo hilo2 = new Hilo("Hilo 2", tiempo2);
        Hilo hilo3 = new Hilo("Hilo 3", tiempo3);

        hilo1.start();
        hilo2.start();
        hilo3.start();

        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
            System.out.println("Error en el hilo principal");
        }

        System.out.println("Todos los hilos han terminado");
    }
}
