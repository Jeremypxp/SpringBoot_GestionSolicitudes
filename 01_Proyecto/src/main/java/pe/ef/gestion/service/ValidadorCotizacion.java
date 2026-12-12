package pe.ef.gestion.service;
import pe.ef.gestion.domain.*;
import org.springframework.stereotype.Component;

@Component public class ValidadorCotizacion {
 public static void validar(TipoServicio tipo,int equipos,Prioridad prioridad){
  if(tipo==null||prioridad==null||equipos<1||equipos>10)throw new IllegalArgumentException("Tipo, prioridad y cantidad (1 a 10) son obligatorios y válidos.");
 }
}
