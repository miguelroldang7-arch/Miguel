package ticketfix.notificacion;

import java.io.PrintStream;

public class MonitorRendimiento {
    private static final int REPETICIONES = 5;

    public static void main(String[] args) {
        String modo = args.length > 0 ? args[0] : "antes";
        int cantidad = args.length > 1 ? Integer.parseInt(args[1]) : 20000;
        PrintStream informe = System.err;
        PrintStream original = System.out;

        if (modo.equals("despues")) {
            // Optimizacion: salida con buffer para envios masivos.
            ConfiguracionSalida.usarSalidaConBuffer();
        }

        long inicio = System.nanoTime();
        for (int r = 0; r < REPETICIONES; r++) {
            for (int i = 0; i < cantidad; i++) {
                System.out.println("Notificacion #" + i + " - lote " + r);
            }
        }
        if (modo.equals("despues")) {
            ConfiguracionSalida.vaciar();
        }
        long fin = System.nanoTime();

        double ms = (fin - inicio) / 1_000_000.0;
        informe.printf("Modo: %s | Repeticiones: %d | Cantidad: %d | Tiempo total: %.2f ms%n",
            modo, REPETICIONES, cantidad, ms);

        if (modo.equals("despues")) {
            System.setOut(original);
        }
    }
}
