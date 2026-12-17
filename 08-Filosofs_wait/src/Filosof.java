import java.util.Random;

public class Filosof extends Thread {
    private int numero;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random rnd;

    public Filosof(int numero) {
        super("Fil" + numero);
        this.numero = numero;
        gana = 0;
        rnd = new Random();
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void menjar() {
        agafarForquilles();
        System.out.println(getName() + " menja");
        dormir(1000, 2000);
        System.out.println(getName() + " ha acabat de menjar");
        gana = 0;
        dixarForquilles();
    }

    public void agafarForquilles() {
        while (true) {
            if (agafarForquillaEsquerra()) {
                if (agafarForquillaDreta()) {
                    System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero() + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
                    return;
                }
                dixarForquilla(forquillaEsquerra);
                gana++;
                esperarForquilla(forquillaDreta, "dreta");
            } else {
                gana++;
                esperarForquilla(forquillaEsquerra, "esq");
            }
        }
    }

    public boolean agafarForquillaEsquerra() {
        System.out.println(getName() + " intenta agafar forquilla esquerra");
        return agafarForquilla(forquillaEsquerra);
    }

    public boolean agafarForquillaDreta() {
        return agafarForquilla(forquillaDreta);
    }

    public void dixarForquilles() {
        dixarForquilla(forquillaEsquerra);
        dixarForquilla(forquillaDreta);
    }

    public void pensar() {
        System.out.println(getName() + " pensant");
        dormir(1000, 2000);
    }

    private boolean agafarForquilla(Forquilla forquilla) {
        synchronized (forquilla) {
            if (forquilla.getPropietari() != Forquilla.LLIURE) {
                return false;
            }
            forquilla.setPropietari(numero);
            return true;
        }
    }

    private void dixarForquilla(Forquilla forquilla) {
        synchronized (forquilla) {
            forquilla.setPropietari(Forquilla.LLIURE);
            forquilla.notifyAll();
        }
    }

    private void esperarForquilla(Forquilla forquilla, String costat) {
        synchronized (forquilla) {
            if (forquilla.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla " + costat + " en mans de:" + forquilla.getPropietari());
                try {
                    forquilla.wait(temps(500, 1000));
                } catch (InterruptedException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private void dormir(int min, int max) {
        try {
            Thread.sleep(temps(min, max));
        } catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private int temps(int min, int max) {
        return min + rnd.nextInt(max - min + 1);
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}
