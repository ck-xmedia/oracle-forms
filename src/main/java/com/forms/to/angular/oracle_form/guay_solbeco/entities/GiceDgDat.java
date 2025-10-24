package com.forms.to.angular.oracle_form.guay_solbeco.entities;
import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;



@Entity
@Table(name = "GICE_DG_DAT")
public class GiceDgDat {
    @Id
    @Column(name = "CDSUBDIR", nullable = false, length = 1)
    private String cdSubdir;

    @Column(name = "DSABRV", length = 20)
    private String dsAbrv;

    @Column(name = "DSEXTEND", length = 60)
    private String dsExtend;

    @Column(name = "CD_CENTRO", nullable = false, length = 8)
    private String cdCentro;

    @Column(name = "FCALTA")
    @Temporal(TemporalType.DATE)
    private Date fcAlta;

    @Column(name = "FCBAJA")
    @Temporal(TemporalType.DATE)
    private Date fcBaja;

    // Getters and Setters

    public String getCdSubdir() {
        return cdSubdir;
    }

    public void setCdSubdir(String cdSubdir) {
        this.cdSubdir = cdSubdir;
    }

    public String getDsAbrv() {
        return dsAbrv;
    }

    public void setDsAbrv(String dsAbrv) {
        this.dsAbrv = dsAbrv;
    }

    public String getDsExtend() {
        return dsExtend;
    }

    public void setDsExtend(String dsExtend) {
        this.dsExtend = dsExtend;
    }

    public String getCdCentro() {
        return cdCentro;
    }

    public void setCdCentro(String cdCentro) {
        this.cdCentro = cdCentro;
    }

    public Date getFcAlta() {
        return fcAlta;
    }

    public void setFcAlta(Date fcAlta) {
        this.fcAlta = fcAlta;
    }

    public Date getFcBaja() {
        return fcBaja;
    }

    public void setFcBaja(Date fcBaja) {
        this.fcBaja = fcBaja;
    }
}
