import java.util.Random;

public class Soci extends Thread {
    private Compte compte;
    private float aportacio = 10f;
    private int esperaMax = 100;
    private Random rnd;
    private int maxAnys = 10;

    public Soci() {
        compte = Compte.getInstance();
        rnd = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        for (int any = 0; any < maxAnys; any++) {
            for (int mes = 0; mes < 12; mes++) {
                synchronized (compte) {
                    if (mes % 2 == 0) {
                        compte.setSaldo(compte.getSaldo() + aportacio);
                    } else {
                        compte.setSaldo(compte.getSaldo() - aportacio);
                    }
                }
                try {
                    Thread.sleep(rnd.nextInt(esperaMax));
                } catch (InterruptedException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
}
