package com.forms.to.angular.oracle_form.guay_curso.controller;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.forms.to.angular.oracle_form.guay_curso.entities.GuayConvenioEjer;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCursoUpdate;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCursoUpdateDate;
import com.forms.to.angular.oracle_form.guay_curso.service.GuayCursoService;
import com.forms.to.angular.oracle_form.guay_curso.pdf.GuayCursoPDFGeneration;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@CrossOrigin(origins = {"https://angularforms.mo.vc", "http://localhost:4200" })
@RequestMapping("/api/guaycurso")
public class GuayCursoController {
    
    
    @Autowired
    private GuayCursoPDFGeneration guayCursoPDFGeneration;

    private GuayCursoService service;
    @Autowired
    public GuayCursoController(GuayCursoService service){
        this.service=service;
    }
    

    @GetMapping("/guaycurso_table")
    public List<GuayCurso> getAllCursos() {
        return service.getAllCurso();
    }

    @GetMapping("/guaycurso_cursoLov")
    public List<GuayCurso> getCursoLov() {
        return service.getAllCurso();
    }

    @GetMapping("/guaycurso_findcurso")
    public List<GuayCurso> getGuayCursosByCdCurso(@RequestParam Integer cdCurso) {
        return service.getGuayCursosByCdCurso(cdCurso);
    }


    @GetMapping("/guaycurso_convenioejer")
    public Map<String , Object> countConvenioEjer(@RequestParam String dscurso) {
        return service.countConvenioEjer(dscurso);
    }

    @GetMapping("/guaycurso_findejer")
    public GuayConvenioEjer findByCdEjerc(@RequestParam String dscurso){
        return service.findByCdEjerc(dscurso);
    }

    @GetMapping("/guaycurso_deleterecord")
    public Map<String, String> deleteCurso(@RequestParam Integer cdcurso) {
        return service.deleteCurso(cdcurso);
    }

    @PostMapping("/guaycurso_insertcurso")    
    public Map<String, String> insertGuayCurso(@RequestBody   GuayCurso guayCurso) {
        return service.insertGuayCurso(guayCurso);
    }

    @PostMapping("/guaycurso_updatedate")
    public Map<String, Object> updateDateCurso(@RequestBody  GuayCursoUpdateDate guayCursoUpdateDate) throws SQLException {
        return service.updateDateCurso(guayCursoUpdateDate);
    }

    @PostMapping("/guaycurso_restoredate")
    public Map<String, Object> restoreDateCurso(@RequestBody  GuayCursoUpdateDate guayCursoUpdateDate) throws SQLException {
        return service.restoreDateCurso(guayCursoUpdateDate);
    }

    @PostMapping("/guaycurso_modifycurso")
    public Map<String, Object> modifyCurso(@RequestBody  GuayCursoUpdate guayCursoUpdate) throws SQLException {
        return service.modifyCurso(guayCursoUpdate);
    } 

    @PostMapping("/guaycurso_insertconvenioayun")    
    public Map<String, String> insertGuayConvenioAyun(@RequestBody GuayCurso GuayCurso) {
        return service.insertGuayConvenioAyun(GuayCurso);
    }

    @GetMapping("/guaycurso_cursopdf")
    public Map<String, String> CursoPdfFile(HttpServletResponse response) throws IOException {
        Map<String, String> responses = new HashMap<>();
        try{
            List<GuayCurso> curso=service.getAllCurso();
            if (curso != null) {  
                return guayCursoPDFGeneration.generate(curso);
            }else {
                responses.put("pdf_link", null);
                responses.put("pdf_name", null);
                return responses; 
            }
        }catch (Exception e) {
            responses.put("pdf_link", null);
            responses.put("pdf_name", null);
            return responses; 
        }
       
    }


    @GetMapping("/guaycurso_pdfview")
    public ResponseEntity<byte[]> GuayCursoviewPdf(@RequestParam String filename) {
        try {
            System.err.println("pdfview: ");
            // Load the PDF file from resources/guaymotivos
            ClassPathResource pdfFile = new ClassPathResource("pdf_files/guaycurso/" + filename);
            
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


    // @GetMapping("/guaycurso_validarbaja")
    // public Map<String , Object> validar_baja() {
    //     return service.validar_baja();
    // }

    
}
