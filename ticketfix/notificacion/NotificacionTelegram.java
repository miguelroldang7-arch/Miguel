package ticketfix.notificacion;

public class NotificacionTelegram implements EstrategiaNotificacion {
    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println("Enviando TELEGRAM: " + mensaje);
    }
}
