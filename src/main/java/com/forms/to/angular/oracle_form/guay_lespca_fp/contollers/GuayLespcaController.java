
package com.forms.to.angular.oracle_form.guay_lespca_fp.contollers;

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
import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;
import com.forms.to.angular.oracle_form.guay_acf.entities.GuayResTurno;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.DesdeRentaRequest;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.GuayDistCheque;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.GuayHFamilia;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.GuayTRentaTemp;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.InsertTRentaTemp;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.UpdateDesdeRequest;
import com.forms.to.angular.oracle_form.guay_lespca_fp.service.GuayLespcaService;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

@RestController

@CrossOrigin(origins = { "https://angularforms.mo.vc", "http://localhost:4200" })
@RequestMapping("/api/guaylespca")
public class GuayLespcaController {

    @Autowired
    private GuayLespcaService service;

    public GuayLespcaController(GuayLespcaService service) {
        this.service = service;
    }

    public GuayLespcaController() {
    }

    @GetMapping("/test")
    public String test() {
        return "Hello World";
    }

    @GetMapping("/CursoLov")
    public List<GuayCurso> getAllCurso() {
        return service.getAllCurso();
    }

    @GetMapping("/TurnoLov")
    public List<GuayTurnos> getAllTurno(@RequestParam String cdayuda) {
        return service.getAllTurno(cdayuda);
    }

    @GetMapping("/dsresultado")
    public List<GuayResTurno> getCdtpres(@RequestParam String cdayuda, @RequestParam String cdcurso, @RequestParam String cdturno) {
        return service.getCdtpres(cdayuda, cdcurso, cdturno);
    }
    

    @GetMapping("/valida_rango")
    public Map<String , Object> valida_rango( @RequestParam Long nmproceso, @RequestParam Integer cdCurso, @RequestParam String cdAyuda, @RequestParam(required = false) String cdTurno, @RequestParam Double cdDesde, @RequestParam Double cdHasta, @RequestParam String itDesglose, @RequestParam String nmcurso_muestra ,@RequestParam String nmCursdo ) {
        return service.getCountByCriteria(nmproceso, cdCurso, cdAyuda, cdTurno, cdDesde, cdHasta, itDesglose, nmcurso_muestra ,nmCursdo);
    }

    @GetMapping("/nmproceso")
    public Map<String, Long> getNextNmProceso() {
        return service.nmProceso();
    }


    // @GetMapping("/inicio_fin")
    // public Map<String, Object> proc_inicio_fin(@RequestParam String itambas, @RequestParam String resolucion ,@RequestParam String dsresultado ,@RequestParam Long nmProceso, @RequestParam String cdAyuda , @RequestParam Integer cdCurso ,@RequestParam String cdTurno){
    //     return service.proc_inicio_fin( itambas,  resolucion , dsresultado , nmProceso,  cdAyuda ,  cdCurso , cdTurno);
    // }


    @GetMapping("/numsol")
    public Map<String , Object> func_calc_numsol(@RequestParam String itambas, @RequestParam String resolucion ,@RequestParam String dsresultado , @RequestParam String cdAyuda , @RequestParam Integer cdCurso ,@RequestParam String cdTurno, @RequestParam Double desde , @RequestParam Double hasta ,@RequestParam String itdesglose,@RequestParam Integer p_curso){
        return service.func_calc_numsol( itambas,  resolucion , dsresultado ,  cdAyuda ,  cdCurso , cdTurno,  desde ,  hasta , itdesglose, p_curso);
    }

    @GetMapping("/sin_renta")
    public Map<String , Object> func_calc_sin_renta(@RequestParam String itambas, @RequestParam String resolucion ,@RequestParam String dsresultado , @RequestParam String cdAyuda , @RequestParam Integer cdCurso ,@RequestParam String cdTurno,@RequestParam String itdesglose,@RequestParam String p_curso){
        return service.func_calc_sin_renta( itambas,  resolucion , dsresultado ,  cdAyuda ,  cdCurso , cdTurno, itdesglose, p_curso);
    }
    
    @GetMapping("/acceptar/{nmProceso}")
    public Map<String, Long> fetchacceptar(@PathVariable long nmProceso) {
        return service.getacceptar(nmProceso);

    }

