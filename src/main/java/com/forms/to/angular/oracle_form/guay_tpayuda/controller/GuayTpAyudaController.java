package com.forms.to.angular.oracle_form.guay_tpayuda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyuda;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyudaUpdate;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuaySubtipoDate;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuaySubtipoUpdate;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayTpAyudaDate;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuaySubtipo;
import com.forms.to.angular.oracle_form.guay_motivos.entities.GuayMotivos;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayTpDistribucion;
import com.forms.to.angular.oracle_form.guay_tpayuda.service.GuayTpAyudaService;
import com.forms.to.angular.oracle_form.guay_tpayuda.pdf.GuayTpAyudaPDFGeneration;
import com.forms.to.angular.oracle_form.guay_tpayuda.pdf.GuayTpAyudaSubtipoPDFGeneration;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import org.springframework.core.io.Resource;
import org.springframework.data.jpa.domain.JpaSort.Path;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.core.io.ResourceLoader;

import org.springframework.util.StreamUtils;

@RestController
@CrossOrigin(origins = { "https://angularforms.mo.vc", "http://localhost:4200" })
@RequestMapping("/api/guaytpayuda")
public class GuayTpAyudaController {

    @Autowired
    private GuayTpAyudaPDFGeneration guayTpAyudaPDFGeneration;

    @Autowired
    private GuayTpAyudaSubtipoPDFGeneration guayTpAyudaSubtipoPDFGeneration;

    @Autowired
    private JdbcTemplate jdbcTemplate;
    private GuayTpAyudaService service;

    public GuayTpAyudaController(GuayTpAyudaService service) {
        this.service = service;
    }

    @GetMapping("/ayudas")
    public List<GuayAyuda> getAllGuayAyudas() {
        return service.getAllGuayAyudas();
    }

    @GetMapping("/Distribucion")
    public GuayTpDistribucion getDistribucionByCdtpdis(@RequestParam String cdtpdis) {
        return service.getDistribucionByCdtpdis(cdtpdis);
    }

    @GetMapping("/tableslist")
    public List<Map<String, Object>> getAllGuayTPAyuda() {
        return service.getAllGuayTPAyuda();
    }

    @GetMapping("/getayudas/{cdayuda}")
    public List<GuayAyuda> getGuayTpayudas(@PathVariable String cdayuda) {
        return service.getGuayTpayudasByCdAyuda(cdayuda);
    }

    @GetMapping("/cursos")
    public List<GuayCurso> getAllCursoLov() {
        return service.getAllCursoLov();
    }

    @GetMapping("/tpdistib")
    public List<GuayTpDistribucion> getAllDistribuciones() {
        return service.getAllDistribuciones();
    }

    @Transactional
    @GetMapping("/deleteayuda/{cdayuda}")
    public Map<String, Object> deleteByCdayuda(@PathVariable String cdayuda) {
        return service.deleteByCdayuda(cdayuda);
    }

    @PostMapping("/updatedatetpayuda")
    public Map<String, Object> updateDateTpayuda(@RequestBody GuayTpAyudaDate guayTpAyudaDate) throws SQLException {
        return service.updateDateTpayuda(guayTpAyudaDate);

    }

    @PostMapping("/restoredatetpayuda")
    public Map<String, Object> restoreDateTpayuda(@RequestBody GuayTpAyudaDate guayTpAyudaDate) throws SQLException {
        return service.restoreDateTpayuda(guayTpAyudaDate);
    }

    @GetMapping("/getbyayudas/{cdayuda}")
    public List<Map<String, Object>> getByGuayTPAyuda(@PathVariable String cdayuda) {
        return service.getByGuayTPAyuda(cdayuda);
    }

    @PostMapping("/updatetpayuda")
    public Map<String, Object> updateTpayuda(@RequestBody GuayAyuda guayAyuda) throws SQLException {
        return service.updateTpayuda(guayAyuda);
    }

    @GetMapping("/getbycurso/{cdcurso}")
    public List<GuayCurso> getGuayCursos(@PathVariable Integer cdcurso) {
        return service.getGuayCursosByCdCurso(cdcurso);
    }

    @GetMapping("/proc_validaciones/{cdayuda}")
    public Map<String, Object> proc_validaciones(@PathVariable String cdayuda) {
        return service.countCodigoAyuda(cdayuda);
    }

    @PostMapping("/inserttpayuda")
    public Map<String, String> insertGuayTpAyuda(@RequestBody GuayAyuda guayAyuda) {
        return service.insertGuayTpAyuda(guayAyuda);
    }

    @GetMapping("/searchbyayuda")
    public List<GuayAyuda> searchByAyuda(@RequestParam String cdayuda, @RequestParam String dsayuda) {
        return service.searchByAyuda(cdayuda, dsayuda);
    }

