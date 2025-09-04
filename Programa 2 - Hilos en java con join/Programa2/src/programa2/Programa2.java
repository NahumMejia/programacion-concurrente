package programa2;

import java.util.Random;

public class Programa2 {
    public static void main(String [] args) throws InterruptedException {
        Random rand = new Random();

        Hilo hilo1 = new Hilo("Hilo1",3000);
        Hilo hilo2 = new Hilo("Hilo2",3000);
        Hilo hilo3 = new Hilo("Hilo3",3000);

        hilo1.start();
        hilo2.start();
        hilo3.start();

        hilo1.join();
        hilo2.join();
        hilo3.join();

        System.out.println("Todos los hilos han terminado");
    }
}