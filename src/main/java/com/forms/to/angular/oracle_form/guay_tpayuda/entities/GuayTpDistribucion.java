package com.forms.to.angular.oracle_form.guay_tpayuda.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "GUAY_TPDISTRIBUCION")
public class GuayTpDistribucion {
    
    @Id
    @Column(name = "CDTPDIS", nullable = false, length = 4)
    private String cdtpdis;

    @Column(name = "DSTPDIS", nullable = false, length = 20)
    private String dstpdis;

    @Column(name = "CONSOLI", nullable = false, length = 1)
    private String consoli;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "FCALTA", nullable = false)
    private Date fcAlta;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "FCMODI")
    private Date fcModi;

    @Column(name = "FCBAJA")
    private Date fcBaja;

    // Getters and Setters

    public String getCdtpdis() {
        return cdtpdis;
    }

    public void setCdtpdis(String cdtpdis) {
        this.cdtpdis = cdtpdis;
    }

    public String getDstpdis() {
        return dstpdis;
    }

    public void setDstpdis(String dstpdis) {
        this.dstpdis = dstpdis;
    }

    public String getConsoli() {
        return consoli;
    }

    public void setConsoli(String consoli) {
        this.consoli = consoli;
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
}
