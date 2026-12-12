package pe.ef.gestion.repo; import pe.ef.gestion.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface IdempotenciaRepository extends JpaRepository<Idempotencia,Long>{ Optional<Idempotencia> findByClave(String clave); }
