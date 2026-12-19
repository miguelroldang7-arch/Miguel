package ticketfix.notificacion;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;

public final class ConfiguracionSalida {
    private ConfiguracionSalida() { }

    public static void usarSalidaConBuffer() {
        System.setOut(new PrintStream(
            new BufferedOutputStream(new FileOutputStream(FileDescriptor.out), 1 << 16), false));
    }

    public static void vaciar() {
        System.out.flush();
    }
}
