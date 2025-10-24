package com.forms.to.angular.oracle_form.guay_manbeco.entities;

import jakarta.persistence.*;
import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "GUAY_SUBTIPO")
public class GuaySubtipo {

    @Id
    @Column(name = "CDSUBTIPO", nullable = false, length = 5)
    private String cdSubtipo;

    @Column(name = "CDAYUDA", nullable = false, length = 4)
    private String cdAyuda;

    @Column(name = "DSSUBTIPO", nullable = false, length = 60)
    private String dsSubtipo;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "FCALTA", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fcAlta;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "FCMODI")
    @Temporal(TemporalType.DATE)
    private Date fcModi;

    @Column(name = "FCBAJA")
    @Temporal(TemporalType.DATE)
    private Date fcBaja;

    @Column(name = "ITEXENCION", nullable = false, length = 1)
    private String itExencion;

    // Getters and Setters
    public String getCdAyuda() {
        return cdAyuda;
    }

    public void setCdAyuda(String cdAyuda) {
        this.cdAyuda = cdAyuda;
    }

    public String getCdSubtipo() {
        return cdSubtipo;
    }

    public void setCdSubtipo(String cdSubtipo) {
        this.cdSubtipo = cdSubtipo;
    }

    public String getDsSubtipo() {
        return dsSubtipo;
    }

    public void setDsSubtipo(String dsSubtipo) {
        this.dsSubtipo = dsSubtipo;
    }

    public String getIdAlta() {
        return idAlta;
    }

    public void setIdAlta(String idAlta) {
        this.idAlta = idAlta;
    }

    public Date getFcAlta() {
        return fcAlta;
    }

    public void setFcAlta(Date fcAlta) {
        this.fcAlta = fcAlta;
    }

    public String getIdModi() {
        return idModi;
    }

    public void setIdModi(String idModi) {
        this.idModi = idModi;
    }

    public Date getFcModi() {
        return fcModi;
    }

    public void setFcModi(Date fcModi) {
        this.fcModi = fcModi;
    }

    public Date getFcBaja() {
        return fcBaja;
    }

    public void setFcBaja(Date fcBaja) {
        this.fcBaja = fcBaja;
    }

    public String getItExencion() {
        return itExencion;
    }

    public void setItExencion(String itExencion) {
        this.itExencion = itExencion;
    }
}
