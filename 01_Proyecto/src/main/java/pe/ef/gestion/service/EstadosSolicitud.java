package pe.ef.gestion.service;
import pe.ef.gestion.domain.*;import java.util.*;import org.springframework.stereotype.Component;
@Component public class EstadosSolicitud {
 public interface EstadoSolicitud {Estado valor();void validar(Solicitud solicitud,Estado destino,String detalle);}
 private abstract static class Base implements EstadoSolicitud {
  protected void permitir(boolean permitido,Estado actual,Estado destino){if(!permitido)throw new IllegalStateException("Transicion no permitida: "+actual+" -> "+destino);}
  protected void exigirDetalle(String detalle){if(detalle==null||detalle.isBlank())throw new IllegalArgumentException("Se requiere detalle para esta transicion.");}
 }
 private static final class Registrada extends Base {
  public Estado valor(){return Estado.REGISTRADA;}
  public void validar(Solicitud s,Estado d,String detalle){permitir(d==Estado.ASIGNADA||d==Estado.CANCELADA,valor(),d);if(d==Estado.ASIGNADA&&(s.getTecnico()==null||!s.getTecnico().compatible(s.getTipo())))throw new IllegalArgumentException("Se requiere tecnico activo y compatible.");if(d==Estado.CANCELADA)exigirDetalle(detalle);}
 }
 private static final class Asignada extends Base {
  public Estado valor(){return Estado.ASIGNADA;}
  public void validar(Solicitud s,Estado d,String detalle){permitir(d==Estado.EN_ATENCION||d==Estado.CANCELADA,valor(),d);if(d==Estado.EN_ATENCION&&s.getTecnico()==null)throw new IllegalArgumentException("Se requiere tecnico asignado.");if(d==Estado.CANCELADA)exigirDetalle(detalle);}
 }
 private static final class EnAtencion extends Base {
  public Estado valor(){return Estado.EN_ATENCION;}
  public void validar(Solicitud s,Estado d,String detalle){permitir(d==Estado.RESUELTA||d==Estado.EN_ESPERA,valor(),d);exigirDetalle(detalle);}
 }
 private static final class EnEspera extends Base {
  public Estado valor(){return Estado.EN_ESPERA;}
  public void validar(Solicitud s,Estado d,String detalle){permitir(d==Estado.EN_ATENCION,valor(),d);exigirDetalle(detalle);if(s.getTecnico()==null)throw new IllegalArgumentException("La solicitud en espera debe conservar su tecnico.");}
 }
 private static final class Terminal extends Base {
  private final Estado estado;Terminal(Estado e){estado=e;}public Estado valor(){return estado;}
  public void validar(Solicitud s,Estado d,String detalle){permitir(false,estado,d);}
 }
 private final Map<Estado,EstadoSolicitud> estados=Map.of(Estado.REGISTRADA,new Registrada(),Estado.ASIGNADA,new Asignada(),Estado.EN_ATENCION,new EnAtencion(),Estado.EN_ESPERA,new EnEspera(),Estado.RESUELTA,new Terminal(Estado.RESUELTA),Estado.CANCELADA,new Terminal(Estado.CANCELADA));
 public EstadoSolicitud estado(Estado valor){return estados.get(valor);}
 public Estado aplicar(Solicitud solicitud,Estado destino,String detalle){Estado actual=solicitud.getEstado();if(actual==null||destino==null)throw new IllegalArgumentException("Estado obligatorio.");EstadoSolicitud contexto=estados.get(actual);if(contexto==null)throw new IllegalStateException("Estado desconocido.");contexto.validar(solicitud,destino,detalle);solicitud.setEstado(destino);return actual;}
}
