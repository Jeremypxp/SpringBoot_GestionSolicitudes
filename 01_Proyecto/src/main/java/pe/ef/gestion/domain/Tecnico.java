package pe.ef.gestion.domain;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="tecnicos") public class Tecnico {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @NotBlank private String nombre;
 @Enumerated(EnumType.STRING) @NotNull private Especialidad especialidad; private boolean activo=true;
 public enum Especialidad { SOFTWARE,HARDWARE,AMBAS }
 public Long getId(){return id;} public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;} public Especialidad getEspecialidad(){return especialidad;} public void setEspecialidad(Especialidad v){especialidad=v;} public boolean isActivo(){return activo;} public void setActivo(boolean v){activo=v;}
 public boolean compatible(TipoServicio t){return activo&&(especialidad==Especialidad.AMBAS||especialidad.name().equals(t.name()));}
}
