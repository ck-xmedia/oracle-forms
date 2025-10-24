
package com.forms.to.angular.oracle_form.guay_motivos.contollers;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.Statement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ContentDisposition;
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
import com.forms.to.angular.oracle_form.guay_motivos.util.MotivosPdfGeneration;
import com.forms.to.angular.oracle_form.guay_motivos.entities.GuayMotivos;
import com.forms.to.angular.oracle_form.guay_motivos.entities.GuayMotivosDate;
import com.forms.to.angular.oracle_form.guay_motivos.entities.GuayMotivosUpdate;
import com.forms.to.angular.oracle_form.guay_motivos.service.GuayMotivosService;
import com.forms.to.angular.oracle_form.guay_motivos.service.GuayMotivospdfService;
import org.springframework.util.StreamUtils;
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
@CrossOrigin(origins = {"https://angularforms.mo.vc", "http://localhost:4200" })
@RequestMapping("/api/guaymotivos")
public class GuayMotivosController {

    @Autowired
    private MotivosPdfGeneration motivosPdfGeneration;
    
    private JdbcTemplate jdbcTemplate;
    private GuayMotivosService service;
    private GuayMotivospdfService pdfservice;
    @Autowired
    public GuayMotivosController(GuayMotivosService service) {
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

        String user = "DBA_GUAY";

        String password = "guay";

        // Get the connection

        DriverManager.getConnection(url, user, password);

        return "Connection Established";

    }

    @GetMapping("/lov")
    public List<GuayMotivos> findLOV() throws SQLException {
        //    call service
        System.out.println("findLOV");
        return service.findLOV();

    }
    @GetMapping("/list")
    public List<GuayMotivos> findList() throws SQLException {
        //    call service
        System.out.println("findList");
        return service.findAllList();
    }
    @GetMapping("/listpdf")
    public List<GuayMotivos> findPDFList() throws SQLException {
        //    call service
        System.out.println("findList");
        return service.findPDFList();
    }
    @GetMapping("/list/{id}")
    public GuayMotivos find(@PathVariable String id) throws SQLException {
        System.out.println("find");
        return service.findById(id);
    }
 

    @PostMapping("/create")
    public Object create(@RequestBody GuayMotivos guayMotivos) {
        System.out.println("create");
        return service.create(guayMotivos);
    }

    @GetMapping("/alreadyexist/{id}")
    public Object alreadyexist(@PathVariable String id) throws SQLException {
        System.out.println("alreadyexist");
        return service.alreadyexist(id);
    }
    @GetMapping("/delete/{id}")
    public Object delete(@PathVariable String id) throws SQLException {
        System.out.println("delete");
        return service.delete(id);
    }
    @PostMapping("/updatedate")
    public Object updateDate(@RequestBody GuayMotivosDate data) throws SQLException {
        System.out.println("Update Date");
        return service.updateDate(data);
    }
    @PostMapping("/restore")
    public Object restore(@RequestBody GuayMotivosDate data) throws SQLException {
        System.out.println("Restore data");
        return service.restore(data);
    }
    @PostMapping("/update")
    public Object update(@RequestBody GuayMotivosUpdate guayMotivos) throws SQLException {
        System.out.println("Update");
        return service.update(guayMotivos);
    }

    // // filter
    @GetMapping("/filter")
    public List<GuayMotivos> filter(@RequestParam Map<String, String> params) throws SQLException {
        System.out.println("filter");
        return service.filter(params);
    }


    // @GetMapping("/guay-motivos/pdf")
    // public ResponseEntity<byte[]> generatePdf() throws Exception {
    //     // Fetch a list of GuayMotivos entities from the database
    //     List<GuayMotivos> guayMotivosList = service.findAllList();

    //     byte[] pdfBytes = service.generatePdf(guayMotivosList);

    //     HttpHeaders headers = new HttpHeaders();
    //     headers.setContentType(MediaType.APPLICATION_PDF);
    //     headers.setContentDispositionFormData("attachment", "guay-motivos.pdf");

    //     return ResponseEntity.ok().headers(headers).body(pdfBytes);
    // }

    @GetMapping("/imprimir")
    public Map<String, String> motivosPdfFile(HttpServletResponse response) throws IOException, SQLException {
        Map<String, String> responses = new HashMap<>();

        List<GuayMotivos> motivos= service.findPDFList();
        try{
            if (motivos != null) {  
                return motivosPdfGeneration.generate(motivos);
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


    @GetMapping("/guaymotivos_pdfview")
    public ResponseEntity<byte[]> viewPdf(@RequestParam String filename) {
        try {
            System.err.println("pdfview: ");
            // Load the PDF file from resources/guaymotivos
            ClassPathResource pdfFile = new ClassPathResource("guaymotivos/" + filename);
            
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
