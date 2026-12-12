package pe.ef.gestion.service;
import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;import pe.ef.gestion.domain.*;
class EstadosSolicitudTest {
 EstadosSolicitud flow=new EstadosSolicitud(); Solicitud s(){Solicitud x=new Solicitud();x.setTipo(TipoServicio.SOFTWARE);Tecnico t=new Tecnico();t.setNombre("T");t.setEspecialidad(Tecnico.Especialidad.SOFTWARE);t.setActivo(true);x.setTecnico(t);return x;}
 @Test void flujoCompleto(){Solicitud x=s();flow.aplicar(x,Estado.ASIGNADA,"técnico");flow.aplicar(x,Estado.EN_ATENCION,null);flow.aplicar(x,Estado.RESUELTA,"diagnóstico");assertEquals(Estado.RESUELTA,x.getEstado());}
 @Test void esperaYReanudacion(){Solicitud x=s();flow.aplicar(x,Estado.ASIGNADA,"técnico");flow.aplicar(x,Estado.EN_ATENCION,null);flow.aplicar(x,Estado.EN_ESPERA,"repuesto");flow.aplicar(x,Estado.EN_ATENCION,"repuesto llegó");}
 @Test void cancelacionValida(){flow.aplicar(s(),Estado.CANCELADA,"solicitado por cliente");}
 @Test void resolucionSinDiagnostico(){Solicitud x=s();flow.aplicar(x,Estado.ASIGNADA,"a");flow.aplicar(x,Estado.EN_ATENCION,null);assertThrows(IllegalArgumentException.class,()->flow.aplicar(x,Estado.RESUELTA," "));}
 @Test void asignacionSinTecnico(){Solicitud x=new Solicitud();x.setTipo(TipoServicio.HARDWARE);assertThrows(IllegalArgumentException.class,()->flow.aplicar(x,Estado.ASIGNADA,""));}
 @Test void saltoInvalido(){assertThrows(IllegalStateException.class,()->flow.aplicar(s(),Estado.RESUELTA,"dx"));}
 @Test void repeticion(){Solicitud x=s();flow.aplicar(x,Estado.ASIGNADA,"t");assertThrows(IllegalStateException.class,()->flow.aplicar(x,Estado.ASIGNADA,"t"));}
 @Test void estadoTerminal(){Solicitud x=s();flow.aplicar(x,Estado.CANCELADA,"motivo");assertThrows(IllegalStateException.class,()->flow.aplicar(x,Estado.ASIGNADA,"t"));}
}
