package pe.ef.gestion.service;
public class NotificadorAdapter implements Notificador { private final NotificadorLegacy legacy; public NotificadorAdapter(NotificadorLegacy l){legacy=l;} public void enviar(String destino,String texto){legacy.enviar(destino,texto);} }
