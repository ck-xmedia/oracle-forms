
package com.forms.to.angular.oracle_form.guay_manbeco.contollers;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.io.IOException;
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
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GenuDgNivelEducativo;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuayDocu;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuaySubtipo;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuayTpident;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuayVPais;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.SucaMunicipio;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.SucaProvincia;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.SucavTipoVialUsoSuca;
import com.forms.to.angular.oracle_form.guay_manbeco.service.GuayManbecoService;


import jakarta.servlet.http.HttpServletResponse;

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
@RequestMapping("/api/guaymanbeco")
public class GuayManbecoController {

    @Autowired
    private GuayManbecoService service;

    public GuayManbecoController(GuayManbecoService service) {
        this.service = service;
    }

    @GetMapping("/test")
    public String test() {
        return "Hello World";
    }

    @GetMapping("/niveleseducativosLov")
    public List<GenuDgNivelEducativo> getNivelesEducativos(@RequestParam String cdCentro,
            @RequestParam String cdCurso) {
        return service.getNivelEducativo(cdCentro, cdCurso);
    }

    @GetMapping("/ProvLov")
    public List<SucaProvincia> getAllProvinces() {
        return service.getAllProvinces();
    }

    @GetMapping("/MuniLov")
    public List<SucaMunicipio> getAllSucaMunicipio() {
        return service.getAllSucaMunicipio();
    }

    @GetMapping("/pairLov")
    public List<GuayVPais> getAllPais() {
        return service.getAllPais();
    }

    @GetMapping("/tpident")
    public List<GuayTpident> getAllTpident() {
        return service.getAllTpident();
    }

    @GetMapping("/tpvia")
    public List<SucavTipoVialUsoSuca> getAllSucavTipoVialUsoSuca() {
        return service.getAllSucavTipoVialUsoSuca();
    }

    @GetMapping("/subtipo")
    public List<GuaySubtipo> fetchSubtipos(@RequestParam String cdayuda, @RequestParam String cdcurso) {
        return service.getSubtipos(cdayuda, cdcurso);
    }

    @GetMapping("/docu")
    public List<GuayDocu> getDocs(@RequestParam String cdayuda, @RequestParam Integer cdcurso) {
        return service.getDocsByAyudaAndCurso(cdayuda, cdcurso);
    }

    @GetMapping("/firstcddocu")
    public List<GuayDocu> getDocsByDistinct(@RequestParam Integer cdcurso) {
        return service.getDocsByDistinctDocuments(cdcurso);
    }

    @GetMapping("/secondcddocu")
    public List<GuayDocu> getDocuments(@RequestParam String cdAyuda, @RequestParam Integer cdCurso,@RequestParam String cdSubtipo) {
        return service.getDocuments(cdAyuda, cdCurso, cdSubtipo);
    }

    @GetMapping("/getpair")
    public GuayVPais getBycdPair(@RequestParam String cdPais) {
        return service.getBycdPair(cdPais);
    }


}
