package ignasi.cano.ra1.aea12.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CalculLloguerEnParalelAmbRetorn {

    public static void main(String[] args) {
        System.out.println("=== EXEMPLE: Lloguers amb Retorn (Package app2.lloguers) ===");

        List<Immoble> immobles = Arrays.asList(
                new Immoble(1, "Carrer Major 10", "Pis", 1200, 19.0, 5.0),
                new Immoble(2, "Placa Catalunya 5", "Local", 2500, 19.0, 10.0),
                new Immoble(3, "Avinguda Diagonal 50", "Garatge", 150, 19.0, 2.0)
        );

        List<CompletableFuture<Double>> futures = new ArrayList<>();

        for (Immoble i : immobles) {
            futures.add(calcularIngresNetRetornant(i));
        }

        // Esperar que totes les tasques acabin
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        System.out.println("\nResultats retornats:");
        futures.forEach(f -> System.out.println("Ingres net: " + f.join() + " EUR"));
    }

    private static CompletableFuture<Double> calcularIngresNetRetornant(Immoble i) {
        return CompletableFuture.supplyAsync(() -> {
            i.calcularIngresNet();
            return i.getIngresNet();
        });
    }
}
