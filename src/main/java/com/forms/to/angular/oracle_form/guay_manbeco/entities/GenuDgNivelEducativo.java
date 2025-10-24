package com.forms.to.angular.oracle_form.guay_manbeco.entities;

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
@Table(name = "GENU_DG_NIVEL_EDUCATIVO")
public class GenuDgNivelEducativo {
    
    @Id
    @Column(name = "CDNIVEL_EDUCATIVO", nullable = false, length = 2)
    private String cdNivelEducativo;

    @Column(name = "CDRNORMA", length = 2)
    private String cdRNorma;

    @Column(name = "DSABRV", nullable = false, length = 20)
    private String dsAbrv;

    @Column(name = "DSEXTEND", nullable = false, length = 60)
    private String dsExtend;

    @Column(name = "ENS_ID_MEC", length = 8)
    private String ensIdMec;

    @Column(name = "FCBAJA")
    private Date fcBaja;

    @Column(name = "FCALTA")
    private Date fcAlta;

    @Column(name = "FCORDEN")
    private Date fcOrden;

    @Column(name = "FCPUBLICA")
    private Date fcPublica;

    @Column(name = "NMORDEN", length = 9)
    private String nmOrden;

    @Column(name = "TPBOLETIN", length = 5)
    private String tpBoletin;

    // Getters and Setters

    public String getCdNivelEducativo() {
        return cdNivelEducativo;
    }

    public void setCdNivelEducativo(String cdNivelEducativo) {
        this.cdNivelEducativo = cdNivelEducativo;
    }

    public String getCdRNorma() {
        return cdRNorma;
    }

    public void setCdRNorma(String cdRNorma) {
        this.cdRNorma = cdRNorma;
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

    public String getEnsIdMec() {
        return ensIdMec;
    }

    public void setEnsIdMec(String ensIdMec) {
        this.ensIdMec = ensIdMec;
    }

    public Date getFcBaja() {
        return fcBaja;
    }

    public void setFcBaja(Date fcBaja) {
        this.fcBaja = fcBaja;
    }

    public Date getFcAlta() {
        return fcAlta;
    }

    public void setFcAlta(Date fcAlta) {
        this.fcAlta = fcAlta;
    }

    public Date getFcOrden() {
        return fcOrden;
    }

    public void setFcOrden(Date fcOrden) {
        this.fcOrden = fcOrden;
    }

    public Date getFcPublica() {
        return fcPublica;
    }

    public void setFcPublica(Date fcPublica) {
        this.fcPublica = fcPublica;
    }

    public String getNmOrden() {
        return nmOrden;
    }

    public void setNmOrden(String nmOrden) {
        this.nmOrden = nmOrden;
    }

    public String getTpBoletin() {
        return tpBoletin;
    }

    public void setTpBoletin(String tpBoletin) {
        this.tpBoletin = tpBoletin;
    }

}
