package com.forms.to.angular.oracle_form.guay_solbeco.entities;

import jakarta.persistence.Column;

import java.sql.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "GICE_DG_GENERICO")
public class GiceDgGenerico {
    
    @Id
    @Column(name = "CDGENERICO", nullable = false, length = 3)
    private String cdGenerico;  // Assuming CDGENERICO is the primary key

    @Column(name = "DSABRV", length = 20)
    private String dsAbrv;

    @Column(name = "DSEXTEND", length = 150)
    private String dsExtend;

    @Column(name = "CDGENERICO_MEC", length = 3)
    private String cdGenericoMec;

    @Column(name = "FCALTA")
    private Date fcAlta;

    @Column(name = "FCBAJA")
    private Date fcBaja;

    // Getters and Setters

    public String getCdGenerico() {
        return cdGenerico;
    }

    public void setCdGenerico(String cdGenerico) {
        this.cdGenerico = cdGenerico;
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

    public String getCdGenericoMec() {
        return cdGenericoMec;
    }

    public void setCdGenericoMec(String cdGenericoMec) {
        this.cdGenericoMec = cdGenericoMec;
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
