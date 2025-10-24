package com.forms.to.angular.oracle_form.guay_solbeco.service;

import java.util.ArrayList;
import java.util.Collections;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
// import org.thymeleaf.TemplateEngine;
// import org.thymeleaf.context.Context;
// import org.xhtmlrenderer.pdf.ITextRenderer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.fasterxml.jackson.databind.JsonNode;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyuda;
import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;
import com.forms.to.angular.oracle_form.Guay_Turnosc.repositories.GuayTurnoRepository;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_curso.repositories.GuayCursoRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GenuDgNivelEducativo;
import com.forms.to.angular.oracle_form.guay_solbeco.entities.GiceDgDat;
import com.forms.to.angular.oracle_form.guay_solbeco.repositories.GiceCeCentrosRepository;
import com.forms.to.angular.oracle_form.guay_solbeco.repositories.GiceDgDatRepository;
import com.forms.to.angular.oracle_form.guay_solbeco.repositories.SolicitudRepository;
import com.forms.to.angular.oracle_form.guay_solbeco.dto.SolicitudDTO;
// import com.forms.to.angular.oracle_form.guay_solbeco.resositories.SolicitudRepository;
import com.forms.to.angular.oracle_form.guay_solbeco.entities.GiceCeCentros;
import com.forms.to.angular.oracle_form.guay_tpayuda.repositories.GuayAyudaRepository;