    @GetMapping("/filterbyayuda")
    public List<Map<String, Object>> filterByGuayTPAyuda(@RequestParam String cdayuda, @RequestParam String dsayuda) {
        return service.filterByGuayTPAyuda(cdayuda, dsayuda);
    }

    // *********************************************************************************
    // *********************************************************************************
    // *********************************************************************************

    @GetMapping("/secondtableslist")
    public List<GuaySubtipo> getAllSubtipo() {
        return service.getAllSubtipo();
    }

    @GetMapping("/proc_validaciones3")
    public Map<String, Object> proc_validaciones3(@RequestParam String codigo, @RequestParam String Tpayuda) {
        return service.countSubtipo(codigo, Tpayuda);
    }

    @PostMapping("/insertsubtipo")
    public Object create(@RequestBody GuaySubtipo guaySubtipo) {
        return service.insertGuaySubtipo(guaySubtipo);
    }

    @GetMapping("/deletesubtipo/{cdsubtipo}")
    public Map<String, Object> deleteByCdsubtipo(@PathVariable String cdsubtipo) throws SQLException {
        return service.deleteByCdsubtipo(cdsubtipo);
    }

    @PostMapping("/updatedatesubtipo")
    public Map<String, Object> updateDateSubtipo(@RequestBody GuaySubtipoDate guaySubtipo) throws SQLException {
        return service.updateDateSubtipo(guaySubtipo);

    }

    @PostMapping("/restoredatesubtipo")
    public Map<String, Object> restoreDateSubtipo(@RequestBody GuaySubtipoDate guaySubtipo) throws SQLException {
        return service.restoreDateSubtipo(guaySubtipo);
    }

    @PostMapping("/updatesubtipo")
    public Map<String, Object> updateSubtipo(@RequestBody GuaySubtipoUpdate guaySubtipo) throws SQLException {
        return service.updateSubtipo(guaySubtipo);
    }

    @GetMapping("/getsubtipoayuda/{cdAyuda}")
    public List<GuaySubtipo> getGuaySubtiposAyuda(@PathVariable String cdAyuda) {
        return service.getGuaySubtiposByCdAyuda(cdAyuda);
    }

    @GetMapping("/getsubtipo/{cdsubtipo}")
    public List<GuaySubtipo> getGuaySubtipos(@PathVariable String cdsubtipo) {
        return service.getGuaySubtiposByCdSubtipo(cdsubtipo);
    }

    @GetMapping("/ayudapdf")
    public Map<String, String> AyudaPdfFile(HttpServletResponse response) throws IOException {
        Map<String, String> responses = new HashMap<>();
        try {

            List<Map<String, Object>> listvalues = service.getAllGuayTPAyuda();
            if (listvalues != null) {
                return guayTpAyudaPDFGeneration.generate(listvalues);
            } else {
                responses.put("pdf_link", null);
                responses.put("pdf_name", null);
                return responses;
            }
        } catch (Exception e) {

            responses.put("pdf_link", null);
            responses.put("pdf_name", null);
            return responses;
        }

    }

    @GetMapping("/ayudasubtipopdf")
    public Map<String, String> AyudaSubtipoPdfFile(HttpServletResponse response, @RequestParam String cdayuda)
            throws IOException {
        Map<String, String> responses = new HashMap<>();
        try {

            List<Map<String, Object>> listvalues = service.getByGuayTPAyuda(cdayuda);
            List<GuaySubtipo> subtipo = service.getGuaySubtiposByCdSubtipo(cdayuda);
            if (listvalues != null) {
                return guayTpAyudaSubtipoPDFGeneration.generate(listvalues, subtipo);
            } else {
                System.out.println("********************************");
                System.out.println("Yes");
                responses.put("pdf_link", null);
                responses.put("pdf_name", null);
                return responses;
            }
        } catch (Exception e) {
            e.printStackTrace();
            responses.put("pdf_link", null);
            responses.put("pdf_name", null);
            System.out.println("Yes");
            return responses;
        }

    }

    @GetMapping("/guaytpayuda_pdfview")
    public ResponseEntity<byte[]> GuayAyudaviewPdf(@RequestParam String filename) {
        try {
            System.err.println("pdfview: ");
            // Load the PDF file from resources/guaymotivos
            ClassPathResource pdfFile = new ClassPathResource("pdf_files/guaytpayuda/" + filename);

            if (!pdfFile.exists()) {
                return ResponseEntity.notFound().build();
            }

            // Read the PDF file into a byte array
            InputStream inputStream = pdfFile.getInputStream();
            byte[] pdfBytes = StreamUtils.copyToByteArray(inputStream);

            // Set up headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDisposition(ContentDisposition.builder("inline").filename(filename).build());

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);

        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

}
