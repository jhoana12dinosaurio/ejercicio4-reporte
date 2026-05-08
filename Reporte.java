
// Reporte.java - Integrante A carga datos, Integrante B imprime el reporte ordenado
import java.util.*;

public class Reporte {

    // ── Integrante A: datos simulados con HashMap ──────────────────────────
    private final Map<String, Double> ventas = new HashMap<>();

    public Reporte() {
        // Ventas de la semana (día -> monto en $)
        ventas.put("Lunes", 1500.75);
        ventas.put("Martes", 2300.00);
        ventas.put("Miércoles", 1800.50);
        ventas.put("Jueves", 3100.20);
        ventas.put("Viernes", 4200.80);
        ventas.put("Sábado", 5000.00);
        ventas.put("Domingo", 800.30);
    }

    public Map<String, Double> getVentas() {
        return ventas;
    }

    // ── Integrante B: imprime el reporte ordenado ──────────────────────────

    /** Imprime el reporte ordenado de mayor a menor venta. */
    public void imprimirReporte() {
        List<Map.Entry<String, Double>> lista = new ArrayList<>(ventas.entrySet());

        // Ordenar de mayor a menor por monto
        lista.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        double total = lista.stream().mapToDouble(Map.Entry::getValue).sum();
        double promedio = total / lista.size();
        Map.Entry<String, Double> mejor = lista.get(0);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      REPORTE DE VENTAS SEMANALES     ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  %-12s  %20s  ║%n", "DÍA", "VENTAS ($)");
        System.out.println("╠══════════════════════════════════════╣");

        for (Map.Entry<String, Double> entry : lista) {
            System.out.printf("║  %-12s  %,20.2f  ║%n",
                    entry.getKey(), entry.getValue());
        }

        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  %-12s  %,20.2f  ║%n", "TOTAL", total);
        System.out.printf("║  %-12s  %,20.2f  ║%n", "PROMEDIO", promedio);
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  Mejor día: %-10s ($%,.2f)  ║%n",
                mejor.getKey(), mejor.getValue());
        System.out.println("╚══════════════════════════════════════╝");
    }

    // Fixes issue: 'Mejorar formato del reporte' → closes #1
    public static void main(String[] args) {
        Reporte reporte = new Reporte();
        reporte.imprimirReporte();
    }
}
