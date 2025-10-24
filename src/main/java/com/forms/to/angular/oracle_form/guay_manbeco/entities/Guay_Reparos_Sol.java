package com.forms.to.angular.oracle_form.guay_manbeco.entities;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;


@Entity
@Table(name = "GUAY_REPAROS_SOL")
public class Guay_Reparos_Sol {
    
    @Id
    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "CDAYUDA", nullable = false, length = 4)
    private String cdAyuda;

    @Column(name = "CDCURSO", nullable = false)
    private Integer cdCurso;

    @Column(name = "CDALUMNO", nullable = false)
    private Long cdAlumno;

    @Column(name = "CDMOTIVO", nullable = false, length = 4)
    private String cdMotivo;

    @Temporal(TemporalType.DATE)
    @Column(name = "FCALTA", nullable = false)
    private Date fcAlta;

    // Getters and Setters
    public String getIdAlta() {
        return idAlta;
    }

    public void setIdAlta(String idAlta) {
        this.idAlta = idAlta;
    }

    public String getCdAyuda() {
        return cdAyuda;
    }

    public void setCdAyuda(String cdAyuda) {
        this.cdAyuda = cdAyuda;
    }

    public Integer getCdCurso() {
        return cdCurso;
    }

    public void setCdCurso(Integer cdCurso) {
        this.cdCurso = cdCurso;
    }

    public Long getCdAlumno() {
        return cdAlumno;
    }

    public void setCdAlumno(Long cdAlumno) {
        this.cdAlumno = cdAlumno;
    }

    public String getCdMotivo() {
        return cdMotivo;
    }

    public void setCdMotivo(String cdMotivo) {
        this.cdMotivo = cdMotivo;
    }

    public Date getFcAlta() {
        return fcAlta;
    }

    public void setFcAlta(Date fcAlta) {
        this.fcAlta = fcAlta;
    }
}