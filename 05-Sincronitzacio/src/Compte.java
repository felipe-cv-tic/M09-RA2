public class Compte {
    private float saldo;
    private static volatile Compte instancia;
    
    private Compte() {
        saldo = 0f;
    }
    public static Compte getInstance() {
        if (instancia == null) {
            synchronized (Compte.class) {
                if (instancia == null) {
                    instancia = new Compte();
                }
            }
        }
        return instancia;
    }

    public float getSaldo() {
        return saldo;
    }
    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
}
