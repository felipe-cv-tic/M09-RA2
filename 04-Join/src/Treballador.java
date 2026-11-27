import java.util.Random;

public class Treballador extends Thread {
    private float souAnualBrut;
    private int edatIniciTreball;
    private int edatFiTreball;
    private int edatActual;
    private float cobrat;
    private Random rnd;

    public Treballador(String nom, float souAnualBrut, int edatIniciTreball, int edatFiTreball) {
        super(nom);
        this.souAnualBrut = souAnualBrut;
        this.edatIniciTreball = edatIniciTreball;
        this.edatFiTreball = edatFiTreball;
        this.edatActual = 0;
        this.cobrat = 0.0f;
        this.rnd = new Random();
    }

    public void cobra() {
        cobrat += souAnualBrut / 12;
    }

    public void pagaImpostos() {
        cobrat -= souAnualBrut / 12 * 0.24f;
    }

    public float getCobrat() {
        return cobrat;
    }

    public int getEdat() {
        return edatActual;
    }

    @Override
    public void run() {
        for (edatActual = 0; edatActual < edatFiTreball; edatActual++) {
            if (edatActual >= edatIniciTreball) {
                for (int mes = 0; mes < 12; mes++) {
                    cobra();
                    pagaImpostos();
                }
            }
        }
    }
}
