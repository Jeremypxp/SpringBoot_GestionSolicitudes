package pe.ef.gestion.domain;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="clientes", uniqueConstraints=@UniqueConstraint(columnNames="documento"))
public class Cliente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String nombre; @NotBlank @Column(nullable=false,unique=true) private String documento;
 @Email @NotBlank private String correo; @NotNull @Enumerated(EnumType.STRING) private TipoCliente tipo;
 public enum TipoCliente { REGULAR, CORPORATIVO }
 public Long getId(){return id;} public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;} public String getDocumento(){return documento;} public void setDocumento(String v){documento=v;} public String getCorreo(){return correo;} public void setCorreo(String v){correo=v;} public TipoCliente getTipo(){return tipo;} public void setTipo(TipoCliente v){tipo=v;}
}
