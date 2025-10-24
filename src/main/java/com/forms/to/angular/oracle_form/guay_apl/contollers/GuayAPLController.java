
package com.forms.to.angular.oracle_form.guay_apl.contollers;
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
import com.forms.to.angular.oracle_form.guay_apl.entities.GuayUsuTPayuda;
import com.forms.to.angular.oracle_form.guay_apl.service.GuayAPLService;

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
@RequestMapping("/api/guayapl")
public class GuayAPLController {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    private GuayAPLService service;
  

    public GuayAPLController(GuayAPLService service) {
            this.service = service;
    }

    @GetMapping("/getayuda")
    public List<Map<String, Object>> getAyudaDetails() {
        return service.getAyudaDetails();
    }

    @GetMapping("/illamar")
    public List<GuayUsuTPayuda> LlamarAplication(@RequestParam String codUsuario, @RequestParam String cdayuda) {
        return service.LlamarAplication(codUsuario, cdayuda);
    }


}
