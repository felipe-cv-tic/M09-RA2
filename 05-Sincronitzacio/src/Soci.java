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

    }
}
