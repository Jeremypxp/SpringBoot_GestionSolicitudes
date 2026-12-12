package pe.ef.gestion.repo; import pe.ef.gestion.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface TecnicoRepository extends JpaRepository<Tecnico,Long>{ List<Tecnico> findByActivoTrue(); List<Tecnico> findByActivoTrueAndEspecialidad(Tecnico.Especialidad especialidad); }
