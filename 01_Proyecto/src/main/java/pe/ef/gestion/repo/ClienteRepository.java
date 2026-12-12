package pe.ef.gestion.repo; import pe.ef.gestion.domain.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente,Long>{ boolean existsByDocumento(String documento); }
