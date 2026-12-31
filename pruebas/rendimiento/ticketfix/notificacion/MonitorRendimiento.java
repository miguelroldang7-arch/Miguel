package ticketfix.notificacion;

import java.io.PrintStream;
import java.util.Arrays;

public class MonitorRendimiento {
    private static final int REPETICIONES = 5;

    public static void main(String[] args) {
        String modo = args.length > 0 ? args[0] : "antes";
        int cantidad = args.length > 1 ? Integer.parseInt(args[1]) : 20000;
        PrintStream informe = System.err;
        PrintStream original = System.out;

        if (modo.equals("despues")) {
            ConfiguracionSalida.usarSalidaConBuffer();
        }

        Canal[] canales = Canal.values();
        ejecutar(canales, 2000, new long[1]);

        long[] tiempos = new long[REPETICIONES];
        long errores = 0;
        for (int r = 0; r < REPETICIONES; r++) {
            long[] err = new long[1];
            long inicio = System.nanoTime();
            ejecutar(canales, cantidad, err);
            tiempos[r] = System.nanoTime() - inicio;
            errores += err[0];
        }
        ConfiguracionSalida.vaciar();

        Arrays.sort(tiempos);
        long mediana = tiempos[REPETICIONES / 2];
        double ms = mediana / 1e6;
        double usPorNotif = mediana / 1e3 / cantidad;
        double porSegundo = cantidad / (mediana / 1e9);

        informe.printf("Modo: %s | Notificaciones por ronda: %d | Rondas: %d | "
            + "Tiempo por ronda (mediana): %.2f ms | Por notificacion: %.2f us | "
            + "Rendimiento: %.0f notif/s | Errores: %d%n",
            modo, cantidad, REPETICIONES, ms, usPorNotif, porSegundo, errores);

        System.setOut(original);
    }

    private static void ejecutar(Canal[] canales, int cantidad, long[] errores) {
        for (int i = 0; i < cantidad; i++) {
            try {
                NotificadorTicket.porCanal(canales[i % canales.length])
                    .notificar("Ticket #" + i + " actualizado");
            } catch (RuntimeException e) {
                errores[0]++;
            }
        }
    }
}
