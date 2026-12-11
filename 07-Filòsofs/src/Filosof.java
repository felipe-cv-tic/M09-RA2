import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random rnd;

    public Filosof(String nom) {
        super(nom);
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
        while (true) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());
                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());
                    System.out.println("Filòsof: " + getName() + " menja");
                    esperar(1000, 2000);
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    gana = 0;
                    return;
                }
                forquillaEsquerra.setEnUs(false);
                System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
            }
            gana++;
            System.out.println("Filòsof: " + getName() + " gana=" + gana);
            esperar(500, 1000);
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        esperar(1000, 2000);
    }

    private void esperar(int min, int max) {
        try {
            Thread.sleep(min + rnd.nextInt(max - min));
        } catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}
