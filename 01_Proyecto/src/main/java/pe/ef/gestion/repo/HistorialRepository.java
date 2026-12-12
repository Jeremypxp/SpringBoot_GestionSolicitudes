package pe.ef.gestion.repo; import pe.ef.gestion.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface HistorialRepository extends JpaRepository<HistorialEstado,Long>{ List<HistorialEstado> findBySolicitudIdOrderByFechaCambioAsc(Long id); }
