package pe.ef.gestion.service;
import pe.ef.gestion.domain.*;import pe.ef.gestion.repo.*;
import org.junit.jupiter.api.*;import org.springframework.beans.factory.annotation.Autowired;import org.springframework.boot.test.context.SpringBootTest;import org.springframework.test.context.ActiveProfiles;import org.springframework.boot.test.mock.mockito.SpyBean;
import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;import org.mockito.ArgumentMatchers;
@SpringBootTest @ActiveProfiles("test") class TransaccionSolicitudTest {
 @Autowired SolicitudService service; @Autowired ClienteRepository clientes; @Autowired SolicitudRepository solicitudes; @Autowired TecnicoRepository tecnicos; @Autowired IdempotenciaRepository idempotencias;
 @SpyBean HistorialRepository historial; @SpyBean Eventos eventos;
 Long solicitudId;
 @BeforeEach void preparar(){reset(historial,eventos);idempotencias.deleteAll();historial.deleteAll();solicitudes.deleteAll();clientes.deleteAll();tecnicos.deleteAll();Cliente c=new Cliente();c.setNombre("Prueba");c.setDocumento("T-001");c.setCorreo("t@example.test");c.setTipo(Cliente.TipoCliente.REGULAR);c=clientes.save(c);solicitudId=service.crear(c.getId(),TipoServicio.SOFTWARE,1,Prioridad.NORMAL,"tx-test-"+System.nanoTime()).getId();}
 @Test void rollbackMantieneSolicitudYHistorialYNoPublicaEvento(){long historialInicial=historial.count();doThrow(new RuntimeException("fallo de persistencia de historial")).when(historial).saveAndFlush(ArgumentMatchers.any(HistorialEstado.class));assertThrows(RuntimeException.class,()->service.transicionar(solicitudId,Estado.CANCELADA,"motivo",0));assertEquals(Estado.REGISTRADA,solicitudes.findById(solicitudId).orElseThrow().getEstado());assertEquals(historialInicial,historial.count());verify(eventos,never()).publicar(ArgumentMatchers.any());}
 @Test void versionObsoletaSeRechazaYNoPublicaEvento(){assertThrows(org.springframework.dao.OptimisticLockingFailureException.class,()->service.transicionar(solicitudId,Estado.CANCELADA,"motivo",9));assertEquals(Estado.REGISTRADA,solicitudes.findById(solicitudId).orElseThrow().getEstado());verify(eventos,never()).publicar(ArgumentMatchers.any());}
 @Test void saltoDeEstadoRechazadoNoPublicaEvento(){assertThrows(IllegalStateException.class,()->service.transicionar(solicitudId,Estado.RESUELTA,"diagnostico",0));assertEquals(Estado.REGISTRADA,solicitudes.findById(solicitudId).orElseThrow().getEstado());verify(eventos,never()).publicar(ArgumentMatchers.any());}
}
