package com.forms.to.angular.oracle_form.guay_manbeco.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SUCA_v_TIPO_VIAL_USO_SUCA")
public class SucavTipoVialUsoSuca {

    @Id
    @Column(name = "CDTVIA", nullable = false, length = 5)
    private String cdtVia;

    @Column(name = "DSTVIA", nullable = false, length = 30)
    private String dstVia;

    @Column(name = "DSTVABR", length = 5)
    private String dstVabr;

    @Column(name = "CDTVIA_PRES", length = 6)
    private String cdtViaPres;

    @Column(name = "DSTVIA_PRES", length = 20)
    private String dstViaPres;

    @Column(name = "DSTVABR_PRES", length = 5)
    private String dstVabrPres;

    @Column(name = "CDTVIA_PRES_MIN", length = 6)
    private String cdtViaPresMin;

    @Column(name = "DSTVIA_MIN", length = 20)
    private String dstViaMin;

    @Column(name = "CDTVIA_INE", length = 5)
    private String cdtViaIne;

    // Getters and Setters
    public String getCdtVia() {
        return cdtVia;
    }

    public void setCdtVia(String cdtVia) {
        this.cdtVia = cdtVia;
    }

    public String getDstVia() {
        return dstVia;
    }

    public void setDstVia(String dstVia) {
        this.dstVia = dstVia;
    }

    public String getDstVabr() {
        return dstVabr;
    }

    public void setDstVabr(String dstVabr) {
        this.dstVabr = dstVabr;
    }

    public String getCdtViaPres() {
        return cdtViaPres;
    }

    public void setCdtViaPres(String cdtViaPres) {
        this.cdtViaPres = cdtViaPres;
    }

    public String getDstViaPres() {
        return dstViaPres;
    }

    public void setDstViaPres(String dstViaPres) {
        this.dstViaPres = dstViaPres;
    }

    public String getDstVabrPres() {
        return dstVabrPres;
    }

    public void setDstVabrPres(String dstVabrPres) {
        this.dstVabrPres = dstVabrPres;
    }

    public String getCdtViaPresMin() {
        return cdtViaPresMin;
    }

    public void setCdtViaPresMin(String cdtViaPresMin) {
        this.cdtViaPresMin = cdtViaPresMin;
    }

    public String getDstViaMin() {
        return dstViaMin;
    }

    public void setDstViaMin(String dstViaMin) {
        this.dstViaMin = dstViaMin;
    }

    public String getCdtViaIne() {
        return cdtViaIne;
    }

    public void setCdtViaIne(String cdtViaIne) {
        this.cdtViaIne = cdtViaIne;
    }
}
