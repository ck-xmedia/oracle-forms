
package com.forms.to.angular.oracle_form.guay_solbeco.contollers;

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
import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_solbeco.entities.GiceDgDat;
import com.forms.to.angular.oracle_form.guay_solbeco.dto.SolicitudDTO;
// import com.forms.to.angular.oracle_form.guay_solbeco.entities.Solicitud;
import com.forms.to.angular.oracle_form.guay_solbeco.entities.GiceCeCentros;

import com.forms.to.angular.oracle_form.guay_solbeco.service.GuaySolbecoService;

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
@CrossOrigin(origins = { "https://angularforms.mo.vc", "http://localhost:4200" })
@RequestMapping("/api/guaysolbeco")
public class GuaySolbecoController {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    private GuaySolbecoService service;

    public GuaySolbecoController(GuaySolbecoService service) {
        this.service = service;
    }

    // @GetMapping("/findayudalov")
    // public List<GuaySolbecoAyuda> SolbecoAyudaLOV() throws SQLException {
    // // call service
    // System.out.println("ayudalov");
    // return service.SolbecoAyudaLOV();
    // }
    // @GetMapping("/findturnolov/{id}")
    // public List<GuaySolbecoTurnos> SolbecoTurnoLOV(@PathVariable String id)
    // throws SQLException {
    // // call service
    // System.out.println("turnolov");
    // return service.SolbecoTurnoLOV(id);

    // }
    // @GetMapping("/findcursolov/{id}")
    // public List<GuaySolbecoCurso> SolbecoCursoLOV(@PathVariable String id) throws
    // SQLException {
    // // call service
    // System.out.println("cursolov");
    // return service.SolbecoCursoLOV(id);

    // }
    // @GetMapping("/finddatlov")
    // public List<GiceDgDat> SolbecoDatLOV() throws SQLException {
    // // call service
    // System.out.println("DatLov");
    // return service.SolbecoDatLOV();
    // }

    @GetMapping("/findayudalov")
    public List<GuayAyuda> getActiveAyudas() {
        return service.getActiveAyudas();
    }

    @GetMapping("/findturnolov/{cdayuda}")
    public List<GuayTurnos> getGuayTurnos(@PathVariable String cdayuda) {
        return service.getGuayTurnosByCdayuda(cdayuda);
    }

    @GetMapping("/findcursolov/{cdayuda}")
    public List<GuayCurso> getGuayCurso(@PathVariable String cdayuda) {
        return service.getGuayCursoByCdayuda(cdayuda);
    }

    @GetMapping("/finddatlov")
    public ResponseEntity<List<GiceDgDat>> getAllRecords() {
        List<GiceDgDat> records = service.getAllRecords();
        if (records.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(records);
    }

    @GetMapping("/findcentros")
    public List<GiceCeCentros> getDistinctCentros() {
        return service.getDistinctCentros();
    }

    @GetMapping("/tablevalues")
    public List<Map<String, Object>>  getSolicitudes() {
        return service.getAllSolicitudesTable();
    }
    
    @GetMapping("/findayudavalue")
    public  Map<String, Object> getDscursoList(@RequestParam("cdayuda") String ayuda) {
        System.err.println(ayuda);
        return service.getDscursoList(ayuda);
    }
}
