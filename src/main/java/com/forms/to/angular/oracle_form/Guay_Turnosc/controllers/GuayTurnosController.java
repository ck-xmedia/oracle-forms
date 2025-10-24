package com.forms.to.angular.oracle_form.Guay_Turnosc.controllers;

import java.io.IOException;
import java.io.InputStream;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;
import com.forms.to.angular.oracle_form.Guay_Turnosc.repositories.GuayTurnoRepository;
import com.forms.to.angular.oracle_form.Guay_Turnosc.service.GuayTurnosJdbcService;
import com.forms.to.angular.oracle_form.Guay_Turnosc.pdf.GuayTurnoPDFGeneration;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyuda;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/guayturnos") // Base URL for all student-related endpoints
@CrossOrigin(origins = { "https://angularforms.mo.vc", "http://localhost:4200" })
public class GuayTurnosController {

    private final GuayTurnosJdbcService guayTurnosJdbcService;
    private final GuayTurnoPDFGeneration guayTurnoPDFGeneration;
    private final GuayTurnoRepository guayTurnoRepository;

    @Autowired
    public GuayTurnosController(GuayTurnosJdbcService guayTurnosJdbcService,
            GuayTurnoPDFGeneration guayTurnoPDFGeneration, GuayTurnoRepository guayTurnoRepository) {
        this.guayTurnosJdbcService = guayTurnosJdbcService;
        this.guayTurnoPDFGeneration = guayTurnoPDFGeneration;
        this.guayTurnoRepository = guayTurnoRepository;
    }

    // @GetMapping("LovCdTurno")
    // public List<GuayTurnos> getLovCdTurno() {
    // return guayTurnosJdbcService.getLovCdTurno();
    // }

    @GetMapping("guayturno_ayudalov")
    public List<GuayAyuda> getLovCdAyuda() {
        return guayTurnosJdbcService.getLovCdAyuda();
    }

    @GetMapping("guayturno_turnolov")
    public List<GuayTurnos> getLovCdturnos() {
        return guayTurnosJdbcService.getLovCdturnos();
    }

    @GetMapping("/guayturno_proc_validaciones/{cdturno}")
    public Map<String, Object> getCountByCdturno(@PathVariable String cdturno) {
        return guayTurnosJdbcService.getCountByCdturno(cdturno); // Calls the service method
    }

    @GetMapping("/guayturno_valida_lista1/{cdturno}")
    public List<GuayTurnos> getDescripcionByCdturno(@PathVariable String cdturno) {
        return guayTurnosJdbcService.getDescripcionByCdturno(cdturno);
    }

    @GetMapping("/guayturno_valida_lista2/{cdayuda}")
    public List<GuayTurnos> getDescripcionByCdayuda(@PathVariable String cdayuda) {
        return guayTurnosJdbcService.getDescripcionByCdayuda(cdayuda);
    }

    @GetMapping("/guayturno_turnostablevalues")
    public List<Map<String, Object>> getAllGuayTurnos() {
        return guayTurnosJdbcService.getAllGuayTurnos();
    }

    @GetMapping("/guayturno_filter/{cdturno}")
    public List<Map<String, Object>> getGuayTurnosByCdturno(@PathVariable String cdturno,
            @PathVariable String cdayuda) {
        return guayTurnosJdbcService.getGuayTurnosByCdturno(cdturno, cdayuda);
    }

    @GetMapping("/guayturno_filter_turnos")
    public List<GuayTurnos> getGuayTurno(@RequestParam String cdTurno, @RequestParam String cdAyuda) {
        return guayTurnosJdbcService.getGuayTurnoByCdTurnoAndCdAyuda(cdTurno, cdAyuda);
    }

    @PostMapping("/guayturno_insert")
    public Map<String, String> insertGuayTurno(@RequestBody GuayTurnos guayTurnos) {
        return guayTurnosJdbcService.insertGuayTurno(guayTurnos);
    }

    @PutMapping("/guayturno_update")
    public Map<String, Object> updateGuayTurno(@RequestBody GuayTurnos guayTurnos) {
        return guayTurnosJdbcService.updateGuayTurno(guayTurnos);
    }

    @PutMapping("/guayturno_updateDate")
    public Map<String, Object> updateDateTurno(@RequestBody GuayTurnos guayTurnos) {
        return guayTurnosJdbcService.updateDateTurno(guayTurnos);
    }

    @PutMapping("/guayturno_restoreDate")
    public Map<String, Object> restoreDateTurno(@RequestBody GuayTurnos guayTurnos) {
        return guayTurnosJdbcService.restoreDateTurno(guayTurnos);
    }

    @GetMapping("/guayturno_deleteturnos/{cdturno}")
    public Map<String, Object> deleteByCdturno(@PathVariable String cdturno) {
        return guayTurnosJdbcService.deleteByCdturno(cdturno);
    }

    @GetMapping("/guayturno_fetchturnos/{cdturno}")
    public List<GuayTurnos> findturnos(@PathVariable String cdturno) {
        return guayTurnosJdbcService.findturnos(cdturno);
    }

    @GetMapping("/guayturno_fetchbyturnopdf")
    public Map<String, String> TurnoByPdfFile(HttpServletResponse response, @RequestParam String cdturno)
            throws IOException {
        Map<String, String> responses = new HashMap<>();
        try {
            List<GuayTurnos> turnos = guayTurnoRepository.findByCdTurno(cdturno);
            if (turnos != null) {
                return guayTurnoPDFGeneration.generate(turnos);
            } else {
                responses.put("pdf_link", null);
                responses.put("pdf_name", null);
                return responses;
            }
        } catch (Exception e) {
            e.printStackTrace();
            responses.put("pdf_link", null);
            responses.put("pdf_name", null);
            return responses;
        }

    }

    @GetMapping("/guayturno_turnopdf")
    public Map<String, String> TurnoPdfFile(HttpServletResponse response) throws IOException {
        Map<String, String> responses = new HashMap<>();
        try {
            List<GuayTurnos> turnos = guayTurnoRepository.findAllGuayTurnos();
            if (turnos != null) {
                return guayTurnoPDFGeneration.generate(turnos);
            } else {
                responses.put("pdf_link", null);
                responses.put("pdf_name", null);
                return responses;
            }
        } catch (Exception e) {
            e.printStackTrace();
            responses.put("pdf_link", null);
            responses.put("pdf_name", null);
            return responses;
        }

    }

    @GetMapping("/guayturno_pdfview")
    public ResponseEntity<byte[]> GuayTurnosviewPdf(@RequestParam String filename) {
        try {
            System.err.println("pdfview: ");
            // Load the PDF file from resources/guaymotivos
            ClassPathResource pdfFile = new ClassPathResource("pdf_files/guayturnos/" + filename);
            System.out.println(pdfFile);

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
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

}