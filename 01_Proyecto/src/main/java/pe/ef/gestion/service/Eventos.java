package pe.ef.gestion.service;
import pe.ef.gestion.domain.Estado; import java.time.*; import java.util.*; import org.springframework.stereotype.Component;
@Component public class Eventos {
 public record Evento(Long solicitudId,Estado anterior,Estado nuevo,LocalDateTime fecha){}
 public interface Suscriptor { void aceptar(Evento e); }
 private final List<Suscriptor> suscriptores=new ArrayList<>();
 public Eventos(){suscriptores.add(new ClienteSuscriptor(new NotificadorAdapter(new NotificadorLegacy())));suscriptores.add(new AuditoriaSuscriptor());}
 public void suscribir(Suscriptor s){suscriptores.add(s);} public void publicar(Evento e){suscriptores.forEach(s->s.aceptar(e));}
 static class ClienteSuscriptor implements Suscriptor {private final Notificador n; ClienteSuscriptor(Notificador n){this.n=n;} public void aceptar(Evento e){n.enviar("solicitud-"+e.solicitudId(),"Estado actualizado: "+e.nuevo());}}
 static class AuditoriaSuscriptor implements Suscriptor {public void aceptar(Evento e){System.out.printf("AUDIT id=%s anterior=%s nuevo=%s fecha=%s%n",e.solicitudId(),e.anterior(),e.nuevo(),e.fecha());}}
}
