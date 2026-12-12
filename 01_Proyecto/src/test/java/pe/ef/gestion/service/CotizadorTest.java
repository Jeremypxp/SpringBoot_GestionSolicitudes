package pe.ef.gestion.service;
import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;import java.math.*;import pe.ef.gestion.domain.*;
class CotizadorTest {
 private final Cotizador c=new Cotizador();
 @Test void cantidadUno(){assertEquals(new BigDecimal("60.00"),c.calcular(TipoServicio.SOFTWARE,1,Prioridad.NORMAL,false).total());}
 @Test void cantidadTres(){assertEquals(new BigDecimal("162.00"),c.calcular(TipoServicio.SOFTWARE,3,Prioridad.NORMAL,false).total());}
 @Test void cantidadCinco(){assertEquals(new BigDecimal("270.00"),c.calcular(TipoServicio.SOFTWARE,5,Prioridad.NORMAL,false).total());}
 @Test void cantidadSeis(){assertEquals(new BigDecimal("306.00"),c.calcular(TipoServicio.SOFTWARE,6,Prioridad.NORMAL,false).total());}
 @Test void cantidadDiez(){assertEquals(new BigDecimal("510.00"),c.calcular(TipoServicio.SOFTWARE,10,Prioridad.NORMAL,false).total());}
 @Test void rechazaCantidadCero(){assertThrows(IllegalArgumentException.class,()->c.calcular(TipoServicio.SOFTWARE,0,Prioridad.NORMAL,false));}
 @Test void rechazaCantidadOnce(){assertThrows(IllegalArgumentException.class,()->c.calcular(TipoServicio.SOFTWARE,11,Prioridad.NORMAL,false));}
 @Test void rechazaTipoNulo(){assertThrows(IllegalArgumentException.class,()->c.calcular(null,2,Prioridad.NORMAL,false));}
 @Test void rechazaPrioridadNula(){assertThrows(IllegalArgumentException.class,()->c.calcular(TipoServicio.HARDWARE,2,null,false));}
 @Test void corporativoCritico(){assertEquals(new BigDecimal("554.50"),c.calcular(TipoServicio.HARDWARE,6,Prioridad.CRITICA,true).total());}
 @Test void desgloseSeCalculaIndependientemente(){var d=c.calcular(TipoServicio.HARDWARE,3,Prioridad.URGENTE,true);assertEquals(0,new BigDecimal("300").compareTo(d.tarifaEquipos()));assertEquals(0,new BigDecimal("30").compareTo(d.descuentoVolumen()));assertEquals(0,new BigDecimal("13.5").compareTo(d.descuentoCorporativo()));assertEquals(0,new BigDecimal("30").compareTo(d.recargoUrgencia()));assertEquals(new BigDecimal("286.50"),d.total());}
}
