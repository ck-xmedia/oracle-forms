package com.forms.to.angular.oracle_form.guay_manbeco.entities;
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
@Table(name = "SUCA_MUNICIPIO")
public class SucaMunicipio {
    @Id
    @Column(name = "CDPAIS")
    private String cdPais;

    @Column(name = "CDPROV")
    private String cdProv;

    @Column(name = "CDMUNI")
    private String cdMuni;

    @Column(name = "DSMUNI", nullable = false)
    private String dsMuni;

    @Column(name = "NMPROV", nullable = false)
    private Integer nmProv;

    @Column(name = "NMMUNI", nullable = false)
    private Integer nmMuni;

    @Column(name = "CDMUNI_DG_CONTROL")
    private String cdMuniDgControl;

    @Column(name = "DSMUNI_PRES")
    private String dsMuniPres;

    @Column(name = "DSMUNINORMA")
    private String dsMuniNorma;

    @Column(name = "CDMUNI_AEAT")
    private String cdMuniAeat;

    // Getters and Setters
    public String getCdPais() {
        return cdPais;
    }

    public void setCdPais(String cdPais) {
        this.cdPais = cdPais;
    }

    public String getCdProv() {
        return cdProv;
    }

    public void setCdProv(String cdProv) {
        this.cdProv = cdProv;
    }

    public String getCdMuni() {
        return cdMuni;
    }

    public void setCdMuni(String cdMuni) {
        this.cdMuni = cdMuni;
    }

    public String getDsMuni() {
        return dsMuni;
    }

    public void setDsMuni(String dsMuni) {
        this.dsMuni = dsMuni;
    }

    public Integer getNmProv() {
        return nmProv;
    }

    public void setNmProv(Integer nmProv) {
        this.nmProv = nmProv;
    }

    public Integer getNmMuni() {
        return nmMuni;
    }

    public void setNmMuni(Integer nmMuni) {
        this.nmMuni = nmMuni;
    }

    public String getCdMuniDgControl() {
        return cdMuniDgControl;
    }

    public void setCdMuniDgControl(String cdMuniDgControl) {
        this.cdMuniDgControl = cdMuniDgControl;
    }

    public String getDsMuniPres() {
        return dsMuniPres;
    }

    public void setDsMuniPres(String dsMuniPres) {
        this.dsMuniPres = dsMuniPres;
    }

    public String getDsMuniNorma() {
        return dsMuniNorma;
    }

    public void setDsMuniNorma(String dsMuniNorma) {
        this.dsMuniNorma = dsMuniNorma;
    }

    public String getCdMuniAeat() {
        return cdMuniAeat;
    }

    public void setCdMuniAeat(String cdMuniAeat) {
        this.cdMuniAeat = cdMuniAeat;
    }
}