    @PostMapping("/insert")
    public Map<String, Object> insertGuayTRentaTemp(@RequestBody InsertTRentaTemp request) {
            return service.insertGuayTRentaTemp(request.getResolucion(),request.getDsResultado() , request.getItDesglose(), request.getNmProceso(),request.getNmLinea(), request.getCdAyuda(), request.getCdCurso(), request.getCdTurno(), request.getDesde(), request.getHasta(),request.getItAmbas() );
    }

    @GetMapping("/copiar")
    public List<GuayDistCheque> getDistinctRentaValues(@RequestParam String cdAyuda, @RequestParam Integer cdCurso) {
        return service.getDistinctRentaValues(cdAyuda, cdCurso);
    }

    @GetMapping("/getbyAyuda")
    public Map<String, Object> getbyAyuda(@RequestParam Boolean bool ,@RequestParam String cdAyuda){
        return service.getAyuda(bool , cdAyuda);
    }

    @GetMapping("/findmindesde")
    public ResponseEntity<GuayTRentaTemp> findMinDesde(@RequestParam Long nmProceso, @RequestParam String cdAyuda, @RequestParam Integer cdCurso) {
        try {
            GuayTRentaTemp result = service.getfindMinDesde(nmProceso, cdAyuda, cdCurso);
            if (result != null) {
                return ResponseEntity.ok(result); 
            } else {
                return ResponseEntity.notFound().build(); 
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build(); 
        }
    }
    @GetMapping("/findmaxhasta")
    public ResponseEntity<GuayTRentaTemp> getfindMaxHasta(@RequestParam Long nmProceso, @RequestParam String cdAyuda, @RequestParam Integer cdCurso) {
        try {
            GuayTRentaTemp result = service.getfindMaxHasta(nmProceso, cdAyuda, cdCurso);
            if (result != null) {
                return ResponseEntity.ok(result); 
            } else {
                return ResponseEntity.notFound().build(); 
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build(); 
        }
    }


    @PostMapping("/MinDesdeRenta")
    public Map<String, Object> findMinDesdeRenta(@RequestBody DesdeRentaRequest request){
        return service.findMinDesdeRenta( request.getItambas(),request.getResolucion(),request.getDsresultado(), request.getNmProceso(), request.getCdAyuda(), request.getCdCurso(), request.getCdTurno());
    }

    @PostMapping("/updatedesda")
    public Map<String, Object> updateDesde(@RequestBody UpdateDesdeRequest request) {
        return service.updateDesdeGuayTRentaTemp(request.getNmProceso(), request.getCdAyuda(), request.getCdCurso(), request.getVMinimo(), request.getRentaMin());
    }

    @PostMapping("/MaxHastaRenta")
    public  Map<String, Object> findMaxHastaRenta(@RequestBody DesdeRentaRequest request){
        return service.findMaxHastaRenta( request.getItambas(),request.getResolucion(),request.getDsresultado(), request.getNmProceso(), request.getCdAyuda(), request.getCdCurso(), request.getCdTurno());
    }


    @GetMapping("/guaytrenta")
    public List<Map<String, Object>> getAllGuayTRentaTemp() {
        return service.getAllGuayTRentaTemp();
    }

    @GetMapping("/deleterecord")
    public Map<String, String> deleteGuayTRentaTemp(Long nmProceso) {
        return service.deleteGuayTRentaTemp(nmProceso);
    }

    // *******************************************************************
    // *******************************************************************
    // *******************************************************************

    @GetMapping("/fp_cf_titu2")
    public Map<String, Object> CF_TITU2Formula( @RequestParam String cdAyuda ,@RequestParam String itambas){
        return service.CF_TITU2Formula(cdAyuda,itambas);
    }

    @GetMapping("/fp_cf_nmorden")
    public Map<String, Object> CF_NMORDENFormula(@RequestParam String cdAyuda,@RequestParam String cdCurso) {
        return service.findOrdenDetails(cdAyuda ,cdCurso);
    }

    @GetMapping("/fp_cf_curso")
    public Map<String, Object> CF_CURSO_ACADEMICOFormula(@RequestParam String cdCurso) {
        return service.CF_CURSO_ACADEMICOFormula(cdCurso);
    }
}