import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class GuaySolbecoService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    // // private TemplateEngine templateEngine;
    // public GuaySolbecoService(JdbcTemplate jdbcTemplate) {
    // this.jdbcTemplate = jdbcTemplate;
    // }

    // public List<GuaySolbecoAyuda> SolbecoAyudaLOV() throws SQLException {
    // String sql = "SELECT * FROM GUAY_TPAYUDA WHERE UPPER(TICONTROL_FASE) = 'S'
    // AND FCBAJA IS NULL ORDER BY 1";

    // try{
    // return jdbcTemplate.query(sql, (rs, rowNum) -> {
    // GuaySolbecoAyuda guayAyuda = new GuaySolbecoAyuda();
    // guayAyuda.setCdAyuda(rs.getString("CDAYUDA"));
    // guayAyuda.setCdTpDis(rs.getString("CDTPDIS"));
    // guayAyuda.setDsAyuda(rs.getString("DSAYUDA"));
    // guayAyuda.setIdAlta(rs.getString("IDALTA"));
    // guayAyuda.setTiControlFase(rs.getString("TICONTROL_FASE"));
    // guayAyuda.setfCalta(rs.getDate("FCALTA"));
    // guayAyuda.setIdModi(rs.getString("IDMODI"));
    // guayAyuda.setfCModi(rs.getDate("FCMODI"));
    // guayAyuda.setfCbaja(rs.getDate("FCBAJA"));
    // guayAyuda.setCdCurso(rs.getDouble("CDCURSO"));
    // guayAyuda.setiTConsultaWeb(rs.getString("ITCONSULTA_WEB"));
    // guayAyuda.setiTDesgloseInf(rs.getString("ITDESGLOSEINF"));
    // return guayAyuda;
    // });

    // } catch (DataAccessException e) {

    // System.err.println("Error executing query: " + e.getMessage());
    // e.printStackTrace();
    // return null;
    // } catch (Exception e) {

    // System.err.println("Unexpected error: " + e.getMessage());
    // e.printStackTrace();
    // return null;
    // }

    // };

    // @SuppressWarnings("deprecation")
    // public List<GuaySolbecoTurnos> SolbecoTurnoLOV(String id) {
    // String sql = "SELECT * FROM GUAY_TURNOS WHERE CDAYUDA = ? ORDER BY 1";

    // try {
    // return jdbcTemplate.query(sql, new Object[]{id}, (ResultSet rs, int rowNum)
    // -> {
    // GuaySolbecoTurnos guayTurnos = new GuaySolbecoTurnos();
    // guayTurnos.setCdTurno(rs.getString("CDTURNO"));
    // guayTurnos.setCdAyuda(rs.getString("CDAYUDA"));
    // guayTurnos.setCdTurnoAsoc(rs.getString("CDTURNO_ASOC"));
    // guayTurnos.setDsTurno(rs.getString("DSTURNO"));
    // guayTurnos.setfCalta(rs.getDate("FCALTA"));
    // guayTurnos.setfCbaja(rs.getDate("FCBAJA"));
    // guayTurnos.setfCModi(rs.getDate("FCMODI"));
    // guayTurnos.setiConsultaWeb(rs.getString("ICONSULTA_WEB"));
    // guayTurnos.setIdAlta(rs.getString("IDALTA"));
    // guayTurnos.setIdModi(rs.getString("IDMODI"));
    // return guayTurnos;
    // });

    // } catch (Exception e) {
    // e.printStackTrace();

    // return null;
    // }
    // }

    // public List<GiceDgDat> SolbecoDatLOV() throws SQLException {
    // String sql = "SELECT * FROM GICE_DG_DAT";

    // try{
    // return jdbcTemplate.query(sql, (rs, rowNum) -> {
    // GiceDgDat gicedgdat = new GiceDgDat();
    // gicedgdat.setCdSubdir(rs.getString("CDSUBDIR"));
    // gicedgdat.setDsAbrv(rs.getString("DSABRV"));
    // gicedgdat.setDsExtend(rs.getString("DSEXTEND"));
    // gicedgdat.setCdCentro(rs.getString("CD_CENTRO"));
    // gicedgdat.setFcAlta(rs.getDate("FCALTA"));
    // gicedgdat.setFcBaja(rs.getDate("FCBAJA"));
    // return gicedgdat;
    // });

    // } catch (DataAccessException e) {

    // System.err.println("Error executing query: " + e.getMessage());
    // e.printStackTrace();
    // return null;
    // } catch (Exception e) {

    // System.err.println("Unexpected error: " + e.getMessage());
    // e.printStackTrace();
    // return null;
    // }

    // };

    private final GuayAyudaRepository guayAyudaRepository;
    private final GuayTurnoRepository guayTurnoRepository;
    private final GiceDgDatRepository gicedgdatrepository;
    private final GuayCursoRepository guayCursoRepository;
    private final GiceCeCentrosRepository giceCeCentrosRepository;
    private final SolicitudRepository solicitudRepository;

    @Autowired
    public GuaySolbecoService(GuayAyudaRepository guayAyudaRepository, GuayTurnoRepository guayTurnoRepository,
            GiceDgDatRepository gicedgdatrepository, GuayCursoRepository guayCursoRepository,
            GiceCeCentrosRepository giceCeCentrosRepository, SolicitudRepository solicitudRepository,
            JdbcTemplate jdbcTemplate) {
        this.guayAyudaRepository = guayAyudaRepository;
        this.guayTurnoRepository = guayTurnoRepository;
        this.gicedgdatrepository = gicedgdatrepository;
        this.guayCursoRepository = guayCursoRepository;
        this.giceCeCentrosRepository = giceCeCentrosRepository;
        this.solicitudRepository = solicitudRepository;
        this.jdbcTemplate = jdbcTemplate;

    }

    public List<GuayAyuda> getActiveAyudas() {
        return guayAyudaRepository.findActiveAyudas();
    }

    public List<GuayTurnos> getGuayTurnosByCdayuda(String cdayuda) {
        return guayTurnoRepository.findByGuayTurnosCdayuda(cdayuda);
    }

    public List<GuayCurso> getGuayCursoByCdayuda(String cdayuda) {
        return guayCursoRepository.findByGuayCursoCdayuda(cdayuda);
    }

    public List<GiceDgDat> getAllRecords() {
        return gicedgdatrepository.findAll();
    }

    public List<GiceCeCentros> getDistinctCentros() {
        return giceCeCentrosRepository.findCeCentros();
    }

    public List<SolicitudDTO> getAllSolicitudes() {
        return solicitudRepository.findSolicitudes();
    }

    public List<Map<String, Object>> getAllSolicitudesTable() {
        // get query without repository
        System.err.println("getAllSolicitudesTable");       
        String sql = """
            SELECT s.nmexpte, s.nmsolicitud, d.dsabrv,
                c.cd_centro || DECODE (c.cd_centro, NULL, NULL, '-') || g.dsabrv || ' ' || c.ds_centro AS centro,
                a.apell1 || ' ' || a.apell2 || ', ' || a.nombre AS solicitante,
                r.dstpresult, s.puntos, s.imp_ayuda,
                s.nmexpte_emp_s, s.nmexpte_emp, s.cdcurso,
                c.cdsubdir, c.cd_centro, s.cdfamiliasol,
                s.cdtpresult, s.cdestado, a.apell1,
                a.apell2, a.nombre, a.cdtpident,
                a.nifcif, s.fcsolicitud, s.cdalumno,
                c.ds_centro, s.cdcentro, a.cdfamilia,
                s.cdayuda, s.fcsubsanacion, s.fcbaremacion,
                s.nmcurso, s.cdturno, s.itgrabado,
                s.itgrabado_s, s.nmregistro, s.nmregistro_s,
                s.nmregistro_ereg, s.CDSUBTIPO
            FROM guay_solicitud s
            JOIN guay_alumno a ON s.cdalumno = a.cdalumno
            LEFT JOIN gice_ce_centros c ON s.cdcentro = c.cd_centro
            LEFT JOIN gice_dg_dat d ON c.cdsubdir = d.cdsubdir
            JOIN guay_tpresultado r ON s.cdtpresult = r.cdtpresult
            LEFT JOIN gice_dg_generico g ON c.cdgenerico = g.cdgenerico
            """;
    
        return jdbcTemplate.queryForList(sql);
    }

    
    public Map<String, Object> getDscursoList(String cdayuda) {
               try {
            // First query to get CDCURSO
            String sql1 = """
                SELECT CDCURSO FROM guay_tpayuda WHERE cdayuda = ?
                """;

            // Second query to get CDAYUDA and DSAYUDA
            String sql2 = """
                SELECT CDAYUDA, DSAYUDA
                FROM GUAY_TPAYUDA
                WHERE CDAYUDA = ?
                """;

            // Execute the queries
            List<Map<String, Object>> cdcursoResult = jdbcTemplate.queryForList(sql1, cdayuda);
            List<Map<String, Object>> ayudaResult = jdbcTemplate.queryForList(sql2, cdayuda);

            // Construct the response
            Map<String, Object> ayudaMap = new HashMap<>();
            ayudaMap.put("cdcurso", cdcursoResult);
            ayudaMap.put("ayuda", ayudaResult);

            return ayudaMap;

        } catch (Exception e) {
            // Handle exceptions
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while fetching data");
            errorResponse.put("message", e.getMessage());
            return errorResponse;
        }
    }
      
   
}