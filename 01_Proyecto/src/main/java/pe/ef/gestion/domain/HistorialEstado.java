package pe.ef.gestion.domain;
import jakarta.persistence.*; import java.time.*;
@Entity @Table(name="historial_estado") public class HistorialEstado {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(optional=false) private Solicitud solicitud;
 @Enumerated(EnumType.STRING) private Estado estadoAnterior; @Enumerated(EnumType.STRING) private Estado estadoNuevo; private String detalle; private LocalDateTime fechaCambio=LocalDateTime.now();
 protected HistorialEstado(){} public HistorialEstado(Solicitud s,Estado a,Estado n,String d){solicitud=s;estadoAnterior=a;estadoNuevo=n;detalle=d;}
 public Long getId(){return id;} public Solicitud getSolicitud(){return solicitud;} public Estado getEstadoAnterior(){return estadoAnterior;} public Estado getEstadoNuevo(){return estadoNuevo;} public String getDetalle(){return detalle;} public LocalDateTime getFechaCambio(){return fechaCambio;}
}
