package pe.ef.gestion.service;
import pe.ef.gestion.domain.*;import org.springframework.stereotype.Component;import java.math.*;
@Component public class Cotizador {
 public record Desglose(BigDecimal tarifaEquipos,BigDecimal descuentoVolumen,BigDecimal descuentoCorporativo,BigDecimal recargoUrgencia,BigDecimal total){}
 public Desglose calcular(TipoServicio tipo,int equipos,Prioridad prioridad,boolean corporativo){
  ValidadorCotizacion.validar(tipo,equipos,prioridad);
  BigDecimal base=BigDecimal.valueOf(tipo==TipoServicio.SOFTWARE?60:100).multiply(BigDecimal.valueOf(equipos));
  BigDecimal porcentaje=equipos>=6?new BigDecimal("0.15"):equipos>=3?new BigDecimal("0.10"):BigDecimal.ZERO;
  BigDecimal descuentoVolumen=base.multiply(porcentaje),subTotal=base.subtract(descuentoVolumen);
  BigDecimal descuentoCorporativo=corporativo?subTotal.multiply(new BigDecimal("0.05")):BigDecimal.ZERO;
  BigDecimal urgencia=BigDecimal.valueOf(prioridad==Prioridad.NORMAL?0:prioridad==Prioridad.URGENTE?30:70);
  BigDecimal total=subTotal.subtract(descuentoCorporativo).add(urgencia).setScale(2,RoundingMode.HALF_UP);
  return new Desglose(base,descuentoVolumen,descuentoCorporativo,urgencia,total);
 }
}
