package pe.ef.gestion.domain;
import jakarta.persistence.*; import java.math.*; import java.time.*;
@Entity @Table(name="solicitudes", uniqueConstraints=@UniqueConstraint(columnNames="codigo"))
public class Solicitud {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true) private String codigo;
 @ManyToOne(optional=false) private Cliente cliente; @ManyToOne private Tecnico tecnico;
 @Enumerated(EnumType.STRING) private TipoServicio tipo; private int equipos; @Enumerated(EnumType.STRING) private Prioridad prioridad;
 @Column(precision=12,scale=2) private BigDecimal costoTotal; @Enumerated(EnumType.STRING) private Estado estado=Estado.REGISTRADA;
 private LocalDateTime fechaRegistro=LocalDateTime.now(); @Version private long version;
 public Long getId(){return id;} public String getCodigo(){return codigo;} public void setCodigo(String v){codigo=v;} public Cliente getCliente(){return cliente;} public void setCliente(Cliente v){cliente=v;} public Tecnico getTecnico(){return tecnico;} public void setTecnico(Tecnico v){tecnico=v;} public TipoServicio getTipo(){return tipo;} public void setTipo(TipoServicio v){tipo=v;} public int getEquipos(){return equipos;} public void setEquipos(int v){equipos=v;} public Prioridad getPrioridad(){return prioridad;} public void setPrioridad(Prioridad v){prioridad=v;} public BigDecimal getCostoTotal(){return costoTotal;} public void setCostoTotal(BigDecimal v){costoTotal=v;} public Estado getEstado(){return estado;} public void setEstado(Estado v){estado=v;} public LocalDateTime getFechaRegistro(){return fechaRegistro;} public long getVersion(){return version;}
}
