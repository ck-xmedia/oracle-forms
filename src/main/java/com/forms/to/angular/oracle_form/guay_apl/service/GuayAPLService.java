package com.forms.to.angular.oracle_form.guay_apl.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.Properties;
import java.io.ByteArrayOutputStream;
import java.sql.Connection;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
// import org.thymeleaf.TemplateEngine;
// import org.thymeleaf.context.Context;
// import org.xhtmlrenderer.pdf.ITextRenderer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.fasterxml.jackson.databind.JsonNode;
import com.forms.to.angular.oracle_form.guay_apl.entities.GuayUsuTPayuda;
import com.forms.to.angular.oracle_form.guay_apl.repositories.GuayUsuTPayudaRepository;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;



@Service
public class GuayAPLService {

    private final JdbcTemplate jdbcTemplate;
    private final GuayUsuTPayudaRepository guayUsuTPayudaRepository;

    @Autowired
    // private TemplateEngine templateEngine;
    public GuayAPLService(JdbcTemplate jdbcTemplate ,GuayUsuTPayudaRepository guayUsuTPayudaRepository) {
        this.jdbcTemplate = jdbcTemplate;
        this.guayUsuTPayudaRepository=guayUsuTPayudaRepository;
    }

    
    public List<Map<String, Object>> getAyudaDetails() {
        String query = """
                SELECT ut.cod_usuario, t.cdayuda, t.dsayuda
                FROM guay_tpayuda t, guay_usu_tpayuda ut
                WHERE ut.cdayuda = t.cdayuda
                  AND ut.fcbaja IS NULL
                  AND t.fcbaja IS NULL
                """;
    
        // Execute the query and retrieve the result as a list of maps
        return jdbcTemplate.queryForList(query);
    }

    public List<GuayUsuTPayuda> LlamarAplication(String codUsuario, String cdayuda) {
        return guayUsuTPayudaRepository.findGrupoPerfilByCodUsuarioAndCdayuda(codUsuario, cdayuda);
    }
    
  

}