package ignasi.cano.ra1.aea12.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CalculLloguerEnParalelSenseRetorn {

    private static final List<Immoble> llistaCompartida = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== EXEMPLE: Lloguers sense retorn (Package app2.lloguers) ===");

        List<Immoble> immobles = Arrays.asList(
                new Immoble(1, "Carrer Major 10", "Pis", 1200, 19.0, 5.0),
                new Immoble(2, "Placa Catalunya 5", "Local", 2500, 19.0, 10.0),
                new Immoble(3, "Avinguda Diagonal 50", "Garatge", 150, 19.0, 2.0)
        );

        List<CompletableFuture<Void>> futures = new ArrayList<>();

        for (Immoble i : immobles) {
            futures.add(calcularIngresNetSenseRetorn(i));
        }

        // Esperar que totes les tasques acabin
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        System.out.println("\nLlista compartida:");
        synchronized (llistaCompartida) {
            llistaCompartida.forEach(System.out::println);
        }
    }

    private static CompletableFuture<Void> calcularIngresNetSenseRetorn(Immoble i) {
        return CompletableFuture.runAsync(() -> {
            try {
                // Simulem un temps de procés aleatori entre 100 i 1000ms
                // per demostrar que l'ordre de la llista pot canviar
                long delay = (long) (Math.random() * 900 + 100);
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            i.calcularIngresNet();
            synchronized (llistaCompartida) {
                llistaCompartida.add(i);
            }
        });
    }
}
