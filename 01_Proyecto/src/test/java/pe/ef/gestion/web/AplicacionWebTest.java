package pe.ef.gestion.web;
import org.junit.jupiter.api.Test;import org.springframework.beans.factory.annotation.Autowired;import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;import org.springframework.boot.test.context.SpringBootTest;import org.springframework.test.context.ActiveProfiles;import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") class AplicacionWebTest {
 @Autowired MockMvc mvc;
 @Test void homeMuestraDashboardYTabla() throws Exception {mvc.perform(get("/")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Distribución por estado"))).andExpect(content().string(org.hamcrest.Matchers.containsString("Carga por técnico")));}
 @Test void dashboardApiEsDinamicoYTipado() throws Exception {mvc.perform(get("/api/dashboard")).andExpect(status().isOk()).andExpect(jsonPath("$.total").value(0)).andExpect(jsonPath("$.porEstado.REGISTRADA").value(0));}
 @Test void listadoSolicitudesDevuelvePaginaDeDiez() throws Exception {mvc.perform(get("/api/solicitudes").param("page","0").param("size","10")).andExpect(status().isOk()).andExpect(jsonPath("$.size").value(10)).andExpect(jsonPath("$.content").isArray());}
}
