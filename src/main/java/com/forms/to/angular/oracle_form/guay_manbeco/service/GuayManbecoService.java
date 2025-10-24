package com.forms.to.angular.oracle_form.guay_manbeco.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GenuDgNivelEducativo;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuayDocu;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuaySubtipo;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuayTpident;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuayVPais;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.SucaMunicipio;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.SucaProvincia;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.SucavTipoVialUsoSuca;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.GuayDocuRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.GuaySubtipoRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.GuayTpidentRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.GuayVPaisRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.NivelEducativoRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.SucaMunicipioRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.SucaProvinciaRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.SucavTipoVialUsoSucaRepository;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class GuayManbecoService {

    private final NivelEducativoRepository nivelEducativoRepository;
    private final SucaProvinciaRepository sucaProvinciaRepository;
    private final SucaMunicipioRepository sucaMunicipioRepository;
    private final GuayVPaisRepository guayVPaisRepository;
    private final GuayTpidentRepository guayTpidentRepository;
    private final SucavTipoVialUsoSucaRepository sucavTipoVialUsoSucaRepository;
    private final GuaySubtipoRepository guaySubtipoRepository;
    private final GuayDocuRepository guayDocuRepository;

    @Autowired
    public GuayManbecoService(NivelEducativoRepository nivelEducativoRepository,
            SucaProvinciaRepository sucaProvinciaRepository, SucaMunicipioRepository sucaMunicipioRepository,
            GuayVPaisRepository guayVPaisRepository, GuayTpidentRepository guayTpidentRepository,
            SucavTipoVialUsoSucaRepository sucavTipoVialUsoSucaRepository,
            GuaySubtipoRepository guaySubtipoRepository, GuayDocuRepository guayDocuRepository) {
        this.nivelEducativoRepository = nivelEducativoRepository;
        this.sucaProvinciaRepository = sucaProvinciaRepository;
        this.sucaMunicipioRepository = sucaMunicipioRepository;
        this.guayVPaisRepository = guayVPaisRepository;
        this.guayTpidentRepository = guayTpidentRepository;
        this.sucavTipoVialUsoSucaRepository = sucavTipoVialUsoSucaRepository;
        this.guaySubtipoRepository = guaySubtipoRepository;
        this.guayDocuRepository = guayDocuRepository;

    }

    public List<GenuDgNivelEducativo> getNivelEducativo(String cdCentro, String cdCurso) {
        return nivelEducativoRepository.findNivelEducativo(cdCentro, cdCurso);
    }

    public List<SucaProvincia> getAllProvinces() {
        return sucaProvinciaRepository.findAllProvinces();
    }

    public List<SucaMunicipio> getAllSucaMunicipio() {
        return sucaMunicipioRepository.findAll();
    }

    public List<GuayVPais> getAllPais() {
        return guayVPaisRepository.findAll();
    }

    public List<GuayTpident> getAllTpident() {
        return guayTpidentRepository.findAll();
    }

    public List<SucavTipoVialUsoSuca> getAllSucavTipoVialUsoSuca() {
        return sucavTipoVialUsoSucaRepository.findAll();
    }

    public List<GuaySubtipo> getSubtipos(String cdayuda, String cdcurso) {
        return guaySubtipoRepository.findSubtiposByAyudaAndCurso(cdayuda, cdcurso);
    }

    public List<GuayDocu> getDocsByAyudaAndCurso(String cdayuda, Integer cdcurso) {
        return guayDocuRepository.findDocsByAyudaAndCurso(cdayuda, cdcurso);
    }

    public List<GuayDocu> getDocsByDistinctDocuments(Integer cdcurso) {
        return guayDocuRepository.findDistinctDocuments(cdcurso);
    }

    public List<GuayDocu> getDocuments(String cdAyuda, Integer cdCurso, String cdSubtipo) {
        return guayDocuRepository.findDocumentsByParams(cdAyuda, cdCurso, cdSubtipo);
    }





    public GuayVPais getBycdPair(String cdPais) {
        Optional<GuayVPais> guayVPaisOptional = guayVPaisRepository.findByCdPais(cdPais);
        return guayVPaisOptional.orElse(null);  // Returns null if no entity found
    }
}