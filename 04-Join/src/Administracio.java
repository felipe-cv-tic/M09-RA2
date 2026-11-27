public class Administracio {
    private static final int NUM_POBLACIO_ACTIVA = 50;
    private Treballador[] poblacioActiva;

    public Administracio() {
        poblacioActiva = new Treballador[NUM_POBLACIO_ACTIVA];
        for (int i = 0; i < NUM_POBLACIO_ACTIVA; i++) {
            poblacioActiva[i] = new Treballador("Ciutadà-" + i, 25000, 20, 65);
        }
    }

    public static void main(String[] args) {
        Administracio admin = new Administracio();
        for (Treballador t : admin.poblacioActiva) {
            t.start();
        }

        for (Treballador t : admin.poblacioActiva) {
            try {
                t.join();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        for (Treballador t : admin.poblacioActiva) {
            System.out.printf("%s  -> edat: %d / total: %.2f%n", t.getName(), t.getEdat(), t.getCobrat());
        }
    }
}
