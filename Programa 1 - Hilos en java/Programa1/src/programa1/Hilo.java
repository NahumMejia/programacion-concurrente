package programa1;

public class Hilo extends Thread {
    private int sleepTime;

    public Hilo(String name, int sleepTime) {
        super(name);
        this.sleepTime = sleepTime;
    }

    public void run() {
        System.out.println(getName() + " ha iniciado");
        try {
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            System.out.println("El hilo fue interrumpido");
        }
        System.out.println(Thread.currentThread().getName() + " ha terminado");
    }
}
