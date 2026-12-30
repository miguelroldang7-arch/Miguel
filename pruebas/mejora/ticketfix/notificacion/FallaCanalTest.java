package ticketfix.notificacion;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

public class FallaCanalTest {

    @Test
    public void fallaDelCanalSePropagaAlCliente() {
        NotificadorTicket n = new NotificadorTicket(m -> {
            throw new IllegalStateException("canal caido");
        });
        try {
            n.notificar("Ticket 1");
            fail("Se esperaba una excepcion del canal");
        } catch (IllegalStateException e) {
            assertEquals("canal caido", e.getMessage());
        }
    }

    @Test
    public void mensajeGrandeSeEntregaCompleto() {
        final String[] recibido = new String[1];
        NotificadorTicket n = new NotificadorTicket(m -> recibido[0] = m);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb.append('x');
        }
        n.notificar(sb.toString());
        assertEquals(10000, recibido[0].length());
    }

    @Test
    public void despuesDeUnaFallaElNotificadorSigueOperativo() {
        NotificadorTicket n = new NotificadorTicket(m -> {
            throw new IllegalStateException("canal caido");
        });
        try {
            n.notificar("Ticket 1");
        } catch (IllegalStateException e) {
            // falla esperada
        }
        n.setCanal(Canal.EMAIL);
        n.notificar("Ticket 2");
    }
}
