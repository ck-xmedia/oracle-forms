
package com.forms.to.angular.oracle_form.guay_acf.contollers;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.sql.Connection;
import java.sql.Statement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.fasterxml.jackson.databind.JsonNode;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyuda;
import com.forms.to.angular.oracle_form.guay_acf.entities.GuayFaseTurno;
import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;
import com.forms.to.angular.oracle_form.guay_acf.entities.GuayConvocatoria;
import com.forms.to.angular.oracle_form.guay_acf.entities.GuayFases;
import com.forms.to.angular.oracle_form.guay_acf.entities.GuayResTurno;
import com.forms.to.angular.oracle_form.guay_acf.entities.GuayResDat;


import com.forms.to.angular.oracle_form.guay_acf.service.GuayACFService;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;

import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
// @CrossOrigin(origins = "http://localhost:4200") // Specify the allowed origin
@CrossOrigin(origins = {"https://angularforms.mo.vc", "http://localhost:4200" })
@RequestMapping("/api/guayacf")
public class GuayACFController {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    private GuayACFService service;
  

    public GuayACFController(GuayACFService service) {
            this.service = service;
    }


    
    @GetMapping("/test")
    public String test() {
        return "Hello World";
    }

    @GetMapping("/check_db")
    public String checkDB(@RequestParam Optional<Boolean> completed) throws SQLException {

        String url = "jdbc:oracle:thin:@localhost:1523:orcl";

        // Database credentials
        String user = "DBA_GAT";

        String password = "guay";

        // Get the connection

        DriverManager.getConnection(url, user, password);

        return "Connection Established";

    }

    @GetMapping("/ayudalov")
    public List<GuayAyuda> findAyudaLOV() throws SQLException {
        //    call service
        System.out.println("ayudalov");
        return service.findAyudaLOV();

    }
    @GetMapping("/turnolov/{id}")
    public List<GuayTurnos> findTurnoLOV(@PathVariable String id) throws SQLException {
        //    call service
        System.out.println("turnolov");
        return service.findTurnoLOV(id);

    }
    
    @GetMapping("/cursolov/{id}")
    public List<GuayCurso> findCursoLOV(@PathVariable String id) throws SQLException {
        //    call service
        System.out.println("cursolov");
        return service.findCursoLOV(id);

    }
    @GetMapping("/checkAyuda/{id}")
        public Object checkAyuda(@PathVariable String id) throws SQLException {
            System.out.println("checkAyuda");
            return service.checkAyuda(id);
        }

    @GetMapping("/Acf_filterList/{cdayuda}/{cdcursos}/{cdtureno}")
        public List<GuayFaseTurno>Acf_filterList(@PathVariable String cdayuda, @PathVariable String cdcursos, @PathVariable String cdtureno) throws SQLException {
            
            System.out.println("Acf_filterList");
            
            // Call the service method and return the result
            return service.Acf_filterList(cdayuda, cdcursos, cdtureno);
        }


    @GetMapping("/faselist")
        public List<GuayFases> findfaseList() throws SQLException {
        //    call service
        System.out.println("findList");
        return service.findfaseList();
        }

    @GetMapping("/Ejecutando")
    public Map<String, Object> Hay_Resolucion_Ejecutando() throws SQLException {
            //    call service
            System.out.println("Hay_Resolucion_Ejecutando");
            return service.Hay_Resolucion_Ejecutando();
        }
    
    @PostMapping("/insertupdate")
    public Map<String, Object> CreateAndUpdate(@RequestBody JsonNode requestBody) throws SQLException {
        System.out.println("Acf_filterList");

        // Extract values from the JsonNode
        String faseCombo = requestBody.get("faseCombo").asText();
        String estadoCombo = requestBody.get("estadoCombo").asText();
        String comboFase = requestBody.get("comboFase").asText();
        String comboEstado = requestBody.get("comboEstado").asText();
        String cdayuda = requestBody.get("cdayuda").asText();
        int cdcurso = requestBody.get("cdcurso").asInt();
        String cdturno = requestBody.get("cdturno").asText();         

        // Call the service method and return the result
        return service.createAndUpdate(faseCombo, estadoCombo, comboFase, comboEstado, cdayuda, cdcurso, cdturno);
    }


    @GetMapping("/resolucion")
    public List<Object> PROC_OBTENER_RESOLUCION(@RequestParam Map<String, String> params) throws SQLException {
        System.out.println("PROC_OBTENER_RESOLUCION");

        // Call the service method and return the result
        return service.PROC_OBTENER_RESOLUCION(params);
    }
}
